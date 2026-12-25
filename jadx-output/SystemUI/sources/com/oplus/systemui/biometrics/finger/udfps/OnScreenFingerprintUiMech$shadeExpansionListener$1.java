package com.oplus.systemui.biometrics.finger.udfps;

import android.os.Handler;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFingerprintUiMech$shadeExpansionListener$1 implements ShadeExpansionListener {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // com.android.systemui.shade.ShadeExpansionListener
    public final void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        Handler handler = onScreenFingerprintUiMech.opticalUiUpdateHandler;
        if (handler != null) {
            OnScreenFingerprintUiMech.AnonymousClass3 anonymousClass3 = new OnScreenFingerprintUiMech.AnonymousClass3(1);
            anonymousClass3.$filter = shadeExpansionChangeEvent;
            anonymousClass3.this$0 = onScreenFingerprintUiMech;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass3);
        }
    }
}
