package com.oplus.systemui.subdisplay.security;

import com.oplus.systemui.subdisplay.security.SubKeyguardForbidTipController;
import java.lang.ref.WeakReference;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubKeyguardForbidTipController$notifyTipsUpdateInner$1 implements Function {
    public static final SubKeyguardForbidTipController$notifyTipsUpdateInner$1 INSTANCE = new SubKeyguardForbidTipController$notifyTipsUpdateInner$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return (SubKeyguardForbidTipController.KeyguardTipsCallback) ((WeakReference) obj).get();
    }
}
