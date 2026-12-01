package me.dkLee.springdeveloper.dao;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

// 해당 클래스를 JPA가 관리하는 엔티티로 지정하여 DB의 article 테이블과 매핑함
@Entity
// 모든 필드의 값을 조회하는 getter 메서드를 자동 생성함
@Getter
// 파라미터가 없는 기본 생성자를 protected 접근 제어자로 생성함
// 외부에서 아무런 값도 없는 빈 객체를 무분별하게 생성하여 불완전한 객체가 만들어지는 것을 방지함
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Article {

    // 해당 필드를 테이블의 기본키(Primary Key)로 지정함
    @Id
    // 기본키 생성을 DB에 위임하여 데이터가 삽입될 때마다 1씩 자동 증가(AUTO_INCREMENT)하도록 설정함
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // 엔티티 수정 시 해당 컬럼이 UPDATE 쿼리에 포함되지 않도록 변경을 제한함
    @Column(updatable = false)
    private Long id;

    // DB의 title 컬럼과 매핑하며, null 값을 허용하지 않음(NOT NULL 제약조건)
    @Column(nullable = false)
    private String title;

    // DB의 content 컬럼과 매핑하며, null 값을 허용하지 않음(NOT NULL 제약조건)
    @Column(nullable = false)
    private String content;

    // 엔티티가 생성되어 DB에 저장될 때의 시간을 자동으로 기록함 (메인 클래스의 @EnableJpaAuditing 및 리스너 설정 필요)
    @CreatedDate
    // 자바의 카멜 케이스(createdAt) 필드를 DB의 스네이크 케이스(created_at) 컬럼명과 매핑함
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // 빌더 패턴(Article.builder()...build())으로 객체를 생성할 수 있도록 생성자에 빌더를 적용함
    @Builder
    public Article(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // 영속 상태의 엔티티에서 제목과 본문 값을 변경하는 비즈니스 메서드로, 트랜잭션 내에서 JPA 변경 감지(Dirty Checking)를 통해 UPDATE 쿼리를 유도함
    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }
}