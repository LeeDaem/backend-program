package me.dkLee.springdeveloper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

// JPA Auditing(생성일시, 수정일시 등 엔티티 변경 이력 자동 기록) 기능을 활성화함
@EnableJpaAuditing
// 스프링 부트의 자동 설정, 컴포넌트 스캔(@ComponentScan), 설정 클래스 등록을 한 번에 처리함
// 최상위 패키지(me.dkLee.springdeveloper)에 위치하여 하위 패키지의 컨트롤러, 서비스, 레포지토리 등을 모두 스캔함
@SpringBootApplication
public class SpringBootDeveloperApplication {

    // 애플리케이션의 시작점(진입점) 역할을 수행하는 메인 메서드임
    public static void main(String[] args) {
        // 내장 톰캣 서버를 띄우고 스프링 애플리케이션 컨텍스트(빈 컨테이너)를 초기화하여 실행함
        SpringApplication.run(SpringBootDeveloperApplication.class, args);
    }
}