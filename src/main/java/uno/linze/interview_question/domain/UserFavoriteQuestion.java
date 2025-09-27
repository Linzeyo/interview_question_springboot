package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户收藏问题的记录表
 * @TableName user_favorite_question
 */
@TableName(value ="user_favorite_question")
@Data
public class UserFavoriteQuestion {
    /**
     * 收藏记录唯一ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 收藏用户ID
     */
    private Integer userId;

    /**
     * 被收藏问题ID
     */
    private Integer questionId;
}