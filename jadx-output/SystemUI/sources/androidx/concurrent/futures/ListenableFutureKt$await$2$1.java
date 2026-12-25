package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListenableFutureKt$await$2$1 implements Function1 {
    public /* synthetic */ ListenableFuture $this_await;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$this_await.cancel(false);
        return Unit.INSTANCE;
    }
}
