package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.UserQuestionAnswerRecord;
import uno.linze.interview_question.service.UserQuestionAnswerRecordService;
import uno.linze.interview_question.mapper.UserQuestionAnswerRecordMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_question_answer_record(用户答题明细记录表（薄弱点定位核心数据）)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserQuestionAnswerRecordServiceImpl extends ServiceImpl<UserQuestionAnswerRecordMapper, UserQuestionAnswerRecord>
    implements UserQuestionAnswerRecordService{

}




