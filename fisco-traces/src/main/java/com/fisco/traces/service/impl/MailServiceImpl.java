package com.fisco.traces.service.impl;

import com.fisco.traces.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;


@Service
public class MailServiceImpl implements MailService {

    /**
     * Java邮件发送器
     */
    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String USERNAME;


    @Override
    public void sendAlterEmail() throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        //邮箱发送者
        helper.setFrom(USERNAME);
        //收件人，可以为多个收件人，收件人之间用逗号隔开
        helper.setTo("2756864799@qq.com");
        // 邮箱标题
        helper.setSubject("平台安全防护告警处理通知");
        String content = null;
        content = "<!DOCTYPE html>\n" +
                "<html lang=\"zh-CN\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>DDoS攻击安全报警</title>\n" +
                "    <style>\n" +
                "        * {\n" +
                "            margin: 0;\n" +
                "            padding: 0;\n" +
                "            box-sizing: border-box;\n" +
                "        }\n" +
                "\n" +
                "        body {\n" +
                "            font-family: 'Microsoft YaHei', Arial, sans-serif;\n" +
                "            background: linear-gradient(135deg, #1a1a1a 0%, #2d2d2d 100%);\n" +
                "            color: white;\n" +
                "            padding: 20px;\n" +
                "            min-height: 100vh;\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            justify-content: center;\n" +
                "        }\n" +
                "\n" +
                "        .attack-alert-container {\n" +
                "            background: linear-gradient(145deg, #1a1a1a, #2d2d2d);\n" +
                "            border: 2px solid #ff4444;\n" +
                "            border-radius: 15px;\n" +
                "            width: 500px;\n" +
                "            max-width: 90vw;\n" +
                "            box-shadow: \n" +
                "                0 20px 40px rgba(0, 0, 0, 0.5),\n" +
                "                0 0 30px rgba(255, 68, 68, 0.3);\n" +
                "            overflow: hidden;\n" +
                "            animation: slideInDown 0.4s ease-out;\n" +
                "        }\n" +
                "\n" +
                "        .alert-header {\n" +
                "            background: linear-gradient(135deg, #ff4444, #cc3333);\n" +
                "            padding: 20px;\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            gap: 15px;\n" +
                "            position: relative;\n" +
                "        }\n" +
                "\n" +
                "        .alert-icon {\n" +
                "            position: relative;\n" +
                "            width: 50px;\n" +
                "            height: 50px;\n" +
                "            background: rgba(255, 255, 255, 0.2);\n" +
                "            border-radius: 50%;\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            justify-content: center;\n" +
                "        }\n" +
                "\n" +
                "        .alert-icon::before {\n" +
                "            content: \"⚠\";\n" +
                "            font-size: 24px;\n" +
                "            color: white;\n" +
                "            font-weight: bold;\n" +
                "        }\n" +
                "\n" +
                "        .alert-pulse {\n" +
                "            position: absolute;\n" +
                "            top: 0;\n" +
                "            left: 0;\n" +
                "            width: 100%;\n" +
                "            height: 100%;\n" +
                "            border: 2px solid rgba(255, 255, 255, 0.6);\n" +
                "            border-radius: 50%;\n" +
                "            animation: alertPulse 1.5s ease-in-out infinite;\n" +
                "        }\n" +
                "\n" +
                "        .alert-title {\n" +
                "            flex: 1;\n" +
                "            color: white;\n" +
                "        }\n" +
                "\n" +
                "        .alert-title h2 {\n" +
                "            margin: 0 0 5px 0;\n" +
                "            font-size: 20px;\n" +
                "            font-weight: bold;\n" +
                "        }\n" +
                "\n" +
                "        .alert-type {\n" +
                "            margin: 0;\n" +
                "            font-size: 14px;\n" +
                "            opacity: 0.9;\n" +
                "        }\n" +
                "\n" +
                "        .alert-body {\n" +
                "            padding: 25px;\n" +
                "            color: white;\n" +
                "        }\n" +
                "\n" +
                "        .attack-info {\n" +
                "            margin-bottom: 20px;\n" +
                "        }\n" +
                "\n" +
                "        .info-item {\n" +
                "            display: flex;\n" +
                "            justify-content: space-between;\n" +
                "            align-items: center;\n" +
                "            padding: 8px 0;\n" +
                "            border-bottom: 1px solid rgba(255, 255, 255, 0.1);\n" +
                "        }\n" +
                "\n" +
                "        .info-item:last-child {\n" +
                "            border-bottom: none;\n" +
                "        }\n" +
                "\n" +
                "        .info-label {\n" +
                "            font-size: 14px;\n" +
                "            color: #ccc;\n" +
                "            font-weight: 500;\n" +
                "        }\n" +
                "\n" +
                "        .info-value {\n" +
                "            font-size: 14px;\n" +
                "            color: white;\n" +
                "            font-weight: bold;\n" +
                "        }\n" +
                "\n" +
                "        .threat-level {\n" +
                "            color: #ff4444 !important;\n" +
                "            background: rgba(255, 68, 68, 0.2);\n" +
                "            padding: 2px 8px;\n" +
                "            border-radius: 4px;\n" +
                "            font-size: 12px;\n" +
                "        }\n" +
                "\n" +
                "        .attack-description {\n" +
                "            background: rgba(255, 68, 68, 0.1);\n" +
                "            border: 1px solid rgba(255, 68, 68, 0.3);\n" +
                "            border-radius: 8px;\n" +
                "            padding: 15px;\n" +
                "            margin-top: 15px;\n" +
                "        }\n" +
                "\n" +
                "        .attack-description p {\n" +
                "            margin: 0;\n" +
                "            font-size: 14px;\n" +
                "            line-height: 1.5;\n" +
                "            color: #ffcccc;\n" +
                "        }\n" +
                "\n" +
                "        .alert-footer {\n" +
                "            padding: 20px 25px;\n" +
                "            background: rgba(0, 0, 0, 0.3);\n" +
                "            display: flex;\n" +
                "            gap: 15px;\n" +
                "            justify-content: center;\n" +
                "        }\n" +
                "\n" +
                "        .btn {\n" +
                "            padding: 12px 25px;\n" +
                "            border-radius: 25px;\n" +
                "            text-decoration: none;\n" +
                "            font-weight: bold;\n" +
                "            font-size: 14px;\n" +
                "            transition: all 0.3s ease;\n" +
                "            display: inline-flex;\n" +
                "            align-items: center;\n" +
                "            gap: 8px;\n" +
                "            border: none;\n" +
                "            cursor: pointer;\n" +
                "        }\n" +
                "\n" +
                "        .handle-btn {\n" +
                "            background: linear-gradient(135deg, #ff4444, #cc3333);\n" +
                "            color: white;\n" +
                "        }\n" +
                "\n" +
                "        .handle-btn:hover {\n" +
                "            transform: translateY(-2px);\n" +
                "            box-shadow: 0 8px 20px rgba(255, 68, 68, 0.4);\n" +
                "        }\n" +
                "\n" +
                "        .detail-btn {\n" +
                "            background: rgba(255, 255, 255, 0.1);\n" +
                "            border: 1px solid rgba(255, 255, 255, 0.3);\n" +
                "            color: white;\n" +
                "        }\n" +
                "\n" +
                "        .detail-btn:hover {\n" +
                "            background: rgba(255, 255, 255, 0.2);\n" +
                "            transform: translateY(-2px);\n" +
                "        }\n" +
                "\n" +
                "        .btn-icon {\n" +
                "            font-size: 16px;\n" +
                "        }\n" +
                "\n" +
                "        .timestamp {\n" +
                "            text-align: center;\n" +
                "            padding: 15px;\n" +
                "            background: rgba(0, 0, 0, 0.2);\n" +
                "            font-size: 12px;\n" +
                "            color: #999;\n" +
                "            border-top: 1px solid rgba(255, 255, 255, 0.1);\n" +
                "        }\n" +
                "\n" +
                "        @keyframes slideInDown {\n" +
                "            from {\n" +
                "                transform: translateY(-50px);\n" +
                "                opacity: 0;\n" +
                "            }\n" +
                "            to {\n" +
                "                transform: translateY(0);\n" +
                "                opacity: 1;\n" +
                "            }\n" +
                "        }\n" +
                "\n" +
                "        @keyframes alertPulse {\n" +
                "            0%, 100% {\n" +
                "                opacity: 0.6;\n" +
                "                transform: scale(1);\n" +
                "            }\n" +
                "            50% {\n" +
                "                opacity: 1;\n" +
                "                transform: scale(1.1);\n" +
                "            }\n" +
                "        }\n" +
                "\n" +
                "        /* 邮件兼容性样式 */\n" +
                "        @media screen and (max-width: 600px) {\n" +
                "            .attack-alert-container {\n" +
                "                width: 100%;\n" +
                "                margin: 10px;\n" +
                "            }\n" +
                "            \n" +
                "            .alert-header {\n" +
                "                padding: 15px;\n" +
                "            }\n" +
                "            \n" +
                "            .alert-body {\n" +
                "                padding: 20px;\n" +
                "            }\n" +
                "            \n" +
                "            .alert-footer {\n" +
                "                flex-direction: column;\n" +
                "                align-items: center;\n" +
                "            }\n" +
                "            \n" +
                "            .btn {\n" +
                "                width: 100%;\n" +
                "                justify-content: center;\n" +
                "                margin-bottom: 10px;\n" +
                "            }\n" +
                "        }\n" +
                "\n" +
                "        /* 邮件客户端兼容性 */\n" +
                "        table {\n" +
                "            border-collapse: collapse;\n" +
                "            width: 100%;\n" +
                "        }\n" +
                "        \n" +
                "        .email-safe {\n" +
                "            background-color: #1a1a1a;\n" +
                "            color: #ffffff;\n" +
                "            font-family: Arial, sans-serif;\n" +
                "        }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"attack-alert-container\">\n" +
                "        <div class=\"alert-header\">\n" +
                "            <div class=\"alert-icon\">\n" +
                "                <div class=\"alert-pulse\"></div>\n" +
                "            </div>\n" +
                "            <div class=\"alert-title\">\n" +
                "                <h2>安全报警</h2>\n" +
                "                <p class=\"alert-type\">检测到DDoS攻击</p>\n" +
                "            </div>\n" +
                "        </div>\n" +
                "        \n" +
                "        <div class=\"alert-body\">\n" +
                "            <div class=\"attack-info\">\n" +
                "                <div class=\"info-item\">\n" +
                "                    <span class=\"info-label\">攻击来源:</span>\n" +
                "                    <span class=\"info-value\">境外IP</span>\n" +
                "                </div>\n" +
                "                <div class=\"info-item\">\n" +
                "                    <span class=\"info-label\">攻击IP:</span>\n" +
                "                    <span class=\"info-value\">192.168.1.100</span>\n" +
                "                </div>\n" +
                "                <div class=\"info-item\">\n" +
                "                    <span class=\"info-label\">攻击方式:</span>\n" +
                "                    <span class=\"info-value\">SYN Flood</span>\n" +
                "                </div>\n" +
                "                <div class=\"info-item\">\n" +
                "                    <span class=\"info-label\">检测时间:</span>\n" +
                "                    <span class=\"info-value\">2024-01-20 14:30:25</span>\n" +
                "                </div>\n" +
                "                <div class=\"info-item\">\n" +
                "                    <span class=\"info-label\">威胁等级:</span>\n" +
                "                    <span class=\"info-value threat-level\">高危</span>\n" +
                "                </div>\n" +
                "            </div>\n" +
                "            \n" +
                "            <div class=\"attack-description\">\n" +
                "                <p>检测到大量异常网络请求，疑似DDoS攻击正在进行中，建议立即采取防护措施。系统已自动启动初级防护，请管理员及时处理。</p>\n" +
                "            </div>\n" +
                "        </div>\n" +
                "        \n" +
                "        <div class=\"alert-footer\">\n" +
                "            <a href=\"#\" class=\"btn handle-btn\">\n" +
                "                <span class=\"btn-icon\">\uD83D\uDEE1</span>\n" +
                "                立即处理\n" +
                "            </a>\n" +
                "            <a href=\"#\" class=\"btn detail-btn\">\n" +
                "                <span class=\"btn-icon\">\uD83D\uDC41</span>\n" +
                "                查看详情\n" +
                "            </a>\n" +
                "        </div>\n" +
                "        \n" +
                "        <div class=\"timestamp\">\n" +
                "            邮件发送时间: <span id=\"email-time\">2024-01-20 14:30:25</span>\n" +
                "        </div>\n" +
                "    </div>\n" +
                "\n" +
                "    <script>\n" +
                "        // 更新邮件发送时间为当前时间\n" +
                "        document.getElementById('email-time').textContent = new Date().toLocaleString('zh-CN');\n" +
                "        \n" +
                "        // 如果需要动态更新攻击信息，可以使用以下函数\n" +
                "        function updateAttackInfo(attackData) {\n" +
                "            const infoItems = document.querySelectorAll('.info-value');\n" +
                "            if (attackData.source) infoItems[0].textContent = attackData.source;\n" +
                "            if (attackData.ip) infoItems[1].textContent = attackData.ip;\n" +
                "            if (attackData.method) infoItems[2].textContent = attackData.method;\n" +
                "            if (attackData.time) infoItems[3].textContent = attackData.time;\n" +
                "            if (attackData.level) infoItems[4].textContent = attackData.level;\n" +
                "            if (attackData.description) {\n" +
                "                document.querySelector('.attack-description p').textContent = attackData.description;\n" +
                "            }\n" +
                "        }\n" +
                "    </script>\n" +
                "</body>\n" +
                "</html>\n";
        helper.setText(content, true);
        mailSender.send(message);

    }
}
