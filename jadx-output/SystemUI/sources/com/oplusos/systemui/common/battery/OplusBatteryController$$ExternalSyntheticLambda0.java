package com.oplusos.systemui.common.battery;

import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusBatteryController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusBatteryController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return new OplusBatteryController();
            default:
                return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusBatteryControllerLogger();
        }
    }
}
