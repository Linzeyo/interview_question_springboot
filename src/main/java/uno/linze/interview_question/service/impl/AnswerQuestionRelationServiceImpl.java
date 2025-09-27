package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.AnswerQuestionRelation;
import uno.linze.interview_question.service.AnswerQuestionRelationService;
import uno.linze.interview_question.mapper.AnswerQuestionRelationMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【answer_question_relation(答案与问题的多对多关联及答案提交记录表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class AnswerQuestionRelationServiceImpl extends ServiceImpl<AnswerQuestionRelationMapper, AnswerQuestionRelation>
    implements AnswerQuestionRelationService{

}




