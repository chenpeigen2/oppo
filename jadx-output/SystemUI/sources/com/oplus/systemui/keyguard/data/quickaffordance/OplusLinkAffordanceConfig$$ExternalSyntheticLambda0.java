package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.pm.LauncherApps;
import com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig;
import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusLinkAffordanceConfig$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusLinkAffordanceConfig$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                OplusLinkAffordanceConfig.Companion companion = OplusLinkAffordanceConfig.Companion;
                return (LauncherApps) ((OplusLinkAffordanceConfig) obj).getContext().getSystemService(LauncherApps.class);
            default:
                ChildrenModeObserver.getInstance().removeListener((OplusLinkAffordanceConfig$childrenModeFlow$1$callback$1) obj);
                return Unit.INSTANCE;
        }
    }
}
