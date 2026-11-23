package me.dkLee.springdeveloper.controller;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ExampleController {
    @GetMapping("/thymeleaf/example")
    @ResponseBody   // 리스판스바디는 데이터를 출력(example)
    public String thymeleaf() {
        // html은 리턴타입이 무조건 String
        return "example";
    }

    @GetMapping("/thymeleaf/example2")
    // 기본은 html 출력
    public String thymeleaf2(Model model) {
        Person person = new Person();
        person.setName("홍길동");
        person.setAge(23);
        person.setHobbies(List.of("운동", "독서", "영화감상", "음악평가", "요리"));
        person.setBlogId(1L);
        model.addAttribute("person", person);
//        타임리프 유틸리티 객체인 temporals를 사용하는데 today가 없어서 추가
        model.addAttribute("today", LocalDate.now());
        return "example";
    }
}


@Getter
@Setter
class Person {
    private String name;
    private  int age;
    private List<String> hobbies;
    private Long blogId; // 대표 블로그 글
}
