package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch;

import android.os.RemoteException;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class QuickLaunchManager$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QuickLaunchManager$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws RemoteException {
        switch (this.$r8$classId) {
            case 0:
                return (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
            case 1:
                return (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
            default:
                InputEventHelper.INSTANCE.registerKgdInputReceiver();
                return Unit.INSTANCE;
        }
    }
}
