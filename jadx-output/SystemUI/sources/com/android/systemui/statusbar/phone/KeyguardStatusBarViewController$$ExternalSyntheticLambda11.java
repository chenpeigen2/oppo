package com.android.systemui.statusbar.phone;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        Float f = (Float) obj;
        switch (i) {
            case 0:
                int i2 = KeyguardStatusBarViewController.$r8$clinit;
                keyguardStatusBarViewController.mSystemEventAnimatorAlpha = f.floatValue();
                keyguardStatusBarViewController.updateViewState$1();
                break;
            default:
                int i3 = KeyguardStatusBarViewController.$r8$clinit;
                ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).setTranslationX(f.floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
