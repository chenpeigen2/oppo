package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class QuickLaunchManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QuickLaunchManager f$0;

    public /* synthetic */ QuickLaunchManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        QuickLaunchManager quickLaunchManager = this.f$0;
        switch (i) {
            case 0:
                quickLaunchManager.notifyReinitialize();
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                quickLaunchManager.notifyReinitialize();
                break;
            case 7:
                quickLaunchManager.updateWindowVisibility(false);
                break;
            case 8:
                quickLaunchManager.notifyReinitialize();
                break;
            default:
                quickLaunchManager.updateWindowVisibility(false);
                break;
        }
        return Unit.INSTANCE;
    }
}
