# 基隆景點爬蟲與 Web API（作業 1、2）

## 系統功能
- 用 jsoup 爬取旅遊王基隆市景點列表及各景點頁面，轉成 `Sight`（JavaBean）陣列。
- `GET /api/sights/{zone}` 回傳該區景點的 JSON。

zone：`zhongshan`、`xinyi`、`renai`、`zhongzheng`、`anle`、`qidu`、`nuannuan`

## 架構概覽
`SightController` → `KeelungSightsCrawler`（jsoup）→ `Sight[]`

## 版本
JDK 21、Maven 3.9。未使用 node。

## 安裝與執行
IntelliJ 開啟 `backend/pom.xml`，或：

    cd backend
    mvn spring-boot:run

作業 1 的程式片段在 `CrawlerDemo.java`，於 IntelliJ 直接執行。

## 測試方式
    curl http://127.0.0.1:8080/api/sights/qidu

## API 範例
    GET /api/sights/qidu

    [{"sightName":"泰安瀑布","zone":"七堵區","category":"風景區",
      "photoURL":"https://photo.network.com.tw/scenery/....jpg",
      "description":"...","address":"基隆市七堵區泰安路"}]

## 環境變數清單
無。

## 截圖
![七堵區 API 回傳結果](docs/api-qidu.png)

## 公開網址
尚未部署。

## 已知限制
- 每次 API 呼叫都即時爬取，回應較慢。
- 依賴目標網站的 HTML 結構。
- 不在清單內的 zone 回傳空陣列。
