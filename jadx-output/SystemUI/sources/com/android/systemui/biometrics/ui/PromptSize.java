package com.android.systemui.biometrics.ui;

import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptSize {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromptSize[] $VALUES;
    public static final PromptSize LARGE;
    public static final PromptSize MEDIUM;
    public static final PromptSize SMALL;

    static {
        PromptSize promptSize = new PromptSize(FlashlightLiveAlertCard.SIZE_SMALL, 0);
        SMALL = promptSize;
        PromptSize promptSize2 = new PromptSize("MEDIUM", 1);
        MEDIUM = promptSize2;
        PromptSize promptSize3 = new PromptSize("LARGE", 2);
        LARGE = promptSize3;
        PromptSize[] promptSizeArr = {promptSize, promptSize2, promptSize3};
        $VALUES = promptSizeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promptSizeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PromptSize valueOf(String str) {
        return (PromptSize) Enum.valueOf(PromptSize.class, str);
    }

    public static PromptSize[] values() {
        return (PromptSize[]) $VALUES.clone();
    }
}
