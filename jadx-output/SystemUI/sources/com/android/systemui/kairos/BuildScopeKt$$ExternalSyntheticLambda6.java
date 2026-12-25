package com.android.systemui.kairos;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Function2 function2 = this.f$0;
        switch (i) {
            case 0:
                BuildScopeKt$$ExternalSyntheticLambda34 buildScopeKt$$ExternalSyntheticLambda34 = new BuildScopeKt$$ExternalSyntheticLambda34(0);
                buildScopeKt$$ExternalSyntheticLambda34.f$0 = function2;
                buildScopeKt$$ExternalSyntheticLambda34.f$1 = obj2;
                VarHandle.storeStoreFence();
                return buildScopeKt$$ExternalSyntheticLambda34;
            case 1:
                BuildScopeKt$$ExternalSyntheticLambda34 buildScopeKt$$ExternalSyntheticLambda342 = new BuildScopeKt$$ExternalSyntheticLambda34(2);
                buildScopeKt$$ExternalSyntheticLambda342.f$0 = function2;
                buildScopeKt$$ExternalSyntheticLambda342.f$1 = obj2;
                VarHandle.storeStoreFence();
                return buildScopeKt$$ExternalSyntheticLambda342;
            case 2:
                function2.invoke((BuildScope) obj, obj2);
                return Unit.INSTANCE;
            case 3:
                return (State) function2.invoke((BuildScope) obj, obj2);
            case 4:
                BuildScopeKt$$ExternalSyntheticLambda34 buildScopeKt$$ExternalSyntheticLambda343 = new BuildScopeKt$$ExternalSyntheticLambda34(1);
                buildScopeKt$$ExternalSyntheticLambda343.f$0 = function2;
                buildScopeKt$$ExternalSyntheticLambda343.f$1 = obj2;
                VarHandle.storeStoreFence();
                return buildScopeKt$$ExternalSyntheticLambda343;
            default:
                BuildScopeKt$$ExternalSyntheticLambda34 buildScopeKt$$ExternalSyntheticLambda344 = new BuildScopeKt$$ExternalSyntheticLambda34(3);
                buildScopeKt$$ExternalSyntheticLambda344.f$0 = function2;
                buildScopeKt$$ExternalSyntheticLambda344.f$1 = obj2;
                VarHandle.storeStoreFence();
                return buildScopeKt$$ExternalSyntheticLambda344;
        }
    }
}
