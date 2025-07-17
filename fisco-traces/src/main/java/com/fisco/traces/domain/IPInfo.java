package com.fisco.traces.domain;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IPInfo {
    private String ip;
    private String address;
    private String time;
}
