package com.hk.hello;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;

/**
 * Servlet Filter implementation class EncodeFilter
 */
//url Mapping 방법 2가지(xml, 어노테이션)
//@WebFilter("/EncodeFilter")
@WebFilter(urlPatterns = {"/*", "/a", "/b", "/c"},
		initParams = {@WebInitParam(name="encoding",value="utf-8")
	}
)
public class EncodeFilter extends HttpFilter implements Filter {
    
	private String encode;
	
    public void init(FilterConfig fConfig) throws ServletException {
    	encode=fConfig.getInitParameter("encoding");
    }
    	
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		
		//요청했을 때 실행할 코드
		System.out.println("요청했을 때 코드 실행");
		System.out.println("요청URL:" + ((HttpServletRequest)request).getRequestURI());
		request.setCharacterEncoding(encode);
		response.setContentType("text/html;charset="+encode);

		chain.doFilter(request, response);
		
		//응답할 때 실행할 코드
		System.out.println("응답했을 때 코드 실행");
	}
		
	public void destroy() {
	}

}
