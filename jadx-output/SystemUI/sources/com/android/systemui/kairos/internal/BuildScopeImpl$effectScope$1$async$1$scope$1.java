package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.KairosCoroutineScope;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.LocalNetwork;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BuildScopeImpl$effectScope$1$async$1$scope$1 implements KairosCoroutineScope, CoroutineScope {
    public /* synthetic */ CoroutineScope $$delegate_0;
    public LocalNetwork kairosNetwork;

    @Override // com.android.systemui.kairos.KairosCoroutineScope, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // com.android.systemui.kairos.KairosCoroutineScope, com.android.systemui.kairos.HasNetwork
    public KairosNetwork getKairosNetwork() {
        return this.kairosNetwork;
    }
}
