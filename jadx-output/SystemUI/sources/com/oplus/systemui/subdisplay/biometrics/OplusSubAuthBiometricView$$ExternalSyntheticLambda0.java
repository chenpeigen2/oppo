package com.oplus.systemui.subdisplay.biometrics;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.systemui.subdisplay.biometrics.OplusSubAuthBiometricView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSubAuthBiometricView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusSubAuthBiometricView f$0;
    public /* synthetic */ Runnable f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusSubAuthBiometricView oplusSubAuthBiometricView = this.f$0;
        Runnable runnable = this.f$1;
        OplusSubAuthBiometricView.Companion companion = OplusSubAuthBiometricView.Companion;
        ViewParent parent = oplusSubAuthBiometricView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(oplusSubAuthBiometricView);
        }
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }
}
