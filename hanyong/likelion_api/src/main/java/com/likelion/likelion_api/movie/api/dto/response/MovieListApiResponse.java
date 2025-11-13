package com.likelion.likelion_api.movie.api.dto.response;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@XmlRootElement(name = "response")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@NoArgsConstructor
public class MovieListApiResponse {
    //응답 헤더
    private Header header;

    //응답 본문
    private Body body;

    //응답 헤더 정보
    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class Header{
        //결과 코드
        private String resultCode;

        //결과 메세지
        private String resultMsg;
    }
    //응답 본문 데이터, xml형식 순서에 맞게 추가
    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class Body{
        //영화 목록
        private Items items;
        //페이지 번호
        private Integer pageNo;
        //페이지 당 행수
        private Integer numOfRows;
        //전체 건수
        private Integer totalCount;
    }

    //영화 아이템 목록
    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class Items{
        //영화 배열
        @XmlElement(name = "item")
        private List<MovieListItem> item;
    }

    //영화 리스트 정보
    @XmlAccessorType(XmlAccessType.FIELD)
    @Getter
    @NoArgsConstructor
    public static class MovieListItem{
        //장르
        private String coreHarmRsn;
        //감동
        private String direName;
        //나라
        private String prodcNatnlName;
        //제목
        private String useTitle;
        //연령고지
        private String gradeName;
    }
}
