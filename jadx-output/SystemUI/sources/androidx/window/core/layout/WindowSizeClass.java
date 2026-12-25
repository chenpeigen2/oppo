package androidx.window.core.layout;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import com.oplus.zoom.common.ZoomParameterHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowSizeClass {
    public static final Set<WindowSizeClass> BREAKPOINTS_V1;
    public static final Set<WindowSizeClass> BREAKPOINTS_V2;
    public static final Companion Companion;
    private static final List<Integer> HEIGHT_DP_BREAKPOINTS_V1;
    private static final List<Integer> HEIGHT_DP_BREAKPOINTS_V2;
    private static final List<Integer> WIDTH_DP_BREAKPOINTS_V1;
    private static final List<Integer> WIDTH_DP_BREAKPOINTS_V2;
    public final int minHeightDp;
    public final int minWidthDp;

    static {
        Companion companion = new Companion(0);
        Companion = companion;
        List<Integer> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 600, Integer.valueOf(ZoomParameterHelper.MIDDLE_SCREEN_WIDTH_THRESHOLD_DP)});
        WIDTH_DP_BREAKPOINTS_V1 = listListOf;
        List<Integer> listPlus = CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1200, 1600}));
        WIDTH_DP_BREAKPOINTS_V2 = listPlus;
        List<Integer> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, Integer.valueOf(ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP), 900});
        HEIGHT_DP_BREAKPOINTS_V1 = listListOf2;
        HEIGHT_DP_BREAKPOINTS_V2 = listListOf2;
        BREAKPOINTS_V1 = Companion.access$createBreakpointSet(companion, listListOf, listListOf2);
        BREAKPOINTS_V2 = Companion.access$createBreakpointSet(companion, listPlus, listListOf2);
    }

    public WindowSizeClass(int i, int i2) {
        this.minWidthDp = i;
        this.minHeightDp = i2;
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TransferableContent$Source$$ExternalSyntheticOutline0.m("Expected minWidthDp to be at least 0, minWidthDp: ", i, '.'));
            throw null;
        }
        if (i2 >= 0) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) TransferableContent$Source$$ExternalSyntheticOutline0.m("Expected minHeightDp to be at least 0, minHeightDp: ", i2, '.'));
        throw null;
    }

    @Deprecated
    public static final WindowSizeClass compute(float f, float f2) {
        return Companion.compute(f, f2);
    }

    @Deprecated
    public static /* synthetic */ void getWindowHeightSizeClass$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getWindowWidthSizeClass$annotations() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WindowSizeClass.class != obj.getClass()) {
            return false;
        }
        WindowSizeClass windowSizeClass = (WindowSizeClass) obj;
        return this.minWidthDp == windowSizeClass.minWidthDp && this.minHeightDp == windowSizeClass.minHeightDp;
    }

    public final int getMinHeightDp() {
        return this.minHeightDp;
    }

    public final int getMinWidthDp() {
        return this.minWidthDp;
    }

    public final WindowHeightSizeClass getWindowHeightSizeClass() {
        return WindowHeightSizeClass.Companion.compute$window_core(this.minHeightDp);
    }

    public final WindowWidthSizeClass getWindowWidthSizeClass() {
        return WindowWidthSizeClass.Companion.compute$window_core(this.minWidthDp);
    }

    public final int hashCode() {
        return (this.minWidthDp * 31) + this.minHeightDp;
    }

    public final boolean isAtLeastBreakpoint(int i, int i2) {
        return this.minWidthDp >= i && isHeightAtLeastBreakpoint(i2);
    }

    public final boolean isHeightAtLeastBreakpoint(int i) {
        return this.minHeightDp >= i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WindowSizeClass(minWidthDp=");
        sb.append(this.minWidthDp);
        sb.append(", minHeightDp=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.minHeightDp, ')');
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public static final Set access$createBreakpointSet(Companion companion, List list, List list2) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                List list3 = list2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new WindowSizeClass(iIntValue, ((Number) it2.next()).intValue()));
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
            }
            return CollectionsKt___CollectionsKt.toSet(arrayList);
        }

        @Deprecated
        public final WindowSizeClass compute(float f, float f2) {
            int i = 0;
            int i2 = f >= 840.0f ? ZoomParameterHelper.MIDDLE_SCREEN_WIDTH_THRESHOLD_DP : f >= 600.0f ? 600 : 0;
            if (f2 >= 900.0f) {
                i = 900;
            } else if (f2 >= 480.0f) {
                i = ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP;
            }
            return new WindowSizeClass(i2, i);
        }

        private Companion() {
        }
    }
}
