package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.TransactionalImpl;
import kotlin.LazyKt__LazyKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TransactionalKt$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new TransactionalImpl.Const(LazyKt__LazyKt.lazyOf(obj2));
    }
}
