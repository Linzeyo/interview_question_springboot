package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.UserFavoriteAnswer;
import uno.linze.interview_question.service.UserFavoriteAnswerService;
import uno.linze.interview_question.mapper.UserFavoriteAnswerMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_favorite_answer(用户收藏答案的记录表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserFavoriteAnswerServiceImpl extends ServiceImpl<UserFavoriteAnswerMapper, UserFavoriteAnswer>
    implements UserFavoriteAnswerService{

}




