package com.example;
// TEST注解的测试方法必须公共、无参、无返回值
import com.example.common.Result;
import com.example.controller.AdminController;
import com.example.controller.AuditController;
import com.example.entity.Audit;
import com.example.entity.Params;
import okhttp3.*;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.swing.*;
import java.io.IOException;

@RunWith(SpringRunner.class)
@SpringBootTest
class SpringbootApplicationTests {
    private static final Logger log = LoggerFactory.getLogger(SpringbootApplicationTests.class);
    @Autowired
    private AdminController adminController;
    @Autowired
    private AuditController auditController;

    @Test
    void contextLoads() {
//        Result result1 = adminController.logout();
        Result result = auditController.save(new Audit());
        System.out.println(result);
    }

    public static void main(String[] args) throws IOException {
//        OkHttpClient client = new OkHttpClient();
//
//        MediaType mediaType = MediaType.parse("multipart/form-data");
//        RequestBody body = new MultipartBody.Builder().setType(MultipartBody.FORM)
//                .addFormDataPart("1_redirect_uri", "https://cursor.com/api/auth/callback")
//                .addFormDataPart("1_bot_detection_token", "0.Ldtov3Z3XjLAhx42dg_5MgMW7GycjLQkpIlmqAW2rXFXapH0vgnPG2jmWipOSoYA_CVpCbCTx1CjFmFipC0dAh20l6ZY3aunkuGZXNYx0nQ1a0AowmI938Q5NpM71D4_ICDRU2emS-WLNME1M0iUYGqsuMJU_2pbvYbOFWUMKhhu6gjVwcbVE7QgulWK5XIhpeJgr4PxFAyXlNYPmNx2KEMkJl5HHZ7m1oseUcWWpJtt6vRI-n9FHqtfqysVX2qSHoqsbQBty0r0rdIah2nSAn47_wunThTYyfRaLyEae4Z4WXLdU5-syKyt6KIHwU9y14XZgAj5pOPjFm0aIUgkEExS76rg9q0a_ujIcIaP5XwtBOr0C6-r4AmBoJgDmVoexHgQNGQlfY-BtYOpVn20enzSfopJMgka5ZVorg0scSSdmjmkxbbnCEDhZMXi4k6ZY9gCsWCufxFnsggiNioWOyrw0AZwxQPzuZLVNcVkF2PZcPnRYERke1rtWN_k4tIq-9VYNCvgKC09gZsy2oJW_3SSXLasIjs9gfeVTpEzFxLtcrJwA1KOxbngc8kIkhFqH-e6pEVRWeW7p4cudIS1G60bv4stMaeykMGfXuuc7wTsCIiZdbWa_yBueRNNVTMaPR-VHiNjddP0BMqXcmK9RZxebrJp_fnqubD82i5fL_NtUdhmxACVVO1xdLuaE7mPh2a8yZE9lBfEmkwVewCtPYVAIKA5DD6PHeduSA6l3eHJ_UfAIGdlKNIJeACK2rYWgPu8516bqEjW8oOL9LAZ6LWrG4NJf_6w7sqdH0JloAiz9xSMAreGicrqZpFoiifssOpU4-URXnrsmPlQU1GTUYzwTCMGpXWAuM7SEaFyjtg.r3MphvGJWLZalU9Bkedntw.9f162468fe4f3fd030665bdfebdac8f2d2eeab5b5bc963201b28099e4eac4e5d")
//                .addFormDataPart("1_first_name", "LIjju")
//                .addFormDataPart("1_last_name", "sasads")
//                .addFormDataPart("1_email", "nsvtwkl6ss61533@outlook.com")
//                .addFormDataPart("1_password", "Zshzsh123..")
//                .addFormDataPart("1_intent", "sign-up")
//                .addFormDataPart("0", "[\"$K1\"]")
//                .build();
//        Request request = new Request.Builder()
//                .url("https://authenticator.cursor.sh/sign-up/password?first_name=LIjju&last_name=sasads&email=nsvtwkl6ss61533%40outlook.com&redirect_uri=https%3A%2F%2Fcursor.com%2Fapi%2Fauth%2Fcallback")
//                .post(body)
//                .addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36")
//                .addHeader("Accept", "text/x-component")
//                .addHeader("Accept-Encoding", "gzip, deflate, br, zstd")
//                .addHeader("sec-ch-ua-platform", "\"Windows\"")
//                .addHeader("next-action", "770926d8148e29539286d20e1c1548d2aff6c0b9")
//                .addHeader("sec-ch-ua", "\"Not(A:Brand\";v=\"99\", \"Google Chrome\";v=\"133\", \"Chromium\";v=\"133\"")
//                .addHeader("sec-ch-ua-mobile", "?0")
//                .addHeader("next-router-state-tree", "%5B%22%22%2C%7B%22children%22%3A%5B%22(root)%22%2C%7B%22children%22%3A%5B%22sign-up%22%2C%7B%22children%22%3A%5B%22password%22%2C%7B%22children%22%3A%5B%22__PAGE__%3F%7B%5C%22first_name%5C%22%3A%5C%22LIjju%5C%22%2C%5C%22last_name%5C%22%3A%5C%22sasads%5C%22%2C%5C%22email%5C%22%3A%5C%22nsvtwkl6ss61533%40outlook.com%5C%22%2C%5C%22redirect_uri%5C%22%3A%5C%22https%3A%2F%2Fcursor.com%2Fapi%2Fauth%2Fcallback%5C%22%7D%22%2C%7B%7D%5D%7D%5D%7D%5D%7D%5D%7D%2Cnull%2Cnull%2Ctrue%5D")
//                .addHeader("content-type", "multipart/form-data; boundary=----WebKitFormBoundaryX0HrmzzGujLYjWYu")
//                .addHeader("origin", "https://authenticator.cursor.sh")
//                .addHeader("sec-fetch-site", "same-origin")
//                .addHeader("sec-fetch-mode", "cors")
//                .addHeader("sec-fetch-dest", "empty")
//                .addHeader("accept-language", "zh-CN,zh;q=0.9")
//                .addHeader("priority", "u=1, i")
//                .build();
//
//        // 发送请求
//        try (Response response = client.newCall(request).execute()) {
//            if (response.isSuccessful()) {
//                // 直接使用 response.body().string()，OkHttp 会根据响应头中的字符编码解析
//                System.out.println("请求成功: " + response.body().string());
//            } else {
//                System.out.println("请求失败: " + response.code() + " - " + response.message());
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
        OkHttpClient client = new OkHttpClient();

        MediaType mediaType = MediaType.parse("multipart/form-data");
        RequestBody body = new MultipartBody.Builder().setType(MultipartBody.FORM)
                .addFormDataPart("1_redirect_uri", "https://cursor.com/api/auth/callback")
                .addFormDataPart("1_bot_detection_token", "0.7seLvETbvFKAqpb8qsyhIGDZ1nsrsQviZqHQfuDXdfm23a-gWpSeiABFBo_0pdQSs8V27NOOVWf1Wo7UFbSDvhD__zwWo2NQptZLPwNzC0lozvhIweLcYugP8JugkWYEFedzAFkMhEhZsgpa7rFvRYkYfffErL-svPqgYF4xPs9hax2gAHXsnTxQdGStEo7tAY-WcJaz5QeombYFMzF8l-1hG0_jRFE1CACUWodex2PtABL5xja_zC21WQDnVVRX-oTC5FH7WWjjpwx9rPIzTNa2ePHHY9Ya51ABkQjixM4Bd4mfctyqDtXDi9k74Zpr9-UhUmWzXOWQWIa_RpaAI6S0YdZqQ0y-nxstIzxQGWToZ84nqiYuNaMaLu55ScIoKkiIc3v799a1YJvRzTB5RIKccnZmE2iR_dRl2jAedTtk31eO3DRAhYPxzYt1tvHBYYfBxF3wgaNRxuBy2lxX7HSE0ePI3hp5csIiWTORihPHyeedb23QJL8PUdsowNntlXnyOzGREb6wj9sLi2xikLJbiDtFPDXeB7N4ZMRMfDGBCLmqYpYS3qRx6pXOS3lloIwO3HmoPeVisDHOaFlAKRVS0W54AFGhl-FM8537aRBkbHq3L2mSqF2N2DvfpbqvmIpk4onEHhQ5XjpkX074PYvwCSdmI2PVK8SeSh0wypyFNy4ChUJj3ikIRPdvrdoCJGS59V35-korckc_p7vcyldltRURQhrNzdA4mFPM0Ex34jSlEiowgGehyET7ALkaLCzMvIS3lsvU7SPOYmTUr18Iy54fc5yp0Kcwm59K5158vDMOTx148UKDRS_mNNmGxR79EHi5owCI_Q0m7W_A6SHXm8zVMpKASYsoMoju9ZE.-iluKQjgh8mzLA5U1XZaUw.f8692d0f7923748ba2f750a431259af993c38c2d686e0a1425e07f2476eaae4d")
                .addFormDataPart("1_first_name", "LIjju")
                .addFormDataPart("1_last_name", "sasads")
                .addFormDataPart("1_email", "d5246a@outlook.com")
                .addFormDataPart("1_password", "Zshzsh123..")
                .addFormDataPart("1_intent", "sign-up")
                .addFormDataPart("0", "[\"$K1\"]")
                .build();
        Request request = new Request.Builder()
                .url("https://authenticator.cursor.sh/sign-up/password?first_name=LIjju&last_name=sasads&email=d5246a%40outlook.com&redirect_uri=https%3A%2F%2Fcursor.com%2Fapi%2Fauth%2Fcallback")
                .post(body)
                .addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36")
                .addHeader("Accept", "text/x-component")
//                .addHeader("Accept-Encoding", "gzip, deflate, br, zstd")
                .addHeader("sec-ch-ua-platform", "\"Windows\"")
                .addHeader("next-action", "770926d8148e29539286d20e1c1548d2aff6c0b9")
                .addHeader("sec-ch-ua", "\"Not(A:Brand\";v=\"99\", \"Google Chrome\";v=\"133\", \"Chromium\";v=\"133\"")
                .addHeader("sec-ch-ua-mobile", "?0")
                .addHeader("content-type", "multipart/form-data; boundary=----WebKitFormBoundaryX0HrmzzGujLYjWYu")
                .addHeader("origin", "https://authenticator.cursor.sh")
                .addHeader("sec-fetch-site", "same-origin")
                .addHeader("sec-fetch-mode", "cors")
                .addHeader("sec-fetch-dest", "empty")
                .addHeader("accept-language", "zh-CN,zh;q=0.9")
                .addHeader("priority", "u=1, i")
                .build();

        Response response = client.newCall(request).execute();
        if (response.isSuccessful()){
            System.out.println(response);
        }else {
            System.out.println(response);
        }

}

}
