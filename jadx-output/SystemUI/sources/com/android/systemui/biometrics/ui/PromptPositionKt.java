package com.android.systemui.biometrics.ui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PromptPositionKt {
    public static final boolean isBottom(PromptPosition promptPosition) {
        return promptPosition != null && promptPosition == PromptPosition.Bottom;
    }

    public static final boolean isCenter(PromptPosition promptPosition) {
        return promptPosition != null && promptPosition == PromptPosition.Center;
    }

    public static final boolean isLeft(PromptPosition promptPosition) {
        return promptPosition != null && promptPosition == PromptPosition.Left;
    }

    public static final boolean isRight(PromptPosition promptPosition) {
        return promptPosition != null && promptPosition == PromptPosition.Right;
    }

    public static final boolean isTop(PromptPosition promptPosition) {
        return promptPosition != null && promptPosition == PromptPosition.Top;
    }
}
