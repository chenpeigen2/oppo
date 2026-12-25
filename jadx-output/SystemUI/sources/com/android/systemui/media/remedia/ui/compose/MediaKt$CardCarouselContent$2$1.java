package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.material3.carousel.CarouselState;
import androidx.compose.runtime.MutableState;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaKt$CardCarouselContent$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CarouselState $carouselState;
    final /* synthetic */ MediaPresentationStyle $presentationStyle;
    final /* synthetic */ MutableState $userTappedIndex$delegate;
    final /* synthetic */ MediaViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$CardCarouselContent$2$1(CarouselState carouselState, MediaViewModel mediaViewModel, MediaPresentationStyle mediaPresentationStyle, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$carouselState = carouselState;
        this.$viewModel = mediaViewModel;
        this.$presentationStyle = mediaPresentationStyle;
        this.$userTappedIndex$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaKt$CardCarouselContent$2$1(this.$carouselState, this.$viewModel, this.$presentationStyle, this.$userTappedIndex$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaKt$CardCarouselContent$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 0
            if (r0 != 0) goto L70
            kotlin.ResultKt.throwOnFailure(r4)
            androidx.compose.material3.carousel.CarouselState r4 = r3.$carouselState
            int r4 = r4.getCurrentItem()
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r0 = r3.$viewModel
            java.util.List r0 = r0.getCards()
            int r0 = r0.size()
            if (r4 >= r0) goto L6d
            androidx.compose.runtime.MutableState r4 = r3.$userTappedIndex$delegate
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L3e
            androidx.compose.material3.carousel.CarouselState r4 = r3.$carouselState
            int r4 = r4.getCurrentItem()
            androidx.compose.runtime.MutableState r0 = r3.$userTappedIndex$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L38
            goto L6d
        L38:
            int r0 = r0.intValue()
            if (r4 != r0) goto L6d
        L3e:
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r4 = r3.$viewModel
            androidx.compose.material3.carousel.CarouselState r0 = r3.$carouselState
            int r0 = r0.getCurrentItem()
            r4.onCardSelected(r0)
            com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r4 = com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle.Thumbnail
            com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r0 = com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle.Compact
            com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle[] r4 = new com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle[]{r4, r0}
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.listOf(r4)
            com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r0 = r3.$presentationStyle
            boolean r4 = r4.contains(r0)
            r4 = r4 ^ 1
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r0 = r3.$viewModel
            androidx.compose.material3.carousel.CarouselState r2 = r3.$carouselState
            int r2 = r2.getCurrentItem()
            r0.onCardVisible(r2, r4)
            androidx.compose.runtime.MutableState r3 = r3.$userTappedIndex$delegate
            r3.setValue(r1)
        L6d:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L70:
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt$CardCarouselContent$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
