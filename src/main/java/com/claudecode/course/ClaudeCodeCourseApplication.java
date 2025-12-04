package com.claudecode.course;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Claude Code講座ランディングページのメインアプリケーションクラス
 * Spring Bootアプリケーションのエントリーポイント
 */
@SpringBootApplication
public class ClaudeCodeCourseApplication {

    /**
     * アプリケーション起動メソッド
     * @param args コマンドライン引数
     */
    public static void main(String[] args) {
        SpringApplication.run(ClaudeCodeCourseApplication.class, args);
        System.out.println("Claude Code講座ランディングページが起動しました！");
        System.out.println("ブラウザで http://localhost:8080 にアクセスしてください。");
    }
}
