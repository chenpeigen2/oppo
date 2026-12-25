package com.android.settingslib.bluetooth;

import android.media.AudioDeviceAttributes;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class HearingAidAudioRoutingConstants {
    public static final int[] CALL_ROUTING_ATTRIBUTES = {2};
    public static final int[] MEDIA_ROUTING_ATTRIBUTES = {1, 11, 3};
    public static final int[] RINGTONE_ROUTING_ATTRIBUTES = {6};
    public static final int[] NOTIFICATION_ROUTING_ATTRIBUTES = {5};
    public static final AudioDeviceAttributes BUILTIN_SPEAKER = new AudioDeviceAttributes(2, 2, "");
    public static final AudioDeviceAttributes BUILTIN_MIC = new AudioDeviceAttributes(1, 15, "");
}
