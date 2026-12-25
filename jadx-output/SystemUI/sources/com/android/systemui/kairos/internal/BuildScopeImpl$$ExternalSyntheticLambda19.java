package com.android.systemui.kairos.internal;

import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.internal.util.CoroutinesKt;
import com.android.systemui.kairos.util.NameData;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda19 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ NameData f$2;
    public /* synthetic */ BuildScopeImpl f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Ref$ObjectRef f$5;
    public /* synthetic */ CoalescingMutableEvents f$6;

    /* JADX WARN: Type inference failed for: r10v5, types: [T, kotlinx.coroutines.Job] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        NameData nameData = this.f$2;
        BuildScopeImpl buildScopeImpl = this.f$3;
        Function2 function2 = this.f$4;
        Ref$ObjectRef ref$ObjectRef2 = this.f$5;
        CoalescingMutableEvents coalescingMutableEvents = this.f$6;
        EvalScope evalScope = (EvalScope) obj;
        if (ref$ObjectRef.element != 0) {
            Fragment$$ExternalSyntheticBUOutline0.m$1("[", nameData, "] already activated");
            return null;
        }
        ref$ObjectRef.element = CoroutinesKt.launchImmediate(coroutineScope, CoroutineStart.UNDISPATCHED, EmptyCoroutineContext.INSTANCE, new BuildScopeImpl$buildEvents$inputNode$1$2(evalScope, buildScopeImpl, coroutineScope, nameData, function2, ref$ObjectRef2, coalescingMutableEvents, null));
        return Unit.INSTANCE;
    }
}
