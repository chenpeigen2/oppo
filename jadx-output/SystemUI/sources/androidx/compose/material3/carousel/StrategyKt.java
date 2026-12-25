package androidx.compose.material3.carousel;

import androidx.collection.FloatListKt;
import androidx.collection.MutableFloatList;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StrategyKt {
    public static final MutableFloatList access$getStepInterpolationPoints(float f, List list, boolean z) {
        MutableFloatList mutableFloatListMutableFloatListOf = FloatListKt.mutableFloatListOf(0.0f);
        if (f != 0.0f && !list.isEmpty()) {
            IntRange intRangeUntil = RangesKt___RangesKt.until(1, list.size());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                int i = iNextInt - 1;
                KeylineList keylineList = (KeylineList) list.get(i);
                KeylineList keylineList2 = (KeylineList) list.get(iNextInt);
                mutableFloatListMutableFloatListOf.add(iNextInt == CollectionsKt__CollectionsKt.getLastIndex(list) ? 1.0f : mutableFloatListMutableFloatListOf.get(i) + ((z ? ((Keyline) CollectionsKt___CollectionsKt.first((List) keylineList2)).getUnadjustedOffset() - ((Keyline) CollectionsKt___CollectionsKt.first((List) keylineList)).getUnadjustedOffset() : ((Keyline) CollectionsKt___CollectionsKt.last((List) keylineList)).getUnadjustedOffset() - ((Keyline) CollectionsKt___CollectionsKt.last((List) keylineList2)).getUnadjustedOffset()) / f));
                arrayList.add(Boolean.TRUE);
            }
        }
        return mutableFloatListMutableFloatListOf;
    }

    public static final KeylineList createShiftedKeylineListForContentPadding(KeylineList keylineList, float f, float f2, float f3, Keyline keyline, int i) {
        ArrayList arrayList = new ArrayList(keylineList.size());
        int size = keylineList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = keylineList.get(i2);
            if (!((Keyline) obj).isAnchor) {
                arrayList.add(obj);
            }
        }
        float size2 = f3 / arrayList.size();
        float offset = (keyline.getOffset() - (size2 / 2.0f)) + f3;
        StrategyKt$$ExternalSyntheticLambda1 strategyKt$$ExternalSyntheticLambda1 = new StrategyKt$$ExternalSyntheticLambda1();
        strategyKt$$ExternalSyntheticLambda1.f$0 = keylineList;
        strategyKt$$ExternalSyntheticLambda1.f$1 = size2;
        VarHandle.storeStoreFence();
        KeylineList keylineListKeylineListOf = KeylineListKt.keylineListOf(f, f2, i, offset, strategyKt$$ExternalSyntheticLambda1);
        ArrayList arrayList2 = new ArrayList(keylineListKeylineListOf.size());
        int size3 = keylineListKeylineListOf.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Keyline keyline2 = (Keyline) keylineListKeylineListOf.get(i3);
            arrayList2.add(keyline2.copy(keyline2.size, keyline2.offset, keylineList.get(i3).getUnadjustedOffset(), keyline2.isFocal, keyline2.isAnchor, keyline2.isPivot, keyline2.cutoff));
        }
        return new KeylineList(arrayList2);
    }

    public static final float lerp(float f, float f2, float f3, float f4, float f5) {
        return f5 <= f3 ? f : f5 >= f4 ? f2 : MathHelpersKt.lerp(f, f2, (f5 - f3) / (f4 - f3));
    }

    public static final KeylineList moveKeylineAndCreateShiftedKeylineList(KeylineList keylineList, int i, int i2, float f, float f2) {
        int i3 = i > i2 ? 1 : -1;
        float size = ((keylineList.get(i).getSize() - keylineList.get(i).getCutoff()) + f2) * i3;
        int pivotIndex = keylineList.getPivotIndex() + i3;
        float offset = keylineList.getPivot().getOffset() + size;
        StrategyKt$$ExternalSyntheticLambda0 strategyKt$$ExternalSyntheticLambda0 = new StrategyKt$$ExternalSyntheticLambda0();
        strategyKt$$ExternalSyntheticLambda0.f$0 = keylineList;
        strategyKt$$ExternalSyntheticLambda0.f$1 = i;
        strategyKt$$ExternalSyntheticLambda0.f$2 = i2;
        VarHandle.storeStoreFence();
        return KeylineListKt.keylineListOf(f, f2, pivotIndex, offset, strategyKt$$ExternalSyntheticLambda0);
    }
}
