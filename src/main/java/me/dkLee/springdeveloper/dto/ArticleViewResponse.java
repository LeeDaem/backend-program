package me.dkLee.springdeveloper.dto;

import lombok.Getter;
import me.dkLee.springdeveloper.dao.Article;

// 타임리프(Thymeleaf) 등 뷰(View) 템플릿에서 각 필드의 값을 읽을 수 있도록 getter 메서드를 자동 생성함
@Getter
public class ArticleViewResponse {

    // 화면에 전달할 게시글 고유 번호(PK)
    private Long id;
    // 화면에 출력할 게시글 제목
    private String title;
    // 화면에 출력할 게시글 본문 내용
    private String content;

    // DB 엔티티(Article)를 인자로 받아 뷰 전용 DTO 객체로 변환하는 생성자임
    // 엔티티를 화면 계층에 직접 노출하지 않고 필요한 데이터만 안전하게 추출하여 담기 위해 사용함
    public ArticleViewResponse(Article article) {
        this.id = article.getId();
        this.title = article.getTitle();
        this.content = article.getContent();
    }
}