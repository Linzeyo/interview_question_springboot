package uno.linze.interview_question.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_question.domain.User;
import uno.linze.interview_question.service.UserService;
import uno.linze.interview_question.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user(用户主表)】的数据库操作Service实现
* @createDate 2025-09-27 12:57:25
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

}




