package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.Answer;
import uno.linze.interview_question.service.AnswerService;
import uno.linze.interview_question.mapper.AnswerMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【answer(问题答案表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class AnswerServiceImpl extends ServiceImpl<AnswerMapper, Answer>
    implements AnswerService{

}




