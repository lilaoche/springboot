package com.example;

import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

public class RestTemplateExample {
    public static void main(String[] args) {
        String url = "https://authenticator.cursor.sh/sign-up/password?first_name=LIjju&last_name=sasads&email=2715558526%40qq.com&redirect_uri=https%3A%2F%2Fcursor.com%2Fapi%2Fauth%2Fcallback";

        RestTemplate restTemplate = new RestTemplate();

        // 构建请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36");

        // 构建请求体
        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("1_redirect_uri", "https://cursor.com/api/auth/callback");
        body.add("1_bot_detection_token", "0.L5tfuOcENg_gvGtEyhCT4Lo_hL6MfcO5tLeBKL2IZkhSjvdVqa7Yrm868XvkvbxX3KeVegieQoW5BRw8QhIzxw6aAlCEROm3WJSwvyxhllw4ZbtzK4Xk8N7wdc0iqY_p3IpkzbpHpKBnnnNrYDn2YzEE6-OG_WK7juPwjr7U0DYmrlc2CRUrzA2VGjXSwpPegw7IIu8zqxorHVyLpNjTCsr-RcRIt_p21UlbfoM6buABeMg7h7Aab8uCjYywHKn3g42g1NXlD6vlHWtp4ul6oMUd8_6zSgBuIUpnSXFyX9kCsPwaWSMw9Ua0d1th1v93NiWx-ipi8Sk2lvCr44YrJEkrhrSw6HYlt50BDOBZbDRdkRukG__tlAOnGiGEkZhQ1rxcUV4OpBnTljHm7EGGYuLvCxDtNNaflHgGDChGvSMTbkmSyPXmNvrdsNSSMJ3_kbZKg4iSgI4zIORyFUeSWTT84WSQbMUwuJbQky8nXuLlkHz7dtXuEnlOgQaqncmdqJ4iB8AilDblVrSOGAL_YVnKrUSzL_L_GYspHkPglFaBQVsS5xhRFd13RKNs2z5Tg_RaHZUDNx_9TIqaVdYPjOvwHqYWAWNaRCrGIaSp01RKy4HAlIbEckTPp9OkIqylRrC0kPGhWCSggwJpTpINHxKzIkXSXqkzEjMEVOOwvr05xjJfJVcAv__QSXhoac-i5HAT6r0gIw1_pSvqKaX79ExARLU2NL5TJpiUsbSZtgIcoyx51c524G1cbsSadX4sBEQHU-YwZOoUvpGl7IRWNPiyBWrfw-Rg1-uSc9sH9cSezb4S9SOpL5xCUuHozE597ZxCG19yjyTIreETxwpzpPBo63BwYjQ6deoLg6GEDr0.RSViv6QdnEpn-jUeBg32AA");
        body.add("1_first_name", "LIjju");
        body.add("1_last_name", "sasads");
        body.add("1_email", "2715558526@qq.com");
        body.add("1_password", "ZshZsh123..");
        body.add("1_intent", "sign-up");
        body.add("0", "[\"$K1\"]");

        // 发送请求
        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(body, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(url, requestEntity, String.class);

        // 输出响应
        System.out.println("请求成功: " + response.getBody());
    }
}