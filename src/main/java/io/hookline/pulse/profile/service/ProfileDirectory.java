package io.hookline.pulse.profile.service;

import io.hookline.pulse.profile.model.DeviceProfile;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/profiles")
public class ProfileDirectory {

    private static final Logger logger = LoggerFactory.getLogger(ProfileDirectory.class);
    private final Map<String, DeviceProfile> seedProfiles = new ConcurrentHashMap<>();

    @GetMapping("/{deviceId}")
    @Cacheable("profiles")
    public ResponseEntity<DeviceProfile> fetchProfile(@PathVariable String deviceId) {
        logger.info("######### Device profile lookup started for deviceId={}", deviceId);
        DeviceProfile profile = seedProfiles.computeIfAbsent(deviceId, this::hydrateProfile);
        logger.info("######### Device profile lookup completed signalBand={}", profile.signalBand());
        logger.info("######### Device profile sync queued region={}", profile.region());
        return ResponseEntity.ok(profile);
    }

    private DeviceProfile hydrateProfile(String deviceId) {
        return new DeviceProfile(
                deviceId,
                "v" + Instant.now().toEpochMilli(),
                deviceId.hashCode() % 2 == 0 ? "sea-west" : "sea-east",
                "band-" + Math.abs(deviceId.hashCode() % 50),
                true);
    }
}
