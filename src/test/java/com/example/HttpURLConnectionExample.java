package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class HttpURLConnectionExample {
    public static void main(String[] args) throws IOException {
        // 请求 URL
        String url = "https://authenticator.cursor.sh/sign-up/password?first_name=LIjju&last_name=sasads&email=2715558526%40qq.com&redirect_uri=https%3A%2F%2Fcursor.com%2Fapi%2Fauth%2Fcallback";

        // 创建连接
        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
        connection.setRequestMethod("POST");
        connection.setDoOutput(true);

        // 设置请求头
        connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36");
        connection.setRequestProperty("Accept", "text/x-component");
        connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=----WebKitFormBoundaryX0HrmzzGujLYjWYu");
        connection.setRequestProperty("Accept-Encoding", "gzip, deflate, br, zstd");

        // 构建请求体
        String boundary = "----WebKitFormBoundaryX0HrmzzGujLYjWYu";
        String formData = "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"1_redirect_uri\"\r\n\r\n"
                + "https://cursor.com/api/auth/callback\r\n"
                + "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"1_bot_detection_token\"\r\n\r\n"
                + "0.L5tfuOcENg_gvGtEyhCT4Lo_hL6MfcO5tLeBKL2IZkhSjvdVqa7Yrm868XvkvbxX3KeVegieQoW5BRw8QhIzxw6aAlCEROm3WJSwvyxhllw4ZbtzK4Xk8N7wdc0iqY_p3IpkzbpHpKBnnnNrYDn2YzEE6-OG_WK7juPwjr7U0DYmrlc2CRUrzA2VGjXSwpPegw7IIu8zqxorHVyLpNjTCsr-RcRIt_p21UlbfoM6buABeMg7h7Aab8uCjYywHKn3g42g1NXlD6vlHWtp4ul6oMUd8_6zSgBuIUpnSXFyX9kCsPwaWSMw9Ua0d1th1v93NiWx-ipi8Sk2lvCr44YrJEkrhrSw6HYlt50BDOBZbDRdkRukG__tlAOnGiGEkZhQ1rxcUV4OpBnTljHm7EGGYuLvCxDtNNaflHgGDChGvSMTbkmSyPXmNvrdsNSSMJ3_kbZKg4iSgI4zIORyFUeSWTT84WSQbMUwuJbQky8nXuLlkHz7dtXuEnlOgQaqncmdqJ4iB8AilDblVrSOGAL_YVnKrUSzL_L_GYspHkPglFaBQVsS5xhRFd13RKNs2z5Tg_RaHZUDNx_9TIqaVdYPjOvwHqYWAWNaRCrGIaSp01RKy4HAlIbEckTPp9OkIqylRrC0kPGhWCSggwJpTpINHxKzIkXSXqkzEjMEVOOwvr05xjJfJVcAv__QSXhoac-i5HAT6r0gIw1_pSvqKaX79ExARLU2NL5TJpiUsbSZtgIcoyx51c524G1cbsSadX4sBEQHU-YwZOoUvpGl7IRWNPiyBWrfw-Rg1-uSc9sH9cSezb4S9SOpL5xCUuHozE597ZxCG19yjyTIreETxwpzpPBo63BwYjQ6deoLg6GEDr0.RSViv6QdnEpn-jUeBg32AA\r\n"
                + "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"1_first_name\"\r\n\r\n"
                + "LIjju\r\n"
                + "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"1_last_name\"\r\n\r\n"
                + "sasads\r\n"
                + "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"1_email\"\r\n\r\n"
                + "2715558526@qq.com\r\n"
                + "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"1_password\"\r\n\r\n"
                + "ZshZsh123..\r\n"
                + "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"1_intent\"\r\n\r\n"
                + "sign-up\r\n"
                + "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"0\"\r\n\r\n"
                + "[\"$K1\"]\r\n"
                + "--" + boundary + "--\r\n";

        // 发送请求体
        try (OutputStream os = connection.getOutputStream()) {
            byte[] input = formData.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        // 读取响应
        try (BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
            StringBuilder response = new StringBuilder();
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
            }
            System.out.println("请求成功: " + response);
        } catch (IOException e) {
            // 处理错误响应
            try (BufferedReader br = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8))) {
                StringBuilder errorResponse = new StringBuilder();
                String errorLine;
                while ((errorLine = br.readLine()) != null) {
                    errorResponse.append(errorLine.trim());
                }
                System.out.println("请求失败: " + errorResponse);
            }
        }
    }
}