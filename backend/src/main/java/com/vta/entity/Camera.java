package com.vta.entity;

import com.vta.enums.CameraStatus;
import com.vta.enums.CameraType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "cameras")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Camera extends BaseEntity {

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "location", length = 255)
    private String location;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 20)
    private CameraType type;

    @Column(name = "url", length = 500)
    private String url;

    @Column(name = "username", length = 100)
    private String username;

    @Column(name = "password", length = 100)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private CameraStatus status = CameraStatus.OFFLINE;

    @Column(name = "speed_limit")
    private Integer speedLimit;

    @Column(name = "direction", length = 20)
    private String direction;

    @Column(name = "lane_count")
    private Integer laneCount;

    @Column(name = "last_heartbeat_at")
    private LocalDateTime lastHeartbeatAt;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "rtsp_url", length = 500)
    private String rtspUrl;

    @Column(name = "stream_url", length = 500)
    private String streamUrl;

    @OneToMany(mappedBy = "camera")
    @Builder.Default
    private Set<VehicleDetection> detections = new HashSet<>();

    @OneToMany(mappedBy = "camera")
    @Builder.Default
    private Set<Trip> trips = new HashSet<>();

    @OneToMany(mappedBy = "camera")
    @Builder.Default
    private Set<Alert> alerts = new HashSet<>();
}
