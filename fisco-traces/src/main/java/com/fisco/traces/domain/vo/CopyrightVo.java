package com.fisco.traces.domain.vo;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CopyrightVo {

    private String name;

    private String idCard;

    private String phone;

    private String email;

    private String  address;

    private String workName;

    private String workType;

    private String workTime;

    private String workDesc;

    private String workFile;

}
