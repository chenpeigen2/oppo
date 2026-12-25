package com.android.systemui.bluetooth.qsdialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingRequest {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioSharingRequest[] $VALUES;
    public static final AudioSharingRequest ADD_SOURCE;
    public static final AudioSharingRequest START_BROADCAST;
    public static final AudioSharingRequest STOP_BROADCAST;

    static {
        AudioSharingRequest audioSharingRequest = new AudioSharingRequest("START_BROADCAST", 0);
        START_BROADCAST = audioSharingRequest;
        AudioSharingRequest audioSharingRequest2 = new AudioSharingRequest("STOP_BROADCAST", 1);
        STOP_BROADCAST = audioSharingRequest2;
        AudioSharingRequest audioSharingRequest3 = new AudioSharingRequest("ADD_SOURCE", 2);
        ADD_SOURCE = audioSharingRequest3;
        AudioSharingRequest[] audioSharingRequestArr = {audioSharingRequest, audioSharingRequest2, audioSharingRequest3};
        $VALUES = audioSharingRequestArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioSharingRequestArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AudioSharingRequest valueOf(String str) {
        return (AudioSharingRequest) Enum.valueOf(AudioSharingRequest.class, str);
    }

    public static AudioSharingRequest[] values() {
        return (AudioSharingRequest[]) $VALUES.clone();
    }
}
