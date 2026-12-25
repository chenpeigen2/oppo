package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes6.dex */
public final class ImageState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ImageState[] $VALUES;
    public static final ImageState SUCCESS = new ImageState("SUCCESS", 0);
    public static final ImageState INVALID_URI = new ImageState("INVALID_URI", 1);
    public static final ImageState FETCH_FAILED = new ImageState("FETCH_FAILED", 2);
    public static final ImageState DECODE_FAILED = new ImageState("DECODE_FAILED", 3);
    public static final ImageState NONE = new ImageState("NONE", 4);

    private static final /* synthetic */ ImageState[] $values() {
        return new ImageState[]{SUCCESS, INVALID_URI, FETCH_FAILED, DECODE_FAILED, NONE};
    }

    static {
        ImageState[] imageStateArr$values = $values();
        $VALUES = imageStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(imageStateArr$values);
    }

    private ImageState(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ImageState valueOf(String str) {
        return (ImageState) Enum.valueOf(ImageState.class, str);
    }

    public static ImageState[] values() {
        return (ImageState[]) $VALUES.clone();
    }
}
