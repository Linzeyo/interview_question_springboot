package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.UserAiModelKey;
import uno.linze.interview_question.service.UserAiModelKeyService;
import uno.linze.interview_question.mapper.UserAiModelKeyMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_ai_model_key(用户AI模型API Key存储表（安全存储用户自定义AI Key）)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserAiModelKeyServiceImpl extends ServiceImpl<UserAiModelKeyMapper, UserAiModelKey>
    implements UserAiModelKeyService{

}




