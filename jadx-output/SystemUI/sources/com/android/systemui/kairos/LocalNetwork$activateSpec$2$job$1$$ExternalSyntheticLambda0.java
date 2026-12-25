package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LocalNetwork$activateSpec$2$job$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LocalNetwork f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ CoalescingMutableEvents f$2;
    public /* synthetic */ NameData f$3;
    public /* synthetic */ Function1 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LocalNetwork localNetwork = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        CoalescingMutableEvents coalescingMutableEvents = this.f$2;
        NameData fullNameTag = this.f$3;
        Function1 function1 = this.f$4;
        BuildScopeImpl buildScopeImplChildBuildScope = LocalNetwork.access$enterBuildScope(localNetwork, (EvalScope) obj, coroutineScope).childBuildScope(coalescingMutableEvents, fullNameTag);
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 = new LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1(1);
            localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1.$this_mapName = fullNameTag;
            VarHandle.storeStoreFence();
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1), ((FullNameTag) fullNameTag).getOperatorName());
        }
        LocalNetwork$$ExternalSyntheticLambda1 localNetwork$$ExternalSyntheticLambda1 = new LocalNetwork$$ExternalSyntheticLambda1(1);
        localNetwork$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        return BuildScopeKt.launchScope(buildScopeImplChildBuildScope, fullNameTag, EmptyCoroutineContext.INSTANCE, localNetwork$$ExternalSyntheticLambda1);
    }
}
