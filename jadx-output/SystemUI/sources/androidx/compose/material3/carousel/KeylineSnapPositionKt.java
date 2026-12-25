package androidx.compose.material3.carousel;

import androidx.compose.foundation.gestures.snapping.SnapPosition;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeylineSnapPositionKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.carousel.KeylineSnapPositionKt$KeylineSnapPosition$1, reason: invalid class name */
    public final class AnonymousClass1 implements SnapPosition {
        public /* synthetic */ CarouselPageSize $pageSize;

        @Override // androidx.compose.foundation.gestures.snapping.SnapPosition
        public final int position(int i, int i2, int i3, int i4, int i5, int i6) {
            return KeylineSnapPositionKt.getSnapPositionOffset(this.$pageSize.getStrategy(), i5, i6);
        }
    }

    public static final SnapPosition KeylineSnapPosition(CarouselPageSize carouselPageSize) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$pageSize = carouselPageSize;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final int getSnapPositionOffset(Strategy strategy, int i, int i2) {
        if (!strategy.isValid) {
            return 0;
        }
        int iRoundToInt = MathKt.roundToInt(strategy.getDefaultKeylines().getFirstFocal().getUnadjustedOffset() - (strategy.getItemMainAxisSize() / 2.0f));
        if (i <= CollectionsKt__CollectionsKt.getLastIndex(strategy.getStartKeylineSteps())) {
            iRoundToInt = MathKt.roundToInt(strategy.getStartKeylineSteps().get(RangesKt___RangesKt.coerceIn(CollectionsKt__CollectionsKt.getLastIndex(strategy.getStartKeylineSteps()) - i, 0, CollectionsKt__CollectionsKt.getLastIndex(strategy.getStartKeylineSteps()))).getFirstFocal().getUnadjustedOffset() - (strategy.getItemMainAxisSize() / 2.0f));
        }
        int i3 = i2 - 1;
        if (i < i3 - CollectionsKt__CollectionsKt.getLastIndex(strategy.getEndKeylineSteps()) || i2 <= strategy.getDefaultKeylines().getFocalCount()) {
            return iRoundToInt;
        }
        return MathKt.roundToInt(strategy.getEndKeylineSteps().get(RangesKt___RangesKt.coerceIn(CollectionsKt__CollectionsKt.getLastIndex(strategy.getEndKeylineSteps()) - (i3 - i), 0, CollectionsKt__CollectionsKt.getLastIndex(strategy.getEndKeylineSteps()))).getLastFocal().getUnadjustedOffset() - (strategy.getItemMainAxisSize() / 2.0f));
    }
}
