package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyLayoutKt$LazyLayout$lambda$1$2$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ LazyLayoutPrefetchState $prefetchState$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        LazyLayoutPrefetchState lazyLayoutPrefetchState = this.$prefetchState$inlined;
        PrefetchHandleProvider prefetchHandleProvider$foundation = lazyLayoutPrefetchState.getPrefetchHandleProvider$foundation();
        if (prefetchHandleProvider$foundation != null) {
            prefetchHandleProvider$foundation.isStateActive = false;
        }
        lazyLayoutPrefetchState.setPrefetchHandleProvider$foundation(null);
    }
}
