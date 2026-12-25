package com.oplus.systemui.biometrics.finger.udfps;

import android.os.Handler;
import android.view.View;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerprintUiMech$initFpIconWin$5 implements View.OnLayoutChangeListener {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Handler handler;
        if (!this.this$0.keyguardUpdateMonitor.mKeyguardShowing || (handler = this.this$0.opticalUiUpdateHandler) == null) {
            return;
        }
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(14);
        anonymousClass1.this$0 = onScreenFingerprintUiMech;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}
