package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.QuestionCategory;
import uno.linze.interview_question.service.QuestionCategoryService;
import uno.linze.interview_question.mapper.QuestionCategoryMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【question_category(问题分类字典表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class QuestionCategoryServiceImpl extends ServiceImpl<QuestionCategoryMapper, QuestionCategory>
    implements QuestionCategoryService{

}




