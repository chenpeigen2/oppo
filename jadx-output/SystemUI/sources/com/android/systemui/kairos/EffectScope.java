package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameTag;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface EffectScope extends HasNetwork {
    <R> Deferred async(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameTag nameTag, Function2 function2);

    @Override // com.android.systemui.kairos.HasNetwork
    /* synthetic */ KairosNetwork getKairosNetwork();

    default Job launch(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameTag nameTag, Function2 function2) {
        return async(coroutineContext, coroutineStart, nameTag, function2);
    }
}
