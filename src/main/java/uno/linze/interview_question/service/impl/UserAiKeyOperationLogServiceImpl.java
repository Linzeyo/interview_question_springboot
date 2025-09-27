package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.UserAiKeyOperationLog;
import uno.linze.interview_question.service.UserAiKeyOperationLogService;
import uno.linze.interview_question.mapper.UserAiKeyOperationLogMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_ai_key_operation_log(用户AI模型Key操作日志表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserAiKeyOperationLogServiceImpl extends ServiceImpl<UserAiKeyOperationLogMapper, UserAiKeyOperationLog>
    implements UserAiKeyOperationLogService{

}




