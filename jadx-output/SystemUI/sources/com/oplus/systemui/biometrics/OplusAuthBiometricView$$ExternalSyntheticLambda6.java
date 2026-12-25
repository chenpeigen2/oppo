package com.oplus.systemui.biometrics;

import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import com.android.systemui.biometrics.Utils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusAuthBiometricView$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusAuthBiometricView f$0;

    public /* synthetic */ OplusAuthBiometricView$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                OplusAuthBiometricView oplusAuthBiometricView = this.f$0;
                oplusAuthBiometricView.mIconView.performClick();
                oplusAuthBiometricView.mTryAgainButton.setVisibility(8);
                Utils.notifyAccessibilityContentChanged(oplusAuthBiometricView.mAccessibilityManager, oplusAuthBiometricView);
                return;
            case 1:
                int i = OplusAuthBiometricView.$r8$clinit;
                throw null;
            case 2:
                int i2 = OplusAuthBiometricView.$r8$clinit;
                throw null;
            case 3:
                OplusAuthBiometricView oplusAuthBiometricView2 = this.f$0;
                int i3 = OplusAuthBiometricView.$r8$clinit;
                oplusAuthBiometricView2.updateSize(3);
                throw null;
            case 4:
                OplusAuthBiometricView oplusAuthBiometricView3 = this.f$0;
                int i4 = OplusAuthBiometricView.$r8$clinit;
                oplusAuthBiometricView3.updateState(6);
                return;
            default:
                OplusAuthBiometricView oplusAuthBiometricView4 = this.f$0;
                if (oplusAuthBiometricView4.mState == 6) {
                    Log.w("OplusAuthBiometricView", "Ignoring background click after authenticated");
                    return;
                }
                int i5 = oplusAuthBiometricView4.mSize;
                if (i5 == 1) {
                    Log.w("OplusAuthBiometricView", "Ignoring background click during small dialog");
                    return;
                } else if (i5 == 3) {
                    Log.w("OplusAuthBiometricView", "Ignoring background click during large dialog");
                    return;
                } else {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("OplusAuthBiometricView", "do nothing");
                        return;
                    }
                    return;
                }
        }
    }
}
