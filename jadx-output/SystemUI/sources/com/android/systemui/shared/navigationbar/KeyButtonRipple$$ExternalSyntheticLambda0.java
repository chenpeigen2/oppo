package com.android.systemui.shared.navigationbar;

import android.view.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyButtonRipple$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyButtonRipple f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyButtonRipple keyButtonRipple = this.f$0;
        switch (i) {
            case 0:
                Interpolator interpolator = KeyButtonRipple.ALPHA_OUT_INTERPOLATOR;
                keyButtonRipple.enterHardware();
                break;
            default:
                Interpolator interpolator2 = KeyButtonRipple.ALPHA_OUT_INTERPOLATOR;
                keyButtonRipple.enterSoftware();
                break;
        }
    }
}
