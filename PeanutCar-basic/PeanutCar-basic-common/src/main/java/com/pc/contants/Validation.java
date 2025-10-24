package com.pc.contants;

public class Validation {

    public static final String PHONE_PATTERN = "^1[3-9]\\d{9}$";

    //redis相关==========================
    public static final String REDIS_KEY_SMS = "sms:";

    public static final String REDIS_COURSE = "courseType:treeData";

    //rocketmq相关=======================

    public static final String ROCKETMQ_TOPIC_PUBLISH = "topic-publish";
    public static final String ROCKETMQ_TAGS_EMAIL = "tags-email";
    public static final String ROCKETMQ_TAGS_STATION = "tags-station";
    public static final String ROCKETMQ_TAGS_SMS = "tags-sms";
}
