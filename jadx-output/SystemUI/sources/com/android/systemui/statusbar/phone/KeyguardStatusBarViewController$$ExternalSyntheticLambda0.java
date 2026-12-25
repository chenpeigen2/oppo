package com.android.systemui.statusbar.phone;

import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        int i = KeyguardStatusBarViewController.$r8$clinit;
        keyguardStatusBarViewController.mKeyguardHeadsUpShowingAmount = ((Float) obj2).floatValue();
        keyguardStatusBarViewController.updateViewState$1();
    }
}
