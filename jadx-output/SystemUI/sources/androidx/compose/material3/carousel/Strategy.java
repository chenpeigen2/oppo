package androidx.compose.material3.carousel;

import androidx.collection.FloatList;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Strategy {
    public static final Companion Companion = new Companion();
    private static final Strategy Empty = new Strategy(KeylineListKt.emptyKeylineList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 0.0f, 0.0f, 0.0f, 0.0f);
    public final float afterContentPadding;
    public final float availableSpace;
    public final float beforeContentPadding;
    private final KeylineList defaultKeylines;
    private final List<KeylineList> endKeylineSteps;
    public final float endShiftDistance;
    private final FloatList endShiftPoints;
    public final boolean isValid;
    public final float itemSpacing;
    private List<KeylineList> lastStartAndEndKeylineListSteps;
    private final List<KeylineList> startKeylineSteps;
    public final float startShiftDistance;
    private final FloatList startShiftPoints;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Strategy getEmpty() {
            return Strategy.Empty;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public Strategy(androidx.compose.material3.carousel.KeylineList r18, float r19, float r20, float r21, float r22) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.carousel.Strategy.<init>(androidx.compose.material3.carousel.KeylineList, float, float, float, float):void");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Strategy)) {
            return false;
        }
        boolean z = this.isValid;
        if (!z && !((Strategy) obj).isValid) {
            return true;
        }
        Strategy strategy = (Strategy) obj;
        return z == strategy.isValid && this.availableSpace == strategy.availableSpace && this.itemSpacing == strategy.itemSpacing && this.beforeContentPadding == strategy.beforeContentPadding && this.afterContentPadding == strategy.afterContentPadding && getItemMainAxisSize() == strategy.getItemMainAxisSize() && this.startShiftDistance == strategy.startShiftDistance && this.endShiftDistance == strategy.endShiftDistance && Intrinsics.areEqual(this.startShiftPoints, strategy.startShiftPoints) && Intrinsics.areEqual(this.endShiftPoints, strategy.endShiftPoints) && Intrinsics.areEqual(this.defaultKeylines, strategy.defaultKeylines);
    }

    public final float getAfterContentPadding() {
        return this.afterContentPadding;
    }

    public final float getAvailableSpace() {
        return this.availableSpace;
    }

    public final float getBeforeContentPadding() {
        return this.beforeContentPadding;
    }

    public final KeylineList getDefaultKeylines() {
        return this.defaultKeylines;
    }

    public final List<KeylineList> getEndKeylineSteps() {
        return this.endKeylineSteps;
    }

    public final float getItemMainAxisSize() {
        return this.defaultKeylines.getFirstFocal().getSize();
    }

    public final float getItemSpacing() {
        return this.itemSpacing;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final KeylineList getKeylineListForScrollOffset$material3(float f, float f2, boolean z) {
        ShiftPointRange shiftPointRange;
        float fMax = Math.max(0.0f, f);
        float fMax2 = Math.max(0.0f, f2 - this.endShiftDistance);
        float f3 = this.startShiftDistance;
        if (f3 <= fMax && fMax <= fMax2) {
            return this.defaultKeylines;
        }
        float fLerp = StrategyKt.lerp(1.0f, 0.0f, 0.0f, f3, fMax);
        FloatList floatList = this.startShiftPoints;
        List<KeylineList> list = this.startKeylineSteps;
        if (fMax > fMax2) {
            fLerp = StrategyKt.lerp(0.0f, 1.0f, fMax2, f2, fMax);
            floatList = this.endShiftPoints;
            list = this.endKeylineSteps;
            if (fMax2 < 0.01f && this.startKeylineSteps.size() == 2 && this.endKeylineSteps.size() == 2) {
                if (this.lastStartAndEndKeylineListSteps == null) {
                    this.lastStartAndEndKeylineListSteps = CollectionsKt__CollectionsKt.listOf((Object[]) new KeylineList[]{CollectionsKt___CollectionsKt.last((List) this.startKeylineSteps), CollectionsKt___CollectionsKt.last((List) this.endKeylineSteps)});
                }
                list = this.lastStartAndEndKeylineListSteps;
                list.getClass();
            }
        }
        int size = list.size();
        float f4 = floatList.get(0);
        Iterator it = RangesKt___RangesKt.until(1, size).iterator();
        while (true) {
            if (!it.hasNext()) {
                shiftPointRange = new ShiftPointRange(0, 0, 0.0f);
                break;
            }
            int iNextInt = ((IntIterator) it).nextInt();
            float f5 = floatList.get(iNextInt);
            if (fLerp <= f5) {
                shiftPointRange = new ShiftPointRange(iNextInt - 1, iNextInt, StrategyKt.lerp(0.0f, 1.0f, f4, f5, fLerp));
                break;
            }
            f4 = f5;
        }
        if (z) {
            return list.get(MathKt.roundToInt(shiftPointRange.getSteppedInterpolation()) == 0 ? shiftPointRange.getFromStepIndex() : shiftPointRange.getToStepIndex());
        }
        return KeylineListKt.lerp(list.get(shiftPointRange.getFromStepIndex()), list.get(shiftPointRange.getToStepIndex()), shiftPointRange.getSteppedInterpolation());
    }

    public final List<KeylineList> getStartKeylineSteps() {
        return this.startKeylineSteps;
    }

    public final int hashCode() {
        boolean z = this.isValid;
        if (!z) {
            return Boolean.hashCode(z);
        }
        return this.defaultKeylines.hashCode() + ((this.endShiftPoints.hashCode() + ((this.startShiftPoints.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.endShiftDistance, ChangeSize$$ExternalSyntheticOutline0.m(this.startShiftDistance, (Float.hashCode(getItemMainAxisSize()) + ChangeSize$$ExternalSyntheticOutline0.m(this.afterContentPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.beforeContentPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.itemSpacing, ChangeSize$$ExternalSyntheticOutline0.m(this.availableSpace, Boolean.hashCode(z) * 31, 31), 31), 31), 31)) * 31, 31), 31)) * 31)) * 31);
    }

    public Strategy(KeylineList keylineList, List list, List list2, float f, float f2, float f3, float f4) {
        this.defaultKeylines = keylineList;
        this.startKeylineSteps = list;
        this.endKeylineSteps = list2;
        this.availableSpace = f;
        this.itemSpacing = f2;
        this.beforeContentPadding = f3;
        this.afterContentPadding = f4;
        float fMax = list.isEmpty() ? 0.0f : Math.max(((Keyline) CollectionsKt___CollectionsKt.first((List) CollectionsKt___CollectionsKt.last(list))).getUnadjustedOffset() - ((Keyline) CollectionsKt___CollectionsKt.first((List) CollectionsKt___CollectionsKt.first(list))).getUnadjustedOffset(), f3);
        this.startShiftDistance = fMax;
        float fMax2 = list2.isEmpty() ? 0.0f : Math.max(((Keyline) CollectionsKt___CollectionsKt.last((List) CollectionsKt___CollectionsKt.first(list2))).getUnadjustedOffset() - ((Keyline) CollectionsKt___CollectionsKt.last((List) CollectionsKt___CollectionsKt.last(list2))).getUnadjustedOffset(), f4);
        this.endShiftDistance = fMax2;
        this.startShiftPoints = StrategyKt.access$getStepInterpolationPoints(fMax, list, true);
        this.endShiftPoints = StrategyKt.access$getStepInterpolationPoints(fMax2, list2, false);
        this.isValid = (keylineList.$$delegate_0.isEmpty() || f == 0.0f || getItemMainAxisSize() == 0.0f) ? false : true;
    }
}
