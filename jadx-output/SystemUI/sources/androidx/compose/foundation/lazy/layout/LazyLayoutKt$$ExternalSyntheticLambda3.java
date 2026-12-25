package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.SubcomposeLayoutState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyLayoutKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ LazyLayoutPrefetchState f$0;
    public /* synthetic */ LazyLayoutItemContentFactory f$1;
    public /* synthetic */ SubcomposeLayoutState f$2;
    public /* synthetic */ PrefetchScheduler f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyLayoutPrefetchState lazyLayoutPrefetchState = this.f$0;
        lazyLayoutPrefetchState.setPrefetchHandleProvider$foundation(new PrefetchHandleProvider(this.f$1, this.f$2, this.f$3));
        LazyLayoutKt$LazyLayout$lambda$1$2$0$$inlined$onDispose$1 lazyLayoutKt$LazyLayout$lambda$1$2$0$$inlined$onDispose$1 = new LazyLayoutKt$LazyLayout$lambda$1$2$0$$inlined$onDispose$1();
        lazyLayoutKt$LazyLayout$lambda$1$2$0$$inlined$onDispose$1.$prefetchState$inlined = lazyLayoutPrefetchState;
        VarHandle.storeStoreFence();
        return lazyLayoutKt$LazyLayout$lambda$1$2$0$$inlined$onDispose$1;
    }
}
