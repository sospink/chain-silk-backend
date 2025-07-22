package com.fisco.traces.service;

import javax.mail.MessagingException;

public interface MailService {
    /**
     * 发送邮件的信息
     */
    void sendAlterEmail() throws MessagingException;

}
