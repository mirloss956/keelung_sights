package com.example.keelung;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class KeelungSightsCrawler {
    private static final String LIST_URL =
            "https://www.travelking.com.tw/tourguide/taiwan/keelungcity/";

    private static final Map<String, String> ZONES = Map.of(
            "zhongshan", "中山區",
            "xinyi", "信義區",
            "renai", "仁愛區",
            "zhongzheng", "中正區",
            "anle", "安樂區",
            "qidu", "七堵區",
            "nuannuan", "暖暖區");

    public Sight[] getItems(String zone) {
        String zoneName = ZONES.get(zone);
        if (zoneName == null) {
            return new Sight[0];
        }
        List<Sight> sights = new ArrayList<>();
        for (String url : parseLinks(fetch(LIST_URL), zoneName)) {
            sights.add(parseSight(fetch(url), zoneName));
        }
        return sights.toArray(new Sight[0]);
    }

    private Document fetch(String url) {
        try {
            return Jsoup.connect(url).timeout(10_000).get();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** 第一層：下半部景點列表中，該區標題後面的連結。 */
    List<String> parseLinks(Document doc, String zoneName) {
        List<String> links = doc.select("h4:containsOwn(" + zoneName + ") + ul a[href]")
                .eachAttr("abs:href");
        if (links.isEmpty()) {
            throw new IllegalStateException("景點列表找不到 " + zoneName + "，請檢查選擇器");
        }
        return links;
    }

    /** 第二層：單一景點頁面。 */
    Sight parseSight(Document doc, String zoneName) {
        Sight sight = new Sight();
        sight.setSightName(doc.select("meta[itemprop=name]").attr("content"));
        sight.setZone(zoneName);
        sight.setCategory(doc.select("span[property=rdfs:label] strong").text());
        sight.setPhotoURL(doc.select("meta[itemprop=image]").attr("abs:content"));
        sight.setDescription(description(doc));
        sight.setAddress(doc.select("meta[itemprop=address]").attr("content"));
        return sight;
    }

    /** 內文區塊去掉小標題與編輯署名；meta description 只有第一段，故不使用。 */
    private String description(Document doc) {
        Element body = doc.selectFirst("div.text");
        if (body == null) {
            return "";
        }
        Element copy = body.clone();
        copy.select("h4, div:not(.text)").remove();
        return copy.text();
    }
}
