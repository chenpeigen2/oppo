package androidx.compose.foundation.lazy.layout;

import androidx.collection.IntIntMapKt;
import androidx.collection.IntObjectMapKt;
import androidx.collection.IntSetKt;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.pager.PagerState$pagerCacheWindow$1;
import androidx.compose.ui.util.AndroidTrace_androidKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CacheWindowLogic {
    private final LazyLayoutCacheWindow cacheWindow;
    public final boolean enableInitialPrefetch;
    public boolean hasUpdatedVisibleItemsOnce;
    public int itemsCount;
    public int prefetchWindowEndExtraSpace;
    public int prefetchWindowStartExtraSpace;
    public float previousPassDelta;
    public boolean shouldRefillWindow;
    private final MutableIntObjectMap prefetchWindowHandles = IntObjectMapKt.mutableIntObjectMapOf();
    private final MutableIntSet indicesToRemove = IntSetKt.mutableIntSetOf();
    private final MutableIntIntMap windowCache = IntIntMapKt.mutableIntIntMapOf();
    private final MutableIntObjectMap windowCacheWithItems = IntObjectMapKt.mutableIntObjectMapOf();
    public int previousPassItemCount = -1;
    public int prefetchWindowStartLine = Integer.MAX_VALUE;
    public int prefetchWindowEndLine = Integer.MIN_VALUE;

    public CacheWindowLogic(LazyLayoutCacheWindow lazyLayoutCacheWindow, boolean z) {
        this.cacheWindow = lazyLayoutCacheWindow;
        this.enableInitialPrefetch = z;
    }

    public final int getItemSizeOrPrefetch(CacheWindowScope cacheWindowScope, int i, boolean z) {
        List list;
        List list2;
        if (this.windowCacheWithItems.containsKey(i)) {
            Object obj = this.windowCacheWithItems.get(i);
            obj.getClass();
            return ((CachedItem) obj).getMainAxisSize();
        }
        int i2 = 0;
        if (this.prefetchWindowHandles.containsKey(i)) {
            if (!z || (list2 = (List) this.prefetchWindowHandles.get(i)) == null) {
                return -1;
            }
            int size = list2.size();
            while (i2 < size) {
                ((LazyLayoutPrefetchState.PrefetchHandle) list2.get(i2)).markAsUrgent();
                i2++;
            }
            return -1;
        }
        MutableIntObjectMap mutableIntObjectMap = this.prefetchWindowHandles;
        CacheWindowLogic$$ExternalSyntheticLambda0 cacheWindowLogic$$ExternalSyntheticLambda0 = new CacheWindowLogic$$ExternalSyntheticLambda0(0);
        cacheWindowLogic$$ExternalSyntheticLambda0.f$0 = this;
        cacheWindowLogic$$ExternalSyntheticLambda0.f$1 = cacheWindowScope;
        VarHandle.storeStoreFence();
        mutableIntObjectMap.set(i, cacheWindowScope.schedulePrefetch(i, cacheWindowLogic$$ExternalSyntheticLambda0));
        if (!z || (list = (List) this.prefetchWindowHandles.get(i)) == null) {
            return -1;
        }
        int size2 = list.size();
        while (i2 < size2) {
            ((LazyLayoutPrefetchState.PrefetchHandle) list.get(i2)).markAsUrgent();
            i2++;
        }
        return -1;
    }

    public final int getPrefetchWindowEndLine$foundation() {
        return this.prefetchWindowEndLine;
    }

    public final int getPrefetchWindowStartLine$foundation() {
        return this.prefetchWindowStartLine;
    }

    public final boolean hasValidBounds() {
        return (this.prefetchWindowStartLine == Integer.MAX_VALUE || this.prefetchWindowEndLine == Integer.MIN_VALUE) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onItemPrefetched(androidx.compose.foundation.lazy.layout.CacheWindowScope r4, int r5, int r6) {
        /*
            r3 = this;
            androidx.collection.MutableIntObjectMap r0 = r3.windowCacheWithItems
            androidx.compose.foundation.lazy.layout.CachedItem$NoKey r1 = androidx.compose.foundation.lazy.layout.CachedItem.NoKey
            java.lang.Object r2 = r0.get(r5)
            androidx.compose.foundation.lazy.layout.CachedItem r2 = (androidx.compose.foundation.lazy.layout.CachedItem) r2
            if (r2 == 0) goto L13
            r2.setMainAxisSize(r6)
            r2.setKey(r1)
            goto L18
        L13:
            androidx.compose.foundation.lazy.layout.CachedItem r2 = new androidx.compose.foundation.lazy.layout.CachedItem
            r2.<init>(r1, r6)
        L18:
            r0.set(r5, r2)
            int r0 = r3.prefetchWindowEndLine
            if (r5 <= r0) goto L27
            r3.prefetchWindowEndLine = r5
            int r5 = r3.prefetchWindowEndExtraSpace
            int r5 = r5 - r6
            r3.prefetchWindowEndExtraSpace = r5
            goto L32
        L27:
            int r0 = r3.prefetchWindowStartLine
            if (r5 >= r0) goto L32
            r3.prefetchWindowStartLine = r5
            int r5 = r3.prefetchWindowStartExtraSpace
            int r5 = r5 - r6
            r3.prefetchWindowStartExtraSpace = r5
        L32:
            float r5 = r3.previousPassDelta
            float r5 = java.lang.Math.signum(r5)
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            r0 = 1
            r1 = -1
            if (r5 > 0) goto L47
            int r5 = r3.prefetchWindowEndExtraSpace
            if (r5 <= 0) goto L59
            int r5 = r3.prefetchWindowEndLine
            int r5 = r5 + r0
            goto L5a
        L47:
            float r5 = r3.previousPassDelta
            float r5 = java.lang.Math.signum(r5)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L59
            int r5 = r3.prefetchWindowStartExtraSpace
            if (r5 <= 0) goto L59
            int r5 = r3.prefetchWindowStartLine
            int r5 = r5 - r0
            goto L5a
        L59:
            r5 = r1
        L5a:
            if (r5 <= 0) goto L7f
            int r6 = r4.getLastIndexInLine(r5)
            if (r6 == r1) goto L7f
            int r6 = r4.getLastIndexInLine(r5)
            int r1 = r3.itemsCount
            if (r6 >= r1) goto L7f
            androidx.collection.MutableIntObjectMap r6 = r3.prefetchWindowHandles
            androidx.compose.foundation.lazy.layout.CacheWindowLogic$$ExternalSyntheticLambda0 r1 = new androidx.compose.foundation.lazy.layout.CacheWindowLogic$$ExternalSyntheticLambda0
            r1.<init>(r0)
            r1.f$0 = r3
            r1.f$1 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.List r4 = r4.schedulePrefetch(r5, r1)
            r6.set(r5, r4)
        L7f:
            r3.traceWindowInfo()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.CacheWindowLogic.onItemPrefetched(androidx.compose.foundation.lazy.layout.CacheWindowScope, int, int):void");
    }

    public final void onPrefetchForward(CacheWindowScope cacheWindowScope, int i, int i2, int i3, int i4, int i5, float f, boolean z) {
        int i6;
        boolean z2 = Math.signum(f) == Math.signum(this.previousPassDelta);
        if (!z) {
            if (!z2 || this.shouldRefillWindow) {
                this.prefetchWindowStartExtraSpace = i3 - i5;
                this.prefetchWindowStartLine = i;
            } else {
                int iRoundToInt = MathKt.roundToInt(Math.abs(f)) + this.prefetchWindowStartExtraSpace;
                int i7 = i3 - i5;
                if (iRoundToInt > i7) {
                    iRoundToInt = i7;
                }
                this.prefetchWindowStartExtraSpace = iRoundToInt;
            }
            while (this.prefetchWindowStartExtraSpace > 0 && (i6 = this.prefetchWindowStartLine) > 0) {
                int itemSizeOrPrefetch = getItemSizeOrPrefetch(cacheWindowScope, this.prefetchWindowStartLine - 1, i6 + (-1) == i + (-1) && ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) != 0) && Math.abs(f) >= ((float) i5));
                if (itemSizeOrPrefetch == -1) {
                    return;
                }
                this.prefetchWindowStartLine--;
                this.prefetchWindowStartExtraSpace -= itemSizeOrPrefetch;
            }
            return;
        }
        if (!z2 || this.shouldRefillWindow) {
            this.prefetchWindowEndExtraSpace = i3 - i4;
            this.prefetchWindowEndLine = i2;
        } else {
            int iRoundToInt2 = MathKt.roundToInt(Math.abs(f)) + this.prefetchWindowEndExtraSpace;
            int i8 = i3 - i4;
            if (iRoundToInt2 > i8) {
                iRoundToInt2 = i8;
            }
            this.prefetchWindowEndExtraSpace = iRoundToInt2;
        }
        while (this.prefetchWindowEndExtraSpace > 0 && cacheWindowScope.getLastIndexInLine(this.prefetchWindowEndLine) != -1 && cacheWindowScope.getLastIndexInLine(this.prefetchWindowEndLine) < this.itemsCount - 1) {
            int itemSizeOrPrefetch2 = getItemSizeOrPrefetch(cacheWindowScope, this.prefetchWindowEndLine + 1, this.prefetchWindowEndLine + 1 == i2 + 1 && ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) != 0) && Math.abs(f) >= ((float) i4));
            if (itemSizeOrPrefetch2 == -1) {
                return;
            }
            this.prefetchWindowEndLine++;
            this.prefetchWindowEndExtraSpace -= itemSizeOrPrefetch2;
        }
    }

    public final void onScroll(CacheWindowScope cacheWindowScope, float f) {
        CacheWindowLogic cacheWindowLogic;
        float f2;
        int i;
        int i2;
        traceWindowInfo();
        if (cacheWindowScope.getHasVisibleItems()) {
            cacheWindowScope.getMainAxisViewportSize();
            LazyLayoutCacheWindow lazyLayoutCacheWindow = this.cacheWindow;
            if (cacheWindowScope.getDensity() != null) {
                lazyLayoutCacheWindow.getClass();
            }
            this.itemsCount = cacheWindowScope.getTotalItemsCount();
            int firstVisibleLineIndex = cacheWindowScope.getFirstVisibleLineIndex();
            int lastVisibleLineIndex = cacheWindowScope.getLastVisibleLineIndex();
            int totalItemsCount = cacheWindowScope.getTotalItemsCount();
            int mainAxisExtraSpaceStart = cacheWindowScope.getMainAxisExtraSpaceStart();
            int mainAxisExtraSpaceEnd = cacheWindowScope.getMainAxisExtraSpaceEnd();
            if (f <= 0.0f) {
                this.prefetchWindowStartExtraSpace = 0 - mainAxisExtraSpaceStart;
                this.prefetchWindowStartLine = firstVisibleLineIndex;
                while (this.prefetchWindowStartExtraSpace > 0 && (i2 = this.prefetchWindowStartLine) > 0 && this.windowCacheWithItems.containsKey(i2 - 1)) {
                    Object obj = this.windowCacheWithItems.get(this.prefetchWindowStartLine - 1);
                    obj.getClass();
                    this.prefetchWindowStartLine--;
                    this.prefetchWindowStartExtraSpace -= ((CachedItem) obj).getMainAxisSize();
                }
                removeOutOfBoundsItems(0, this.prefetchWindowStartLine - 1);
            } else {
                this.prefetchWindowEndExtraSpace = 0 - mainAxisExtraSpaceEnd;
                this.prefetchWindowEndLine = lastVisibleLineIndex;
                while (this.prefetchWindowEndExtraSpace > 0 && (i = this.prefetchWindowEndLine) < totalItemsCount - 1 && this.windowCacheWithItems.containsKey(i + 1)) {
                    Object obj2 = this.windowCacheWithItems.get(this.prefetchWindowEndLine + 1);
                    obj2.getClass();
                    int mainAxisSize = ((CachedItem) obj2).getMainAxisSize();
                    this.prefetchWindowEndLine++;
                    this.prefetchWindowEndExtraSpace -= mainAxisSize;
                }
                removeOutOfBoundsItems(this.prefetchWindowEndLine + 1, totalItemsCount - 1);
            }
        }
        if (cacheWindowScope.getHasVisibleItems()) {
            cacheWindowScope.getMainAxisViewportSize();
            cacheWindowLogic = this;
            f2 = f;
            cacheWindowLogic.onPrefetchForward(cacheWindowScope, cacheWindowScope.getFirstVisibleLineIndex(), cacheWindowScope.getLastVisibleLineIndex(), cacheWindowScope.getDensity() != null ? ((PagerState$pagerCacheWindow$1) this.cacheWindow).this$0.getLatestPageSizeWithSpacing$foundation() : 0, cacheWindowScope.getMainAxisExtraSpaceEnd(), cacheWindowScope.getMainAxisExtraSpaceStart(), f2, f <= 0.0f);
        } else {
            cacheWindowLogic = this;
            f2 = f;
        }
        cacheWindowLogic.previousPassDelta = f2;
        cacheWindowLogic.traceWindowInfo();
    }

    public final void onVisibleItemsUpdated(CacheWindowScope cacheWindowScope) {
        CacheWindowLogic cacheWindowLogic;
        CacheWindowScope cacheWindowScope2;
        int latestPageSizeWithSpacing$foundation;
        if (!this.hasUpdatedVisibleItemsOnce && this.enableInitialPrefetch) {
            LazyLayoutCacheWindow lazyLayoutCacheWindow = this.cacheWindow;
            if (cacheWindowScope.getDensity() != null) {
                cacheWindowScope.getMainAxisViewportSize();
                latestPageSizeWithSpacing$foundation = ((PagerState$pagerCacheWindow$1) lazyLayoutCacheWindow).this$0.getLatestPageSizeWithSpacing$foundation();
            } else {
                latestPageSizeWithSpacing$foundation = 0;
            }
            if (latestPageSizeWithSpacing$foundation != 0) {
                this.shouldRefillWindow = true;
            }
            this.hasUpdatedVisibleItemsOnce = true;
        }
        int i = this.previousPassItemCount;
        if (i != -1 && i != cacheWindowScope.getTotalItemsCount()) {
            this.shouldRefillWindow = true;
            if (cacheWindowScope.getHasVisibleItems()) {
                int i2 = this.prefetchWindowStartLine;
                if (i2 < 0) {
                    i2 = 0;
                }
                this.prefetchWindowStartLine = i2;
                int lastLineIndex = cacheWindowScope.getLastLineIndex();
                if (lastLineIndex != -1) {
                    int i3 = this.prefetchWindowEndLine;
                    if (i3 <= lastLineIndex) {
                        lastLineIndex = i3;
                    }
                    this.prefetchWindowEndLine = lastLineIndex;
                }
                if (this.previousPassDelta <= 0.0f) {
                    removeOutOfBoundsItems(cacheWindowScope.getLastVisibleLineIndex(), this.itemsCount - 1);
                } else {
                    removeOutOfBoundsItems(0, cacheWindowScope.getFirstVisibleLineIndex());
                }
            }
        }
        this.itemsCount = cacheWindowScope.getTotalItemsCount();
        if (cacheWindowScope.getHasVisibleItems()) {
            int visibleLineCount = cacheWindowScope.getVisibleLineCount();
            for (int i4 = 0; i4 < visibleLineCount; i4++) {
                int visibleItemLine = cacheWindowScope.getVisibleItemLine(i4);
                Object visibleLineKey = cacheWindowScope.getVisibleLineKey(i4);
                int visibleItemSize = cacheWindowScope.getVisibleItemSize(i4);
                if (visibleItemLine != -1) {
                    if (this.windowCacheWithItems.containsKey(visibleItemLine)) {
                        Object obj = this.windowCacheWithItems.get(visibleItemLine);
                        obj.getClass();
                        int mainAxisSize = ((CachedItem) obj).getMainAxisSize();
                        Object obj2 = this.windowCacheWithItems.get(visibleItemLine);
                        obj2.getClass();
                        Object key = ((CachedItem) obj2).getKey();
                        if (mainAxisSize != visibleItemSize || !Intrinsics.areEqual(key, visibleLineKey)) {
                            this.shouldRefillWindow = true;
                        }
                    }
                    MutableIntObjectMap mutableIntObjectMap = this.windowCacheWithItems;
                    CachedItem cachedItem = (CachedItem) mutableIntObjectMap.get(visibleItemLine);
                    if (cachedItem != null) {
                        cachedItem.setMainAxisSize(visibleItemSize);
                        cachedItem.setKey(visibleLineKey);
                    } else {
                        cachedItem = new CachedItem(visibleLineKey, visibleItemSize);
                    }
                    mutableIntObjectMap.set(visibleItemLine, cachedItem);
                    this.prefetchWindowStartLine = Math.min(this.prefetchWindowStartLine, visibleItemLine);
                    this.prefetchWindowEndLine = Math.max(this.prefetchWindowEndLine, visibleItemLine);
                    List list = (List) this.prefetchWindowHandles.remove(visibleItemLine);
                    if (list != null) {
                        int size = list.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            ((LazyLayoutPrefetchState.PrefetchHandle) list.get(i5)).cancel();
                        }
                    }
                }
            }
            if (this.shouldRefillWindow) {
                boolean z = this.previousPassDelta <= 0.0f;
                if (cacheWindowScope.getHasVisibleItems()) {
                    cacheWindowScope.getMainAxisViewportSize();
                    cacheWindowLogic = this;
                    cacheWindowScope2 = cacheWindowScope;
                    cacheWindowLogic.onPrefetchForward(cacheWindowScope2, cacheWindowScope.getFirstVisibleLineIndex(), cacheWindowScope.getLastVisibleLineIndex(), cacheWindowScope.getDensity() != null ? ((PagerState$pagerCacheWindow$1) this.cacheWindow).this$0.getLatestPageSizeWithSpacing$foundation() : 0, cacheWindowScope.getMainAxisExtraSpaceEnd(), cacheWindowScope.getMainAxisExtraSpaceStart(), 0.0f, z);
                } else {
                    cacheWindowLogic = this;
                    cacheWindowScope2 = cacheWindowScope;
                }
                cacheWindowLogic.shouldRefillWindow = false;
            } else {
                cacheWindowLogic = this;
                cacheWindowScope2 = cacheWindowScope;
            }
        } else {
            cacheWindowLogic = this;
            cacheWindowScope2 = cacheWindowScope;
            cacheWindowLogic.resetStrategy();
        }
        cacheWindowLogic.previousPassItemCount = cacheWindowScope2.getTotalItemsCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void removeOutOfBoundsItems(int r25, int r26) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.CacheWindowLogic.removeOutOfBoundsItems(int, int):void");
    }

    public final void resetStrategy() {
        this.prefetchWindowStartLine = Integer.MAX_VALUE;
        this.prefetchWindowEndLine = Integer.MIN_VALUE;
        this.prefetchWindowStartExtraSpace = 0;
        this.prefetchWindowEndExtraSpace = 0;
        this.shouldRefillWindow = false;
        this.windowCache.clear();
        this.windowCacheWithItems.clear();
        MutableIntObjectMap mutableIntObjectMap = this.prefetchWindowHandles;
        long[] jArr = mutableIntObjectMap.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = mutableIntObjectMap.keys[i4];
                        List list = (List) mutableIntObjectMap.values[i4];
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ((LazyLayoutPrefetchState.PrefetchHandle) list.get(i6)).cancel();
                        }
                        mutableIntObjectMap.removeValueAt(i4);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void traceWindowInfo() {
        AndroidTrace_androidKt.traceValue("prefetchWindowStartExtraSpace", this.prefetchWindowStartExtraSpace);
        AndroidTrace_androidKt.traceValue("prefetchWindowEndExtraSpace", this.prefetchWindowEndExtraSpace);
        AndroidTrace_androidKt.traceValue("prefetchWindowStartIndex", this.prefetchWindowStartLine);
        AndroidTrace_androidKt.traceValue("prefetchWindowEndIndex", this.prefetchWindowEndLine);
    }
}
