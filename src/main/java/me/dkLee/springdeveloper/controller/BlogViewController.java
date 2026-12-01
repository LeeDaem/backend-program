package me.dkLee.springdeveloper.controller;

import lombok.RequiredArgsConstructor;
import me.dkLee.springdeveloper.dao.Article;
import me.dkLee.springdeveloper.dto.ArticleViewResponse;
import me.dkLee.springdeveloper.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

// 뷰(HTML 화면)를 반환하는 스프링 MVC 컨트롤러로 빈 등록함 (JSON을 반환하는 @RestController와 구분됨)
@Controller
// final이 붙은 필드의 생성자를 자동으로 생성하여 의존성을 주입함
@RequiredArgsConstructor
public class BlogViewController {

    // 비즈니스 로직(게시글 조회 등)을 처리할 서비스 객체 주입
    private final BlogService blogService;

    // 클라이언트의 GET /articles 요청을 처리하는 메서드 매핑
    @GetMapping("/articles")
    public String getArticles(Model model) {
        // 서비스를 통해 DB에 저장된 전체 게시글 엔티티 목록을 조회함
        List<Article> articles = blogService.findAll();
        // 조회한 Article 엔티티 리스트를 스트림으로 변환한 뒤, 각 요소를 뷰 전달용 DTO(ArticleViewResponse)로 매핑하여 새 리스트로 수집함
        List<ArticleViewResponse> result = articles.stream()
                .map(ArticleViewResponse::new)
                .toList();
        // 변환된 DTO 리스트를 "articles"라는 키 이름으로 Model 객체에 담아 뷰(HTML)로 전달함
        model.addAttribute("articles", result);
        // resources/templates/articleList.html 템플릿 파일을 찾아 렌더링하도록 뷰 이름 반환함
        return "articleList";
    }

    // 클라이언트의 GET /articles/{id} 단건 상세 페이지 요청을 처리하는 메서드 매핑
    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable Long id, Model model) {
        // URL 경로 변수({id})로 전달받은 고유 번호를 이용해 서비스를 통해 DB에서 해당 게시글 엔티티를 단건 조회함
        Article article = blogService.getById(id);
        // 조회한 Article 엔티티를 뷰 전달용 DTO(ArticleViewResponse)로 변환한 뒤 "article"이라는 키 이름으로 Model에 담음
        model.addAttribute("article", new ArticleViewResponse(article));
        // resources/templates/articleView.html 템플릿 파일을 찾아 렌더링하도록 뷰 이름 반환함
        return "articleView";
    }
}