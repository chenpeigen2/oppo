package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.LocalNetwork;
import com.android.systemui.kairos.internal.util.CoroutinesKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BuildScopeImpl$effectScope$1$async$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NameData $asyncNameData;
    final /* synthetic */ Function2 $block;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ BuildScopeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildScopeImpl$effectScope$1$async$1(BuildScopeImpl buildScopeImpl, NameData nameData, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = buildScopeImpl;
        this.$asyncNameData = nameData;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BuildScopeImpl$effectScope$1$async$1 buildScopeImpl$effectScope$1$async$1 = new BuildScopeImpl$effectScope$1$async$1(this.this$0, this.$asyncNameData, this.$block, continuation);
        buildScopeImpl$effectScope$1$async$1.L$0 = obj;
        return buildScopeImpl$effectScope$1$async$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildScopeImpl$effectScope$1$async$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        BuildScopeImpl buildScopeImpl = this.this$0;
        NameData fullNameTag = this.$asyncNameData;
        String[] strArr = {"childEndSignal"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr, "-")), ((FullNameTag) fullNameTag).getOperatorName());
        }
        CoalescingMutableEvents coalescingMutableEventsNewStopEmitter = buildScopeImpl.newStopEmitter(fullNameTag);
        BuildScopeImpl$$ExternalSyntheticLambda1 buildScopeImpl$$ExternalSyntheticLambda1 = new BuildScopeImpl$$ExternalSyntheticLambda1(3);
        buildScopeImpl$$ExternalSyntheticLambda1.f$0 = coalescingMutableEventsNewStopEmitter;
        VarHandle.storeStoreFence();
        CoroutinesKt.invokeOnCancel(coroutineScope, EmptyCoroutineContext.INSTANCE, buildScopeImpl$$ExternalSyntheticLambda1);
        StateScopeImpl stateScopeImplChildStateScope = this.this$0.getStateScope().childStateScope(coalescingMutableEventsNewStopEmitter, this.$asyncNameData);
        LocalNetwork localNetwork = new LocalNetwork(this.$asyncNameData, this.this$0.getNetwork(), coroutineScope, stateScopeImplChildStateScope.getDeathSignalLazy());
        BuildScopeImpl$effectScope$1$async$1$scope$1 buildScopeImpl$effectScope$1$async$1$scope$1 = new BuildScopeImpl$effectScope$1$async$1$scope$1();
        buildScopeImpl$effectScope$1$async$1$scope$1.$$delegate_0 = coroutineScope;
        buildScopeImpl$effectScope$1$async$1$scope$1.kairosNetwork = localNetwork;
        VarHandle.storeStoreFence();
        Function2 function2 = this.$block;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(coalescingMutableEventsNewStopEmitter);
        this.L$2 = SpillingKt.nullOutSpilledVariable(stateScopeImplChildStateScope);
        this.L$3 = SpillingKt.nullOutSpilledVariable(localNetwork);
        this.L$4 = SpillingKt.nullOutSpilledVariable(buildScopeImpl$effectScope$1$async$1$scope$1);
        this.label = 1;
        Object objInvoke = function2.invoke(buildScopeImpl$effectScope$1$async$1$scope$1, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }
}
