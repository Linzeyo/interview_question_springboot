package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 答案与问题的多对多关联及答案提交记录表
 * @TableName answer_question_relation
 */
@TableName(value ="answer_question_relation")
@Data
public class AnswerQuestionRelation {
    /**
     * 关联表唯一ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 关联到answer表的答案ID
     */
    private Integer answerId;

    /**
     * 关联到question表的题目ID
     */
    private Integer questionId;

    /**
     * 提交此答案的用户ID（0表示系统默认答案）
     */
    private Integer userId;
}