package com.oplus.systemui.subdisplay.security;

import com.oplus.systemui.subdisplay.security.SubContinueTipController;
import java.lang.ref.WeakReference;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubContinueTipController$hideExpandLottieView$1 implements Function {
    public static final SubContinueTipController$hideExpandLottieView$1 INSTANCE = new SubContinueTipController$hideExpandLottieView$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return (SubContinueTipController.KeyguardTipsCallback) ((WeakReference) obj).get();
    }
}
