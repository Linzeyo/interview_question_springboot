package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户标记已掌握问题的记录表
 * @TableName user_understood_question
 */
@TableName(value ="user_understood_question")
@Data
public class UserUnderstoodQuestion {
    /**
     * 记录唯一ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 标记用户ID
     */
    private Integer userId;

    /**
     * 被标记问题ID
     */
    private Integer questionId;
}