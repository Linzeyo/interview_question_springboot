package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.UserFavoriteQuestion;
import uno.linze.interview_question.service.UserFavoriteQuestionService;
import uno.linze.interview_question.mapper.UserFavoriteQuestionMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_favorite_question(用户收藏问题的记录表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserFavoriteQuestionServiceImpl extends ServiceImpl<UserFavoriteQuestionMapper, UserFavoriteQuestion>
    implements UserFavoriteQuestionService{

}




