package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 问题标签字典表
 * @TableName question_tag
 */
@TableName(value ="question_tag")
@Data
public class QuestionTag {
    /**
     * 标签唯一ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 标签名称，如“Java”、“多线程”
     */
    private String tagName;

    /**
     * 标签权重（1-5，越高表示该标签在面试中越核心，用于路径优先级）
     */
    private Integer tagWeight;
}