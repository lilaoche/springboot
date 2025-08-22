package com.example;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.MIME;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;

import java.io.IOException;

public class HttpClientExample {
    public static void main(String[] args) throws IOException {
        // Create HTTP client
        CloseableHttpClient client = HttpClients.createDefault();

        // Create POST request
        HttpPost postRequest = new HttpPost("https://authenticator.cursor.sh/sign-up/password?first_name=LIjju&last_name=sasads&email=d5246a%40outlook.com&redirect_uri=https%3A%2F%2Fcursor.com%2Fapi%2Fauth%2Fcallback");

        // Set headers
        postRequest.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36");
        postRequest.setHeader("Accept", "text/x-component");
        postRequest.setHeader("sec-ch-ua-platform", "\"Windows\"");
        postRequest.setHeader("next-action", "770926d8148e29539286d20e1c1548d2aff6c0b9");
        postRequest.setHeader("sec-ch-ua", "\"Not(A:Brand\";v=\"99\", \"Google Chrome\";v=\"133\", \"Chromium\";v=\"133\"");
        postRequest.setHeader("sec-ch-ua-mobile", "?0");
        postRequest.setHeader("content-type", "multipart/form-data; boundary=----WebKitFormBoundaryX0HrmzzGujLYjWYu");
        postRequest.setHeader("origin", "https://authenticator.cursor.sh");
        postRequest.setHeader("sec-fetch-site", "same-origin");
        postRequest.setHeader("sec-fetch-mode", "cors");
        postRequest.setHeader("sec-fetch-dest", "empty");
        postRequest.setHeader("accept-language", "zh-CN,zh;q=0.9");
        postRequest.setHeader("priority", "u=1, i");

        // Prepare multipart form-data
        HttpEntity entity = MultipartEntityBuilder.create()
//                .setMode(HttpMultipartMode.BROWSER_COMPATIBLE)
                .addTextBody("1_redirect_uri", "https://cursor.com/api/auth/callback")
                .addTextBody("1_bot_detection_token", "0.P6EgZIzdigmUhan02OOojPfTU6eAU6Ggrur3IB4Rr0hVX3gKHoz5-_YqXw3Joz0ft5OJmGbQ02jdcdVA1WRTkQUZAI_cLm_zZugwNsWQG7zklWJ-c03pPVWz_ZkI9Niv8TaXGqgGpUM-YC7qvaoQui9NFAKdP9VEfSLySvGBRaaG0ywgfPYK_9y0eVWsDnMJPeewDYE4vQ4NjXNI4h8wLCygjNTVl2BkqXywpRJt6fGqX22zDkUw0E7WPICfOJm9mgMXRrKOu4GWCKWbd-W8GhkILIY3Dp-gQg2_p4skYZEUO1J2P0CNuP6Co9jP3vM2icnaH-0sl4FlPTZAho_AbvASED6YDlv1UpdE9Lhb4nRbnFw0iM1vkDTuV9VBWPUc0eJRQph2bzCtX0w31MldyZa8QsQfPTirN5xG6ANEm4tWH10mRxizNmQkdI7SI-gRmophESwHM3PdNUSC0HaZMeuiQiIRSh3MPNIl99Z855wafTXnarqbdK3HBoKv7kQYSy9Azuv7owkue-Xd-R9IfNO4Rmm3suLMTDCsDvdA35UGICfr0KVQr7r1_4E99gGfbpWC4pGpuIgdEK6khUGbh5jjjO9wUih_M9EP6PKLgWj1rkZmxadVZRORs20PiQO2V1ZLbpMElUqCI13WAD3oejUKqtXGXrMyR50Yc9MRkAExfpEtQrQcDzlvORRQ_A1wtCUsoKy1XU9LXe_K7-WMSkL3EgF6zRe-Nwck8Mi5eDf1ax7fv9eS9G8HY2GSY9uvnfwoj_4nh46ldKoOx0i-X4aG6aiyqTNmCkFfWw-fNMp8p-6Ubvt4ftpiFOfagRk1T-87Cs5_RwIj0RYL6MwLa1U8faEx8OlhTFnRlXSoR6I.GRXwudPHxrCCel5sKfUgXg.6222aabacddc0a05e971d99d5f868e93442db5b3212508b58cce19be33adb9dd")
                .addTextBody("1_first_name", "LIjju")
                .addTextBody("1_last_name", "sasads")
                .addTextBody("1_email", "2715558526@qq.com")
                .addTextBody("1_password", "Zshzsh123..")
                .addTextBody("1_intent", "sign-up")
                .addTextBody("0", "[\"$K1\"]")
                .build();

        postRequest.setEntity(entity);

        // Execute request
        HttpResponse response = client.execute(postRequest);
        
        // Handle the response
            String responseString = EntityUtils.toString(response.getEntity());
            System.out.println(responseString);
    }
}
