package uno.linze.interview_question;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@MapperScan("uno.linze.interview_question.mapper")
@SpringBootApplication
public class InterviewQuestionApplication {

    public static void main(String[] args) {
        SpringApplication.run(InterviewQuestionApplication.class, args);
    }

}
