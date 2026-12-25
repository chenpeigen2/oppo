package androidx.compose.material3.carousel;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.ScrollIndicatorState;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CarouselState implements ScrollableState {
    public static final Companion Companion = new Companion();
    private static final Saver Saver = ListSaverKt.listSaver(new CarouselState$$ExternalSyntheticLambda0(), new CarouselState$$ExternalSyntheticLambda1());
    private CarouselPagerState pagerState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver getSaver() {
            return CarouselState.Saver;
        }
    }

    public CarouselState(int i, float f, Function0 function0) {
        this.pagerState = new CarouselPagerState(i, f, function0);
    }

    public final Object animateScrollToItem(int i, AnimationSpec animationSpec, Continuation continuation) {
        CarouselPagerState carouselPagerState = this.pagerState;
        if ((i == carouselPagerState.getCurrentPage() && carouselPagerState.getCurrentPageOffsetFraction() == 0.0f) || carouselPagerState.getPageCount() == 0) {
            return Unit.INSTANCE;
        }
        Object objScroll = carouselPagerState.scroll(MutatePriority.Default, new CarouselState$animateScrollToItem$2$1(carouselPagerState, carouselPagerState.getPageCount() > 0 ? RangesKt___RangesKt.coerceIn(i, 0, carouselPagerState.getPageCount() - 1) : 0, animationSpec, null), continuation);
        return objScroll == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float dispatchRawDelta(float f) {
        return this.pagerState.dispatchRawDelta(f);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public /* bridge */ /* synthetic */ boolean getCanScrollBackward() {
        return super.getCanScrollBackward();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public /* bridge */ /* synthetic */ boolean getCanScrollForward() {
        return super.getCanScrollForward();
    }

    public final int getCurrentItem() {
        return this.pagerState.getCurrentPage();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public /* bridge */ /* synthetic */ boolean getLastScrolledBackward() {
        return super.getLastScrolledBackward();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public /* bridge */ /* synthetic */ boolean getLastScrolledForward() {
        return super.getLastScrolledForward();
    }

    public final CarouselPagerState getPagerState$material3() {
        return this.pagerState;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public /* bridge */ /* synthetic */ ScrollIndicatorState getScrollIndicatorState() {
        return super.getScrollIndicatorState();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.pagerState.isScrollInProgress();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objScroll = this.pagerState.scroll(mutatePriority, function2, continuation);
        return objScroll == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }

    public final Object scrollToItem(int i, Continuation continuation) {
        Object objScrollToPage = this.pagerState.scrollToPage(i, 0.0f, continuation);
        return objScrollToPage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScrollToPage : Unit.INSTANCE;
    }

    public final void setPagerState$material3(CarouselPagerState carouselPagerState) {
        this.pagerState = carouselPagerState;
    }
}
