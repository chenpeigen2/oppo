package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.EffectScope;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.LocalNetwork;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BuildScopeImpl$effectScope$1 implements EffectScope {
    public /* synthetic */ CoroutineScope $childScope;
    public LocalNetwork kairosNetwork;
    public /* synthetic */ BuildScopeImpl this$0;

    @Override // com.android.systemui.kairos.EffectScope
    public final Deferred async(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameTag nameTag, Function2 function2) {
        return BuildersKt.async(this.$childScope, coroutineContext, coroutineStart, new BuildScopeImpl$effectScope$1$async$1(this.this$0, TaggingKt.toNameData(nameTag, "EffectScope.async"), function2, null));
    }

    @Override // com.android.systemui.kairos.EffectScope, com.android.systemui.kairos.HasNetwork
    public KairosNetwork getKairosNetwork() {
        return this.kairosNetwork;
    }
}
