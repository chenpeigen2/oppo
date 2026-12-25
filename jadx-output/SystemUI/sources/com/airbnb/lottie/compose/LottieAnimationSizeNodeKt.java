package com.airbnb.lottie.compose;

import androidx.compose.ui.Modifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LottieAnimationSizeNodeKt {
    public static final Modifier lottieSize(Modifier modifier, int i, int i2) {
        return modifier.then(new LottieAnimationSizeElement(i, i2));
    }
}
