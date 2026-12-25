package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeImpl$buildEvents$inputNode$1$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BuildScopeImpl f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ NameData f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Ref$ObjectRef f$4;
    public /* synthetic */ CoalescingMutableEvents f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BuildScopeImpl buildScopeImpl = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        NameData fullNameTag = this.f$2;
        Function2 function2 = this.f$3;
        Ref$ObjectRef ref$ObjectRef = this.f$4;
        CoalescingMutableEvents coalescingMutableEvents = this.f$5;
        BuildScopeImpl buildScopeImplAccess$reenterBuildScope = BuildScopeImplKt.access$reenterBuildScope((EvalScope) obj, buildScopeImpl, coroutineScope);
        String[] strArr = {"activatedBuilderEffect"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr, "-")), ((FullNameTag) fullNameTag).getOperatorName());
        }
        return BuildScopeKt.launchEffect(buildScopeImplAccess$reenterBuildScope, fullNameTag, EmptyCoroutineContext.INSTANCE, new BuildScopeImpl$buildEvents$inputNode$1$2$1$1(function2, ref$ObjectRef, coalescingMutableEvents, null));
    }
}
