package com.android.systemui.screencapture.ui;

import androidx.compose.animation.core.Transition;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ScreenCaptureUiDialogFactoryKt {
    public static final boolean access$isIdle(Transition transition) {
        return Intrinsics.areEqual(transition.getCurrentState(), transition.getTargetState()) && !transition.isRunning();
    }
}
