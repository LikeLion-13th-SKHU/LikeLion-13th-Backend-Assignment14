package com.likelion.assignment14.library.api.dto.response;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@XmlRootElement(name = "results")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@NoArgsConstructor
public class BookListApiResponse {

    private Integer currentCount;
    private Integer matchCount;
    private Integer page;
    private Integer perPage;
    private Integer totalCount;

    @XmlElement(name = "data")
    private Data data;

    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class Data {

        // 핵심! item이 여러 개이므로 List<Item>
        @XmlElement(name = "item")
        private List<Item> item;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class Item {

        // 각 item 안에 col 여러 개
        @XmlElement(name = "col")
        private List<Col> col;

        public Map<String, String> toMap() {
            Map<String, String> map = new HashMap<>();
            if (col != null) {
                for (Col c : col) {
                    map.put(c.getName(), c.getValue());
                }
            }
            return map;
        }
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class Col {

        @XmlAttribute(name = "name")
        private String name;

        @XmlValue
        private String value;
    }
}
