package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameTag;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KairosNetwork {
    Object activateSpec(NameTag nameTag, Function1 function1, Continuation continuation);

    <R> Object transact(Function1 function1, Continuation continuation);
}
