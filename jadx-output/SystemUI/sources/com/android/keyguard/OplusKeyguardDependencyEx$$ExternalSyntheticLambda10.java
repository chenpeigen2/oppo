package com.android.keyguard;

import android.content.Context;
import com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusKeyguardDependencyEx$$ExternalSyntheticLambda10 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    public /* synthetic */ OplusKeyguardDependencyEx$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                return new ConfigurationControllerImpl(context);
            case 1:
                return new OplusKeyguardDependencyEx$notificationPanelViewControllerEx$2$1(context);
            default:
                return new OplusBiometricViewCreateFactoryEx(context);
        }
    }
}
