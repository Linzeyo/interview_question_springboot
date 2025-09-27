package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.Comment;
import uno.linze.interview_question.service.CommentService;
import uno.linze.interview_question.mapper.CommentMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【comment(答案评论表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment>
    implements CommentService{

}




