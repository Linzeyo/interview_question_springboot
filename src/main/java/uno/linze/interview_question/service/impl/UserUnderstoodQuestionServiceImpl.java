package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.UserUnderstoodQuestion;
import uno.linze.interview_question.service.UserUnderstoodQuestionService;
import uno.linze.interview_question.mapper.UserUnderstoodQuestionMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_understood_question(用户标记已掌握问题的记录表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserUnderstoodQuestionServiceImpl extends ServiceImpl<UserUnderstoodQuestionMapper, UserUnderstoodQuestion>
    implements UserUnderstoodQuestionService{

}




