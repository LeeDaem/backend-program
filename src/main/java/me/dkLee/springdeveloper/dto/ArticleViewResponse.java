package me.dkLee.springdeveloper.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import me.dkLee.springdeveloper.dao.Article;

import java.time.LocalDateTime;

// 타임리프(Thymeleaf) 등 뷰(View) 템플릿에서 각 필드의 값을 읽을 수 있도록 getter 메서드를 자동 생성함
@Getter
// 파라미터가 없는 기본 생성자를 자동 생성함
// 글 작성 화면 등 빈 DTO 객체가 필요한 뷰(예: newArticle.html)에서 객체를 생성할 수 있도록 지원함
@NoArgsConstructor
public class ArticleViewResponse {

    // 화면에 전달할 게시글 고유 번호(PK)
    private Long id;
    // 화면에 출력할 게시글 제목
    private String title;
    // 화면에 출력할 게시글 본문 내용
    private String content;
    // 화면에 출력할 게시글 최초 작성 일시
    private LocalDateTime createdAt;
    // 화면에 출력할 게시글 최종 수정 일시
    private LocalDateTime updatedAt;

    // DB 엔티티(Article)를 인자로 받아 뷰 전용 DTO 객체로 변환하는 생성자임
    // 엔티티를 화면 계층에 직접 노출하지 않고 필요한 데이터만 안전하게 추출하여 담기 위해 사용함
    public ArticleViewResponse(Article article) {
        // 엔티티에서 각 필드 값을 추출하여 DTO의 필드에 초기화함
        this.id = article.getId();
        this.title = article.getTitle();
        this.content = article.getContent();
        this.createdAt = article.getCreatedAt();
        this.updatedAt = article.getUpdatedAt();
    }
}