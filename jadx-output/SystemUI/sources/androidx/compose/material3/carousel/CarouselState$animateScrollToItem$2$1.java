package androidx.compose.material3.carousel;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope;
import androidx.compose.foundation.pager.PagerMeasureResult;
import androidx.compose.foundation.pager.PagerScrollScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class CarouselState$animateScrollToItem$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AnimationSpec $animationSpec;
    final /* synthetic */ int $targetPage;
    final /* synthetic */ CarouselPagerState $this_with;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselState$animateScrollToItem$2$1(CarouselPagerState carouselPagerState, int i, AnimationSpec animationSpec, Continuation continuation) {
        super(2, continuation);
        this.$this_with = carouselPagerState;
        this.$targetPage = i;
        this.$animationSpec = animationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CarouselState$animateScrollToItem$2$1 carouselState$animateScrollToItem$2$1 = new CarouselState$animateScrollToItem$2$1(this.$this_with, this.$targetPage, this.$animationSpec, continuation);
        carouselState$animateScrollToItem$2$1.L$0 = obj;
        return carouselState$animateScrollToItem$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CarouselState$animateScrollToItem$2$1) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int firstVisibleItemIndex;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LazyLayoutScrollScope LazyLayoutScrollScope = PagerScrollScopeKt.LazyLayoutScrollScope(this.$this_with, (ScrollScope) this.L$0);
            CarouselPagerState carouselPagerState = this.$this_with;
            int i2 = this.$targetPage;
            AnimationSpec animationSpec = this.$animationSpec;
            this.label = 1;
            carouselPagerState.updateTargetPage(LazyLayoutScrollScope, Boxing.boxInt(i2).intValue());
            boolean z = i2 > LazyLayoutScrollScope.getFirstVisibleItemIndex();
            int lastVisibleItemIndex = (LazyLayoutScrollScope.getLastVisibleItemIndex() - LazyLayoutScrollScope.getFirstVisibleItemIndex()) + 1;
            if (((z && i2 > LazyLayoutScrollScope.getLastVisibleItemIndex()) || (!z && i2 < LazyLayoutScrollScope.getFirstVisibleItemIndex())) && Math.abs(i2 - LazyLayoutScrollScope.getFirstVisibleItemIndex()) >= 3) {
                if (z) {
                    firstVisibleItemIndex = i2 - lastVisibleItemIndex;
                    int firstVisibleItemIndex2 = LazyLayoutScrollScope.getFirstVisibleItemIndex();
                    if (firstVisibleItemIndex < firstVisibleItemIndex2) {
                        firstVisibleItemIndex = firstVisibleItemIndex2;
                    }
                } else {
                    int i3 = lastVisibleItemIndex + i2;
                    firstVisibleItemIndex = LazyLayoutScrollScope.getFirstVisibleItemIndex();
                    if (i3 <= firstVisibleItemIndex) {
                        firstVisibleItemIndex = i3;
                    }
                }
                LazyLayoutScrollScope.snapToItem(firstVisibleItemIndex, 0);
            }
            int currentPage = carouselPagerState.getCurrentPage();
            int iMo609getViewportSizeYbymL2g = (int) (((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getOrientation() == Orientation.Horizontal ? ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).mo609getViewportSizeYbymL2g() >> 32 : ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).mo609getViewportSizeYbymL2g() & 4294967295L);
            float pageSize = ((i2 - currentPage) * (((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getPageSize() + ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getPageSpacing())) + (((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getSnapPosition().position(iMo609getViewportSizeYbymL2g, ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getPageSize(), ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getBeforeContentPadding(), ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getAfterContentPadding(), currentPage, carouselPagerState.getPageCount()) - ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getSnapPosition().position(iMo609getViewportSizeYbymL2g, ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getPageSize(), ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getBeforeContentPadding(), ((PagerMeasureResult) carouselPagerState.getLayoutInfo()).getAfterContentPadding(), i2, carouselPagerState.getPageCount())) + 0.0f;
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            CarouselStateKt$$ExternalSyntheticLambda1 carouselStateKt$$ExternalSyntheticLambda1 = new CarouselStateKt$$ExternalSyntheticLambda1();
            carouselStateKt$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
            carouselStateKt$$ExternalSyntheticLambda1.f$1 = LazyLayoutScrollScope;
            VarHandle.storeStoreFence();
            Object objAnimate$default = SuspendAnimationKt.animate$default(pageSize, animationSpec, carouselStateKt$$ExternalSyntheticLambda1, this, 4);
            if (objAnimate$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objAnimate$default = Unit.INSTANCE;
            }
            if (objAnimate$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
