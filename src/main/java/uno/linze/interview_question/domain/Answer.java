package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 问题答案表
 * @TableName answer
 */
@TableName(value ="answer")
@Data
public class Answer {
    /**
     * 答案唯一ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 答案的详细内容
     */
    private String content;

    /**
     * 答案的点赞数量
     */
    private Integer voteCount;

    /**
     * 是否为标准答案（1:是，0:否，用于AI评分对比）
     */
    private Integer isStandard;
}