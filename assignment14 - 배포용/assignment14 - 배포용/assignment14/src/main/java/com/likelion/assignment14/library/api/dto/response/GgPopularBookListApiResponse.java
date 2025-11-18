package com.likelion.assignment14.library.api.dto.response;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@XmlRootElement(name = "Poplitloanbook")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@NoArgsConstructor
public class GgPopularBookListApiResponse {

    @XmlElement(name = "head")
    private List<Head> headList;

    @XmlElement(name = "row")
    private List<Row> rows;

    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class Head {

        @XmlElement(name = "list_total_count")
        private Integer listTotalCount;

        @XmlElement(name = "RESULT")
        private Result result;

        @XmlElement(name = "api_version")
        private String apiVersion;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class Result {

        @XmlElement(name = "CODE")
        private String code;

        @XmlElement(name = "MESSAGE")
        private String message;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class Row {

        @XmlElement(name = "STD_YM")
        private String stdYm;

        @XmlElement(name = "RKI_NO")
        private Integer rkiNo;

        @XmlElement(name = "BOOK_NM_INFO")
        private String bookName;

        @XmlElement(name = "AUTHOR_NM_INFO")
        private String authorName;

        @XmlElement(name = "PUBLSHCMPY_NM")
        private String publisher;

        @XmlElement(name = "PUBLCATN_YY")
        private String publishYear;

        @XmlElement(name = "VOLM_CNT")
        private String volumeCount;

        @XmlElement(name = "BOOK_IMAGE_URL")
        private String bookImageUrl;
    }
}

