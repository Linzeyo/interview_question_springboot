package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.Question;
import uno.linze.interview_question.service.QuestionService;
import uno.linze.interview_question.mapper.QuestionMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【question(面试问题/题目主表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question>
    implements QuestionService{

}




