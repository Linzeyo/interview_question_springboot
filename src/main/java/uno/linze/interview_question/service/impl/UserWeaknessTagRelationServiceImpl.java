package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.UserWeaknessTagRelation;
import uno.linze.interview_question.service.UserWeaknessTagRelationService;
import uno.linze.interview_question.mapper.UserWeaknessTagRelationMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_weakness_tag_relation(用户薄弱点与标签的关联表（记录具体薄弱项）)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserWeaknessTagRelationServiceImpl extends ServiceImpl<UserWeaknessTagRelationMapper, UserWeaknessTagRelation>
    implements UserWeaknessTagRelationService{

}




