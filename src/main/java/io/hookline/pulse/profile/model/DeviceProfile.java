package io.hookline.pulse.profile.model;

public record DeviceProfile(
        String deviceId,
        String firmwareVersion,
        String region,
        String signalBand,
        boolean informEnabled) {
}
