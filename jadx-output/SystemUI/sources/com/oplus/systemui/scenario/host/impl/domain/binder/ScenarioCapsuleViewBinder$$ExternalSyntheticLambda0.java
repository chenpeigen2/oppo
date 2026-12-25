package com.oplus.systemui.scenario.host.impl.domain.binder;

import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                throw new IllegalStateException("No ViewModel provided");
            case 1:
                ScenarioCapsuleViewBinder scenarioCapsuleViewBinder = ScenarioCapsuleViewBinder.INSTANCE;
                return Boolean.TRUE;
            default:
                ScenarioCapsuleViewBinder scenarioCapsuleViewBinder2 = ScenarioCapsuleViewBinder.INSTANCE;
                return Integer.valueOf(R.drawable.qs_vpn_others_scenario);
        }
    }
}
