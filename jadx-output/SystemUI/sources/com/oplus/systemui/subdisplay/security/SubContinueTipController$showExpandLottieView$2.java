package com.oplus.systemui.subdisplay.security;

import com.oplus.systemui.subdisplay.security.SubContinueTipController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubContinueTipController$showExpandLottieView$2 implements Consumer {
    public static final SubContinueTipController$showExpandLottieView$2 INSTANCE = new SubContinueTipController$showExpandLottieView$2();

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        SubContinueTipController.KeyguardTipsCallback keyguardTipsCallback = (SubContinueTipController.KeyguardTipsCallback) obj;
        if (keyguardTipsCallback != null) {
            ((OplusSubDisplayKeyguardContinueViewController$keyguardTipsCallback$1) keyguardTipsCallback).updateExpandLottieViewVisible(false);
        }
    }
}
