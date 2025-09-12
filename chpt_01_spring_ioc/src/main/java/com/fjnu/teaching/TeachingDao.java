package com.fjnu.teaching;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * @desc:
 * @author: Ping
 * @date: 2025/9/12 9:10
 */

public class TeachingDao {
    Log log = LogFactory.getLog(TeachingDao.class);

    public int insert(Teacher teacher, Course course) {
        log.info("insert a teaching record");
        return 0 ;
    }
    public int insert(Teaching teaching) {
        log.info("insert a teaching record");
        return 0 ;
    }

}
