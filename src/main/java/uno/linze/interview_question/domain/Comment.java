package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 答案评论表
 * @TableName comment
 */
@TableName(value ="comment")
@Data
public class Comment {
    /**
     * 评论的唯一ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 评论的详细内容
     */
    private String content;

    /**
     * 发表评论的用户ID
     */
    private Integer userId;

    /**
     * 评论所属的答案ID
     */
    private Integer answerId;

    /**
     * 父评论ID（一级评论为0）
     */
    private Integer parentCommentId;

    /**
     * 评论的点赞数量
     */
    private Integer voteCount;

    /**
     * 评论的创建时间
     */
    private Date createdAt;
}