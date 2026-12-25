package com.android.systemui.kairos;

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
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KairosNetworkKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ NameData f$1;
    public /* synthetic */ Function3 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        NameData fullNameTag = this.f$1;
        Function3 function3 = this.f$2;
        BuildScope buildScope = (BuildScope) obj;
        Object objApplySpec = buildScope.applySpec(function1);
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            KairosNetworkKt$activateSpec$lambda$1$$inlined$mapName$1 kairosNetworkKt$activateSpec$lambda$1$$inlined$mapName$1 = new KairosNetworkKt$activateSpec$lambda$1$$inlined$mapName$1();
            kairosNetworkKt$activateSpec$lambda$1$$inlined$mapName$1.$this_mapName = fullNameTag;
            VarHandle.storeStoreFence();
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) kairosNetworkKt$activateSpec$lambda$1$$inlined$mapName$1), ((FullNameTag) fullNameTag).getOperatorName());
        }
        return BuildScopeKt.launchEffect(buildScope, fullNameTag, EmptyCoroutineContext.INSTANCE, new KairosNetworkKt$activateSpec$2$2(function3, objApplySpec, null));
    }
}
