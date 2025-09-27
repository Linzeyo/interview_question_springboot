package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.QuestionAudit;
import uno.linze.interview_question.service.QuestionAuditService;
import uno.linze.interview_question.mapper.QuestionAuditMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【question_audit(新问题或待修改问题的审核记录表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class QuestionAuditServiceImpl extends ServiceImpl<QuestionAuditMapper, QuestionAudit>
    implements QuestionAuditService{

}




