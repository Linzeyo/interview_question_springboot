package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 用户答题明细记录表（薄弱点定位核心数据）
 * @TableName user_question_answer_record
 */
@TableName(value ="user_question_answer_record")
@Data
public class UserQuestionAnswerRecord {
    /**
     * 答题记录ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 答题用户ID，关联user表
     */
    private Integer userId;

    /**
     * 答题的题目ID，关联question表
     */
    private Integer questionId;

    /**
     * 用户提交的答案内容（文字）
     */
    private String userAnswerContent;

    /**
     * AI评分（0-100分，基于标准答案对比）
     */
    private Integer answerScore;

    /**
     * 是否答对（1:是，0:否，得分≥60为对）
     */
    private Integer isCorrect;

    /**
     * 答题时间
     */
    private Date answerTime;

    /**
     * 答题耗时（秒，用于判断用户对题目是否熟练）
     */
    private Integer spendTime;

    /**
     * AI错误分析（如“缺少Redis分布式锁实现细节”）
     */
    private String errorAnalysis;
}