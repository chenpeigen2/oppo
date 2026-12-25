package com.oplus.systemui.biometrics.face.filllight;

import android.util.Log;
import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardFaceUnlockFillLightCtrl$initView$2 implements View.OnClickListener {
    public /* synthetic */ KeyguardFaceUnlockFillLightCtrl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->stop fill-light control by user click");
        }
        this.this$0.stopFillLightControl();
    }
}
