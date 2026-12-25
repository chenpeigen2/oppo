package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AnimationSpecs {
    public static final AnimationSpecs INSTANCE = new AnimationSpecs();
    private static final TweenSpec IconAppearSpec = AnimationSpecKt.tween$default(100, 33, null, 4);
    private static final TweenSpec IconDisappearSpec = AnimationSpecKt.tween$default(50, 0, null, 6);

    public final TweenSpec getIconAppearSpec() {
        return IconAppearSpec;
    }

    public final TweenSpec getIconDisappearSpec() {
        return IconDisappearSpec;
    }
}
