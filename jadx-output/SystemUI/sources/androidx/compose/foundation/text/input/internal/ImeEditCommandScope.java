package androidx.compose.foundation.text.input.internal;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ImeEditCommandScope {
    void edit(Function1 function1);

    int getTransformedLength();

    /* renamed from: mapFromTransformed-GEjPoXI */
    long mo824mapFromTransformedGEjPoXI(long j);

    /* renamed from: mapToTransformed-GEjPoXI */
    long mo825mapToTransformedGEjPoXI(long j);
}
