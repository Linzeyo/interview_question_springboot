package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.QuestionTagRelation;
import uno.linze.interview_question.service.QuestionTagRelationService;
import uno.linze.interview_question.mapper.QuestionTagRelationMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【question_tag_relation(问题与标签的多对多关联表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class QuestionTagRelationServiceImpl extends ServiceImpl<QuestionTagRelationMapper, QuestionTagRelation>
    implements QuestionTagRelationService{

}




