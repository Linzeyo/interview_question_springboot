package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 用户主表
 * @TableName user
 */
@TableName(value ="user")
@Data
public class User {
    /**
     * 用户ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 登录用户名，唯一标识
     */
    private String username;

    /**
     * 加密存储的密码
     */
    private String password;

    /**
     * 用户对外显示的昵称
     */
    private String nickname;

    /**
     * 用户电子邮件地址，唯一标识
     */
    private String email;

    /**
     * 用户创建时间（注册时间）
     */
    private Date createdAt;

    /**
     * 用户目标岗位（如“Java后端开发”，用于个性化路径匹配）
     */
    private String targetPosition;
}