package com.storemanager.storemanager.chatgpt;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;

public class ChatGptService {


    public String parseLidlCheck(String file) {

        FirefoxOptions op = new FirefoxOptions();
        op.addPreference("general.useragent.override","Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:129.0) Gecko/20100101 Firefox/129.0");

        WebDriver driver = new FirefoxDriver(op);
        //addCockies(driver);

        driver.get("");
        return null;
    }

    private static void addCockies(WebDriver driver) {
        List.of(new Cookie("__cf_bm", "ovBe5w.yDqVtgqdjivKHErmD09aGKpLZZfZWjyTyrmU-1726729006-1.0.1.1-PSohAiNJM.hJuwd91Snr6MLNMddeCJlbHQ4VLe2A6B.yJMh_.ATZqDaMkiAFrNUv86boTHkk.FKSjF_UVYQdvQ"),
                new Cookie("__cflb", "04dTofELUVCxHqRn2XZf5LVyL7RyqZyJiQchSYRf4y"),
                new Cookie("__Host-next-auth.csrf-token", "ccbdee1d0e98d489617a44e141b1c50f1ecc96833298271aa509483fb47eb442|c8a81e84e58f88b65c9d3865517ec1cd3676d16f6a3fbc02faf5291bba86a08d"),
                new Cookie("__Secure-next-auth.callback-url", "https://chat-remix-onramp.unified-9.api.openai.com"),
                new Cookie("__Secure-next-auth.session-token", "eyJhbGciOiJkaXIiLCJlbmMiOiJBMjU2R0NNIn0..DAYZjh8lMb9yr-oV.wUI-dWvT6q4WFxXdxP7fFvhxL5-kv4_hl2h3s8TrNnRzYJYd5nwK4AQDsCpj-FvnsQhXVFfTeTvgoavfZBYhWJvaX5dos-TNoW0e8L-yZ-PSN4VFvtOfZO28dkMPpyjqoozZMAlo_VTwWsJx5YmrssGmq8p2Tr9a_mp7H8Yg37oDPtmzpR0l3HH4wsJ4NyD0N_VS9znNJABSesT2b4atN0To98Kdxvmok1IfVi0JKmZyME2GNn2rRCo7CyP9ZeiF8RIGmtiAmHUrhBMj__7KCQnchvZqy3AWG_1WA7sgC-CDVBa_9deO3q2X6uAHPOsopHm7jvHApXw97HD8cL0zE1pVW0l4idbFix8uZTc676STf6-nrTHr9uaoeravzkSc3wlIt4RALZVUDI4BOsLZGwXmaDopxDJdu9G57iKy7TeVq4e5QLoj7p7JqOxURkwLdu8-_…oYdq3iaHdZct-isJdbBeIfT5zneeNRDZqyI0kwaKgmNvzdv8v6TaUZGdyqXq2B76zIalj5ksGF21Qv1kcMRNmWG0hmxjfo2Ck6z5EoADrqLszgBouanTETXpuY7iHX7uWGN-UHBRfrN1fDOuPpSoYEbE8Ert3vD5r_U8YJv5vfdu83XecQGrvMUhx0BvcLiZjjnK-4fYqXFMXag715oiytko11zpQtrRzSZ1X2ixtvMmW6ASWZ2JtDz3EYHv-mryiqW7APHMFesOmykh9HU9RIBuMwCz9QpcTfrj--IaMeyg0FkzOQ2TGKy58NN1SckO-eLP1YWTY-YhEiYslClReekVlDwNajXqCQNQNcnuD4NQt0Q3VzPa79YovS2v8kXaO0RK0e3KB_qKCER-nGuUwjnC4-tAYvrwSP3kleZBoFhGIZggtgetLxSgSvmJt05rU2PfE7WXK3p0qtCk70NvJxGFnWfuTZEEg5xGp6o.wtLkCgvsr4HXleoJx6QUpg"),
                new Cookie("_cfuvid", "c2jBoR5tl_oUOh41MPJ0TEQj1gG4QKoayjLP8UahYpE-1726557676587-0.0.1.1-604800000"),
                new Cookie("cf_clearance", "gol2udijGNUV57p60aD.5i.bh4zG6qTMuc5NngPFchI-1726046774-1.2.1.1-YzgCMeJuw1TDpYB7b3hUoBe2172.qmygTyrfUUIXPgX2AeKRVheLCbTgbOzPZA0GSKJYmWnbzSBvt.JwZCkWzTUo_hBQ5YdlVeRnvV3OtqZ5FHXfjXi8wMuR3eTBJByEyz4TiCpQKQ8wYrSdgfFv8Af7tBR.jOW2GiuNuPshjVfqXROJbEJ3CwoNk0AW15eiQ10YL_w4uCgEN5ZxOiinYRYd6Vp1X_JN_sAmzWrrAYCtvhOVskVA.XUaE3STfW0dfAQbhWaY6C.tuc7LH_44P9oRdo1c0qtK68K5ZRA8OgnAMRWOOzorR7WS5d3j7Mm8Mo_h8qWdsVYzn9wYZZCPug"),
                new Cookie("intercom-device-id-dgkjq2bp", "ddaa03f2-4ec7-40fb-a511-57efec70509f"),
                new Cookie("oai-did", "00c2e1c4-9beb-4c3e-b1e8-c491fa4b2e09"),
                new Cookie("oai-dm-tgt-c-240329", "2024-04-02"),
                new Cookie("oai-hlib", "true"),
                new Cookie("oai-nav-state", "1")).forEach(c -> driver.manage().addCookie(c));
    }

}
