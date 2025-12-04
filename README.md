# Claude Code マスター講座 - ランディングページ

Claude Codeを教えるための講座のランディングページです。Java + Spring Bootで実装されています。

## 📁 プロジェクト構成

```
claude-code-course/
├── pom.xml                                          # Maven設定ファイル
├── README.md                                        # このファイル
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── claudecode/
        │           └── course/
        │               ├── ClaudeCodeCourseApplication.java    # メインアプリケーション
        │               └── controller/
        │                   └── LandingController.java          # コントローラー
        └── resources/
            ├── application.properties                          # Spring Boot設定
            ├── templates/
            │   └── landing.html                               # ランディングページHTML
            └── static/
                └── css/
                    └── style.css                              # スタイルシート
```

## 🚀 実行方法

### 前提条件

以下がインストールされている必要があります：
- Java 17以上
- Maven 3.6以上

### 1. プロジェクトをビルド

```bash
cd claude-code-course
mvn clean install
```

### 2. アプリケーションを起動

```bash
mvn spring-boot:run
```

または、ビルドしたJARファイルを直接実行：

```bash
java -jar target/course-1.0.0.jar
```

### 3. ブラウザでアクセス

アプリケーションが起動したら、ブラウザで以下のURLにアクセスしてください：

```
http://localhost:8080
```

## 📄 ランディングページの内容

このランディングページには以下のセクションが含まれています：

1. **ヒーローセクション** - キャッチコピーと申し込みボタン
2. **講座概要** - 講座の特徴と魅力
3. **対象者** - どんな人が受講すべきか
4. **学べる内容** - 基礎から応用までのスキル
5. **カリキュラム概要** - 8週間の学習プログラム
6. **講師紹介** - 講師のプロフィールと実績
7. **受講の流れ** - 申し込みから受講開始まで
8. **料金プラン** - スタンダード、プレミアム、企業向けの3プラン
9. **FAQ** - よくある質問と回答
10. **CTA** - 最後の申し込み・問い合わせセクション

## 🎨 カスタマイズ方法

### テキストの変更

`src/main/resources/templates/landing.html` を編集してください。

### スタイルの変更

`src/main/resources/static/css/style.css` を編集してください。

### ポート番号の変更

`src/main/resources/application.properties` で以下の行を変更してください：

```properties
server.port=8080
```

## 📝 技術スタック

- **Java 17**
- **Spring Boot 3.2.0**
  - Spring Web
  - Thymeleaf（テンプレートエンジン）
  - Spring Boot DevTools
- **Maven**

## 📧 お問い合わせ

このプロジェクトについて質問がある場合は、以下までご連絡ください：

- Email: info@claude-code-course.example.com
- Tel: 0120-123-456

---

© 2025 Claude Code マスター講座. All rights reserved.
