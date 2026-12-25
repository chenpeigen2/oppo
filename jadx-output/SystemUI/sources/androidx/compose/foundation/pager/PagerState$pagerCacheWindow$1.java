package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.ui.unit.Density;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PagerState$pagerCacheWindow$1 implements LazyLayoutCacheWindow {
    public /* synthetic */ PagerState this$0;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow
    public final int calculateAheadWindow(Density density, int i) {
        return this.this$0.getLatestPageSizeWithSpacing$foundation();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow
    public final int calculateBehindWindow(Density density, int i) {
        return 0;
    }
}
