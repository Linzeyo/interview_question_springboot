package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.UserVoteComment;
import uno.linze.interview_question.service.UserVoteCommentService;
import uno.linze.interview_question.mapper.UserVoteCommentMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_vote_comment(用户对评论的点赞记录表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserVoteCommentServiceImpl extends ServiceImpl<UserVoteCommentMapper, UserVoteComment>
    implements UserVoteCommentService{

}




