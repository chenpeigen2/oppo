package com.android.settingslib.media.data.repository;

import android.media.AudioDeviceAttributes;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SpatializerRepository {
    Object addSpatialAudioCompatibleDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation);

    Object getSpatialAudioCompatibleDevices(Continuation continuation);

    Object isHeadTrackingAvailableForDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation);

    Object isHeadTrackingEnabled(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation);

    Object isSpatialAudioAvailableForDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation);

    Object removeSpatialAudioCompatibleDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation);

    Object setHeadTrackingEnabled(AudioDeviceAttributes audioDeviceAttributes, boolean z, Continuation continuation);
}
