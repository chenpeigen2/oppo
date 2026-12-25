package com.android.systemui.kairos;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface KairosCoroutineScope extends HasNetwork, CoroutineScope {
    @Override // kotlinx.coroutines.CoroutineScope
    /* synthetic */ CoroutineContext getCoroutineContext();

    @Override // com.android.systemui.kairos.HasNetwork
    /* synthetic */ KairosNetwork getKairosNetwork();
}
