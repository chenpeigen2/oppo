package com.android.systemui.media.remedia.ui.compose;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaPresentationStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaPresentationStyle[] $VALUES;
    public static final MediaPresentationStyle Compact;
    public static final MediaPresentationStyle Compressed;
    public static final MediaPresentationStyle Default;
    public static final MediaPresentationStyle Thumbnail;

    static {
        MediaPresentationStyle mediaPresentationStyle = new MediaPresentationStyle("Default", 0);
        Default = mediaPresentationStyle;
        MediaPresentationStyle mediaPresentationStyle2 = new MediaPresentationStyle("Large", 1);
        MediaPresentationStyle mediaPresentationStyle3 = new MediaPresentationStyle("Compressed", 2);
        Compressed = mediaPresentationStyle3;
        MediaPresentationStyle mediaPresentationStyle4 = new MediaPresentationStyle("Compact", 3);
        Compact = mediaPresentationStyle4;
        MediaPresentationStyle mediaPresentationStyle5 = new MediaPresentationStyle("Thumbnail", 4);
        Thumbnail = mediaPresentationStyle5;
        MediaPresentationStyle[] mediaPresentationStyleArr = {mediaPresentationStyle, mediaPresentationStyle2, mediaPresentationStyle3, mediaPresentationStyle4, mediaPresentationStyle5};
        $VALUES = mediaPresentationStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaPresentationStyleArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MediaPresentationStyle valueOf(String str) {
        return (MediaPresentationStyle) Enum.valueOf(MediaPresentationStyle.class, str);
    }

    public static MediaPresentationStyle[] values() {
        return (MediaPresentationStyle[]) $VALUES.clone();
    }
}
