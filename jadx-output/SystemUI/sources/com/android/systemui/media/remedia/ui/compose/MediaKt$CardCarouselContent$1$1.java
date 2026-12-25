package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.material3.carousel.CarouselState;
import androidx.compose.runtime.MutableState;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaKt$CardCarouselContent$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CarouselState $carouselState;
    final /* synthetic */ MutableState $userTappedIndex$delegate;
    final /* synthetic */ MediaViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$CardCarouselContent$1$1(MediaViewModel mediaViewModel, CarouselState carouselState, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = mediaViewModel;
        this.$carouselState = carouselState;
        this.$userTappedIndex$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaKt$CardCarouselContent$1$1(this.$viewModel, this.$carouselState, this.$userTappedIndex$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaKt$CardCarouselContent$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$viewModel.getCurrentIndex() != this.$carouselState.getCurrentItem()) {
                this.$userTappedIndex$delegate.setValue(Boxing.boxInt(this.$viewModel.getCurrentIndex()));
                CarouselState carouselState = this.$carouselState;
                int currentIndex = this.$viewModel.getCurrentIndex();
                this.label = 1;
                if (carouselState.animateScrollToItem(currentIndex, AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
