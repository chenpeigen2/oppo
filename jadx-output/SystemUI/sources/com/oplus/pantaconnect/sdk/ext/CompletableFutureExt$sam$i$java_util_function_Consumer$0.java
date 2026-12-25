package com.oplus.pantaconnect.sdk.ext;

import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CompletableFutureExt$sam$i$java_util_function_Consumer$0 implements Consumer {
    private final /* synthetic */ Function1 function;

    public CompletableFutureExt$sam$i$java_util_function_Consumer$0(Function1 function1) {
        this.function = function1;
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ void accept(Object obj) {
        this.function.invoke(obj);
    }
}
