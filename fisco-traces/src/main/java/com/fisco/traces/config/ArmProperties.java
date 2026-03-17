package com.fisco.traces.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * JetArm 机械臂设备配置
 * SSH 控制和深度相机视频流共用同一台 Jetson Nano
 */
@Component
public class ArmProperties {

    @Value("${jetArm.host:192.168.222.180}")
    public String host;

    @Value("${jetArm.videoPort:8080}")
    public int videoPort;

    @Value("${jetArm.videoTopic:/depth_cam/rgb/image_raw}")
    public String videoTopic;
}
