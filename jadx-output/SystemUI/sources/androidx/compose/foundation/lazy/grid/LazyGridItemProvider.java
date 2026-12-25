package androidx.compose.foundation.lazy.grid;

import androidx.collection.IntList;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.runtime.Composer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LazyGridItemProvider extends LazyLayoutItemProvider {
    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    /* synthetic */ void Item(int i, Object obj, Composer composer, int i2);

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    /* bridge */ /* synthetic */ default Object getContentType(int i) {
        return super.getContentType(i);
    }

    IntList getHeaderIndexes();

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    /* bridge */ /* synthetic */ default int getIndex(Object obj) {
        return super.getIndex(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    /* synthetic */ int getItemCount();

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    /* bridge */ /* synthetic */ default Object getKey(int i) {
        return super.getKey(i);
    }

    LazyLayoutKeyIndexMap getKeyIndexMap();

    LazyGridSpanLayoutProvider getSpanLayoutProvider();
}
