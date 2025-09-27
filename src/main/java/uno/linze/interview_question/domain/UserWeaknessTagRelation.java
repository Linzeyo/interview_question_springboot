package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户薄弱点与标签的关联表（记录具体薄弱项）
 * @TableName user_weakness_tag_relation
 */
@TableName(value ="user_weakness_tag_relation")
@Data
public class UserWeaknessTagRelation {
    /**
     * 关联ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 关联薄弱点报告ID
     */
    private Integer weaknessReportId;

    /**
     * 薄弱标签ID，关联question_tag表
     */
    private Integer tagId;

    /**
     * 薄弱程度（1:轻微，2:中度，3:严重）
     */
    private Integer weaknessLevel;

    /**
     * 薄弱原因（如“3道Redis题得分均＜50分”）
     */
    private String reason;

    /**
     * 建议补充练习的题目数量
     */
    private Integer suggestedQuestionCount;
}