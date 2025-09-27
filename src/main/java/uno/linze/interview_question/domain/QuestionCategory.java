package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 问题分类字典表
 * @TableName question_category
 */
@TableName(value ="question_category")
@Data
public class QuestionCategory {
    /**
     * 分类唯一ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 分类名称，如“后端”、“前端”
     */
    private String categoryName;
}