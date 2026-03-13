package com.lingyu.anno;

import com.lingyu.validation.StateValidation;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;
//元注解,体现在帮助文档上
@Documented
//元注解，决定作用在哪些属性，参数，方法上
@Target({ ElementType.FIELD})
//元注解,决定是否保留，保留到编译时或是保留到运行时
@Retention(RetentionPolicy.RUNTIME)
//用于谁给这个校验提供规则
@Constraint(
        validatedBy = {StateValidation.class}
)
public @interface State {
    //校验失败提示信息
    String message() default "{state参数的值只能是已发布或者草稿}";
    //指定分组
    Class<?>[] groups() default {};
    //负载 获取到state附加信息
    Class<? extends Payload>[] payload() default {};
}
