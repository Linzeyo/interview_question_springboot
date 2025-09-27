package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 新问题或待修改问题的审核记录表
 * @TableName question_audit
 */
@TableName(value ="question_audit")
@Data
public class QuestionAudit {
    /**
     * 审核记录唯一ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 需要审核的问题ID
     */
    private Integer questionId;

    /**
     * AI审核评分（0-100，辅助人工审核）
     */
    private Integer aiAuditScore;

    /**
     * AI审核意见（如“无重复，考点明确，建议通过”）
     */
    private String aiAuditComment;
}