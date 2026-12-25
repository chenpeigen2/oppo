package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultPagerNestedScrollConnection implements NestedScrollConnection {
    private final Orientation orientation;
    private final PagerState state;

    public DefaultPagerNestedScrollConnection(PagerState pagerState, Orientation orientation) {
        this.state = pagerState;
        this.orientation = orientation;
    }

    /* renamed from: consumeOnOrientation-QWom1Mo, reason: not valid java name */
    public final long m604consumeOnOrientationQWom1Mo(long j, Orientation orientation) {
        return orientation == Orientation.Vertical ? Velocity.m4601copyOhffZ5M$default(2, 0.0f, 0.0f, j) : Velocity.m4601copyOhffZ5M$default(1, 0.0f, 0.0f, j);
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final PagerState getState() {
        return this.state;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        return Velocity.m4600boximpl(m604consumeOnOrientationQWom1Mo(j2, this.orientation));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        if (i == NestedScrollSource.Companion.m3728getSideEffectWNlRxjI()) {
            if (Float.intBitsToFloat((int) (this.orientation == Orientation.Horizontal ? j2 >> 32 : 4294967295L & j2)) != 0.0f) {
                throw new CancellationException("Scroll cancelled");
            }
        }
        return Offset.Companion.m2843getZeroF1C5BW0();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return super.mo316onPreFlingQWom1Mo(j, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    public final long mo605onPreScrollOzD1aCk(int i, long j) {
        if (i == NestedScrollSource.Companion.m3729getUserInputWNlRxjI() && Math.abs(this.state.getCurrentPageOffsetFraction()) > 1.0E-6d) {
            Orientation orientation = this.orientation;
            Orientation orientation2 = Orientation.Horizontal;
            if (Math.abs(Float.intBitsToFloat((int) (orientation == orientation2 ? j >> 32 : j & 4294967295L))) > 0.0f) {
                PagerLayoutInfo layoutInfo = this.state.getLayoutInfo();
                float currentPageOffsetFraction = this.state.getCurrentPageOffsetFraction() * this.state.getPageSize$foundation();
                PagerMeasureResult pagerMeasureResult = (PagerMeasureResult) layoutInfo;
                float pageSpacing = ((pagerMeasureResult.getPageSpacing() + pagerMeasureResult.getPageSize()) * (-Math.signum(this.state.getCurrentPageOffsetFraction()))) + currentPageOffsetFraction;
                if (this.state.getCurrentPageOffsetFraction() > 0.0f) {
                    pageSpacing = currentPageOffsetFraction;
                    currentPageOffsetFraction = pageSpacing;
                }
                float fCoerceIn = RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (this.orientation == orientation2 ? j >> 32 : j & 4294967295L)), currentPageOffsetFraction, pageSpacing);
                float fDispatchRawDelta = (this.orientation == orientation2 && pagerMeasureResult.getReverseLayout()) ? this.state.dispatchRawDelta(fCoerceIn) : -this.state.dispatchRawDelta(-fCoerceIn);
                float fIntBitsToFloat = this.orientation == orientation2 ? fDispatchRawDelta : Float.intBitsToFloat((int) (j >> 32));
                if (this.orientation != Orientation.Vertical) {
                    fDispatchRawDelta = Float.intBitsToFloat((int) (j & 4294967295L));
                }
                return (Float.floatToRawIntBits(fDispatchRawDelta) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
            }
        }
        return Offset.Companion.m2843getZeroF1C5BW0();
    }
}
