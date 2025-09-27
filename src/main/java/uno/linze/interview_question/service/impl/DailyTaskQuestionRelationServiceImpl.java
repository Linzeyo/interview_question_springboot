package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.DailyTaskQuestionRelation;
import uno.linze.interview_question.service.DailyTaskQuestionRelationService;
import uno.linze.interview_question.mapper.DailyTaskQuestionRelationMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【daily_task_question_relation(每日任务与题目的关联表（明确任务具体内容）)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class DailyTaskQuestionRelationServiceImpl extends ServiceImpl<DailyTaskQuestionRelationMapper, DailyTaskQuestionRelation>
    implements DailyTaskQuestionRelationService{

}




