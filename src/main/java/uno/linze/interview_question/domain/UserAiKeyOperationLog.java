package uno.linze.interview_question.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 用户AI模型Key操作日志表
 * @TableName user_ai_key_operation_log
 */
@TableName(value ="user_ai_key_operation_log")
@Data
public class UserAiKeyOperationLog {
    /**
     * 日志ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 操作用户ID
     */
    private Integer userId;

    /**
     * 关联user_ai_model_key的id
     */
    private Long aiKeyId;

    /**
     * 操作类型（create:创建，update:修改，disable:禁用，enable:启用）
     */
    private String operationType;

    /**
     * 操作时间
     */
    private Date operationTime;

    /**
     * 操作IP（便于追溯）
     */
    private String operationIp;
}