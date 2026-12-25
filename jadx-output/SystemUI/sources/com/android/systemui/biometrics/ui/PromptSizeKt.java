package com.android.systemui.biometrics.ui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PromptSizeKt {
    public static final boolean isLarge(PromptSize promptSize) {
        return promptSize != null && promptSize == PromptSize.LARGE;
    }

    public static final boolean isMedium(PromptSize promptSize) {
        return promptSize != null && promptSize == PromptSize.MEDIUM;
    }

    public static final boolean isNotSmall(PromptSize promptSize) {
        return (promptSize == null || promptSize == PromptSize.SMALL) ? false : true;
    }

    public static final boolean isNullOrNotSmall(PromptSize promptSize) {
        return promptSize == null || promptSize != PromptSize.SMALL;
    }

    public static final boolean isSmall(PromptSize promptSize) {
        return promptSize != null && promptSize == PromptSize.SMALL;
    }
}
