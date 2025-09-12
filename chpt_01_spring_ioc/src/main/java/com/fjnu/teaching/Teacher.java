package com.fjnu.teaching;

import lombok.Data;

import java.io.Serializable;

/**
 * @desc:
 * @author: Ping
 * @date: 2025/9/12 9:03
 *
 * java bean/pojo:
 *    entity/model
 *    vo
 *    dto
 *
 *
 *
 */

@Data
public class Teacher implements Serializable {

    private String id ;
    private String name ;

}
