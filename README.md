# 基隆景點瀏覽器（作業 1–3）

## 系統功能
- 用 jsoup 爬取旅遊王基隆市景點列表及各景點頁面，轉成 `Sight`（JavaBean）陣列。
- `GET /api/sights/{zone}` 回傳該區景點的 JSON。
- RWD 網頁：點選行政區顯示景點卡片，可展開照片與描述、開啟 Google Map；桌機一行三張，手機一行一張。

zone：`zhongshan`、`xinyi`、`renai`、`zhongzheng`、`anle`、`qidu`、`nuannuan`

## 架構概覽
`index.html`（Bootstrap 5.3.3）→ `SightController` → `KeelungSightsCrawler`（jsoup）→ `Sight[]`

## 版本
JDK 21、Maven 3.9。未使用 node。

## 安裝與執行
IntelliJ 開啟 `backend/pom.xml`，或：

    cd backend
    mvn spring-boot:run

啟動後開啟 http://127.0.0.1:8080/

作業 1 的程式片段在 `CrawlerDemo.java`，於 IntelliJ 直接執行。

## 測試方式
    curl http://127.0.0.1:8080/api/sights/qidu

網頁：點選各區按鈕，並用瀏覽器開發者工具的手機模式檢查版面。

## API 範例
    GET /api/sights/qidu

    [{"sightName":"泰安瀑布","zone":"七堵區","category":"風景區",
      "photoURL":"https://photo.network.com.tw/scenery/....jpg",
      "description":"...","address":"基隆市七堵區泰安路"}]

## 環境變數清單
無。

## 截圖
![七堵區 API 回傳結果](docs/api-qidu.png)

![景點瀏覽器網頁](docs/web.png)

## 公開網址
尚未部署。

## 已知限制
- 每次 API 呼叫都即時爬取，回應較慢。
- 依賴目標網站的 HTML 結構。
- 不在清單內的 zone 回傳空陣列。