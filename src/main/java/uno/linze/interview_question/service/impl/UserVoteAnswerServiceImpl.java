package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.UserVoteAnswer;
import uno.linze.interview_question.service.UserVoteAnswerService;
import uno.linze.interview_question.mapper.UserVoteAnswerMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_vote_answer(用户对答案的点赞记录表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserVoteAnswerServiceImpl extends ServiceImpl<UserVoteAnswerMapper, UserVoteAnswer>
    implements UserVoteAnswerService{

}




