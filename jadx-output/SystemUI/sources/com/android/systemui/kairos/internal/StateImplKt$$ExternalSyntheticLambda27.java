package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxDeferredKt;
import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda27 implements Function3 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ StateImplKt$mapStateImpl$$inlined$mapImpl$1 f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NameData fullNameTag = this.f$0;
        StateImplKt$mapStateImpl$$inlined$mapImpl$1 stateImplKt$mapStateImpl$$inlined$mapImpl$1 = this.f$1;
        StateImpl stateImpl = (StateImpl) obj2;
        ((Integer) obj3).getClass();
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            StateImplKt$flattenStateImpl$lambda$14$$inlined$plus$1 stateImplKt$flattenStateImpl$lambda$14$$inlined$plus$1 = new StateImplKt$flattenStateImpl$lambda$14$$inlined$plus$1();
            stateImplKt$flattenStateImpl$lambda$14$$inlined$plus$1.$this_mapName = fullNameTag;
            stateImplKt$flattenStateImpl$lambda$14$$inlined$plus$1.$newInner$inlined = stateImpl;
            VarHandle.storeStoreFence();
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) stateImplKt$flattenStateImpl$lambda$14$$inlined$plus$1), ((FullNameTag) fullNameTag).getOperatorName());
        }
        StateImplKt$flattenStateImpl$lambda$14$$inlined$mergeNodes$1 stateImplKt$flattenStateImpl$lambda$14$$inlined$mergeNodes$1 = new StateImplKt$flattenStateImpl$lambda$14$$inlined$mergeNodes$1();
        stateImplKt$flattenStateImpl$lambda$14$$inlined$mergeNodes$1.$switchEvents$inlined = stateImplKt$mapStateImpl$$inlined$mapImpl$1;
        stateImplKt$flattenStateImpl$lambda$14$$inlined$mergeNodes$1.$newInner$inlined = stateImpl;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag, stateImplKt$flattenStateImpl$lambda$14$$inlined$mergeNodes$1, MuxDeferredKt.AnonymousClass2.INSTANCE, ArrayMapK.Factory.INSTANCE, new StateImplKt$flattenStateImpl$lambda$14$$inlined$mergeNodes$2());
        String[] strArr = {"cached"};
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr, "-")), ((FullNameTag) fullNameTag).getOperatorName());
        }
        return PullNodesKt.cached(eventsImplSwitchDeferredImpl, fullNameTag);
    }
}
