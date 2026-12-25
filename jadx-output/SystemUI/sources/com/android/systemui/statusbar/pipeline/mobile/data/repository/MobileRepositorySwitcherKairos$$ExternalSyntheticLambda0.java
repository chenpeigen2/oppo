package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                DemoModeController demoModeController = (DemoModeController) obj2;
                return ((BuildScope) obj).toState(FlowConflatedKt.conflatedCallbackFlow(new MobileRepositorySwitcherKairos$isDemoMode$1$1(demoModeController, null)), Boolean.valueOf(demoModeController.isInDemoMode), TaggingKt.nameTag("MobileRepositorySwitcherKairos.isDemoMode"));
            default:
                return MobileRepositorySwitcherKairos.m6795$r8$lambda$JMWSVAr_xBS5qLiBPY7mAmDSBs((MobileRepositorySwitcherKairos) obj2, (BuildScope) obj);
        }
    }
}
