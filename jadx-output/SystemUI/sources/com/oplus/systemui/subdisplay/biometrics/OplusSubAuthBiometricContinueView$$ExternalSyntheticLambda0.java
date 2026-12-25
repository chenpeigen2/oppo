package com.oplus.systemui.subdisplay.biometrics;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.systemui.subdisplay.biometrics.OplusSubAuthBiometricContinueView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusSubAuthBiometricContinueView f$0;
    public /* synthetic */ Runnable f$1;

    public /* synthetic */ OplusSubAuthBiometricContinueView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return OplusSubAuthBiometricContinueView.$r8$lambda$ZkcY5eAeokMDoBouAPKncNY4w78(this.f$0, this.f$1);
            default:
                OplusSubAuthBiometricContinueView oplusSubAuthBiometricContinueView = this.f$0;
                Runnable runnable = this.f$1;
                OplusSubAuthBiometricContinueView.Companion companion = OplusSubAuthBiometricContinueView.Companion;
                ViewParent parent = oplusSubAuthBiometricContinueView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(oplusSubAuthBiometricContinueView);
                }
                if (runnable != null) {
                    runnable.run();
                }
                return Unit.INSTANCE;
        }
    }
}
