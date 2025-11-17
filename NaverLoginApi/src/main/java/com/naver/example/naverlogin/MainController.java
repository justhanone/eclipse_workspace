package com.naver.example.naverlogin;


import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MainController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/")
    @ResponseBody
    public String mainPage(@AuthenticationPrincipal OAuth2User oauthUser) {
        
        if (oauthUser == null) {
            return "로그인되지 않았습니다. <a href='/login'>로그인하기</a>";
        }

        Map<String, Object> response = oauthUser.getAttribute("response");
        
        if (response == null) {
            return "프로필 정보를 가져올 수 없습니다.";
        }
        
        // (수정) 'birthyear' 포함
        String name = (String) response.get("name");
        String gender = (String) response.get("gender");     
        String birthday = (String) response.get("birthday");   // MM-DD 형식
        String birthyear = (String) response.get("birthyear"); // YYYY 형식 (추가)

        // (수정) 'birthyear'를 출력에 포함
        return "로그인 성공! <br><br>" +
               "이름: " + name + "<br>" +
               "성별: " + gender + "<br>" +
               "생년월일: " + birthyear + "년 " + birthday; // '년'을 다시 추가
    }
}