package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ BuildScopeImpl f$1;
    public /* synthetic */ Function3 f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData nameData = this.f$0;
        BuildScopeImpl buildScopeImpl = this.f$1;
        Function3 function3 = this.f$2;
        Function1 function1 = this.f$3;
        BuildScopeImpl$$ExternalSyntheticLambda2 buildScopeImpl$$ExternalSyntheticLambda2 = new BuildScopeImpl$$ExternalSyntheticLambda2(1);
        buildScopeImpl$$ExternalSyntheticLambda2.f$0 = function3;
        VarHandle.storeStoreFence();
        Network network = buildScopeImpl.getNetwork();
        BuildScopeImpl$$ExternalSyntheticLambda1 buildScopeImpl$$ExternalSyntheticLambda1 = new BuildScopeImpl$$ExternalSyntheticLambda1(2);
        buildScopeImpl$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        CoalescingMutableEvents coalescingMutableEvents = new CoalescingMutableEvents(nameData, buildScopeImpl$$ExternalSyntheticLambda2, network, buildScopeImpl$$ExternalSyntheticLambda1, (InputNode) obj);
        BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$1 = new BuildScopeImpl$coalescingEvents$1$1();
        buildScopeImpl$coalescingEvents$1$1.$events = coalescingMutableEvents;
        VarHandle.storeStoreFence();
        return TuplesKt.to(coalescingMutableEvents, buildScopeImpl$coalescingEvents$1$1);
    }
}
