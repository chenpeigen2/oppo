package com.oplus.systemui.qs.detail.flashlight.binder;

import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView;
import com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FlashlightDetailBinder$collectLifecycleState$2$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((FlashlightDetailViewModel) obj).onDestroy();
                break;
            default:
                ((OplusQSFlashlightDetailView) obj).setOnSecondaryStructureRebuilt(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
