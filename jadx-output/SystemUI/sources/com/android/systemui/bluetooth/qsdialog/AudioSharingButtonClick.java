package com.android.systemui.bluetooth.qsdialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingButtonClick {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioSharingButtonClick[] $VALUES;
    public static final AudioSharingButtonClick CHECK_MARK;
    public static final AudioSharingButtonClick PLUS_BUTTON;

    static {
        AudioSharingButtonClick audioSharingButtonClick = new AudioSharingButtonClick("PLUS_BUTTON", 0);
        PLUS_BUTTON = audioSharingButtonClick;
        AudioSharingButtonClick audioSharingButtonClick2 = new AudioSharingButtonClick("CHECK_MARK", 1);
        CHECK_MARK = audioSharingButtonClick2;
        AudioSharingButtonClick[] audioSharingButtonClickArr = {audioSharingButtonClick, audioSharingButtonClick2};
        $VALUES = audioSharingButtonClickArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioSharingButtonClickArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AudioSharingButtonClick valueOf(String str) {
        return (AudioSharingButtonClick) Enum.valueOf(AudioSharingButtonClick.class, str);
    }

    public static AudioSharingButtonClick[] values() {
        return (AudioSharingButtonClick[]) $VALUES.clone();
    }
}
