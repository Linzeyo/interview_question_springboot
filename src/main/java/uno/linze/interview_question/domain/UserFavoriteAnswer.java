package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户收藏答案的记录表
 * @TableName user_favorite_answer
 */
@TableName(value ="user_favorite_answer")
@Data
public class UserFavoriteAnswer {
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
     * 被收藏答案ID
     */
    private Integer answerId;
}