package com.oplus.systemui.biometrics;

import android.content.res.Resources;
import com.android.systemui.biometrics.Utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusAuthBiometricView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusAuthBiometricView f$0;

    public /* synthetic */ OplusAuthBiometricView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                int i = OplusAuthBiometricView.$r8$clinit;
                throw null;
            case 1:
                OplusAuthBiometricView oplusAuthBiometricView = this.f$0;
                oplusAuthBiometricView.mTitleView.setText(oplusAuthBiometricView.mTitleText);
                oplusAuthBiometricView.updateState(2);
                oplusAuthBiometricView.handleResetAfterHelp();
                Utils.notifyAccessibilityContentChanged(oplusAuthBiometricView.mAccessibilityManager, oplusAuthBiometricView);
                return;
            case 2:
                int i2 = OplusAuthBiometricView.$r8$clinit;
                throw null;
            case 3:
                int i3 = OplusAuthBiometricView.$r8$clinit;
                throw null;
            default:
                OplusAuthBiometricView oplusAuthBiometricView2 = this.f$0;
                oplusAuthBiometricView2.mTitleView.setText(oplusAuthBiometricView2.mTitleText);
                oplusAuthBiometricView2.updateState(oplusAuthBiometricView2.getStateForAfterError());
                oplusAuthBiometricView2.handleResetAfterError();
                Utils.notifyAccessibilityContentChanged(oplusAuthBiometricView2.mAccessibilityManager, oplusAuthBiometricView2);
                return;
        }
    }
}
