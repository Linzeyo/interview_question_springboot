package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 每日任务与题目的关联表（明确任务具体内容）
 * @TableName daily_task_question_relation
 */
@TableName(value ="daily_task_question_relation")
@Data
public class DailyTaskQuestionRelation {
    /**
     * 关联ID，主键，自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 关联每日任务ID
     */
    private Integer dailyTaskId;

    /**
     * 关联题目ID
     */
    private Integer questionId;

    /**
     * 题目顺序（1,2,3...，按难度/知识点排序）
     */
    private Integer questionOrder;

    /**
     * 是否完成（1:是，0:否）
     */
    private Integer isCompleted;

    /**
     * 完成时间
     */
    private Date completedTime;
}