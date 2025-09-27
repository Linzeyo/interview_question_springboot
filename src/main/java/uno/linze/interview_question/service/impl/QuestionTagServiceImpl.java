package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.QuestionTag;
import uno.linze.interview_question.service.QuestionTagService;
import uno.linze.interview_question.mapper.QuestionTagMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【question_tag(问题标签字典表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class QuestionTagServiceImpl extends ServiceImpl<QuestionTagMapper, QuestionTag>
    implements QuestionTagService{

}




