package com.claudecode.course.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * ランディングページのコントローラー
 * HTTPリクエストを受け取り、適切なビュー（HTMLテンプレート）を返す
 */
@Controller
public class LandingController {

    /**
     * トップページ（ランディングページ）へのGETリクエストを処理
     * @return landing.htmlテンプレートの名前
     */
    @GetMapping("/")
    public String index() {
        // resources/templates/landing.html を返す
        return "landing";
    }
}
