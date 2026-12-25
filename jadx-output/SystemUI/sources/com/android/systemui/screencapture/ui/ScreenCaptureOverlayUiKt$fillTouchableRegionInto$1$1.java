package com.android.systemui.screencapture.ui;

import android.graphics.Region;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureOverlayUiKt$fillTouchableRegionInto$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Region $outRegion;
    final /* synthetic */ ScreenCaptureCameraTransformationViewModel $this_fillTouchableRegionInto;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.ui.ScreenCaptureOverlayUiKt$fillTouchableRegionInto$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Region $outRegion;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Region region, Continuation continuation) {
            super(2, continuation);
            this.$outRegion = region;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$outRegion, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Region) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Region region = (Region) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$outRegion.set(region);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureOverlayUiKt$fillTouchableRegionInto$1$1(ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel, Region region, Continuation continuation) {
        super(2, continuation);
        this.$this_fillTouchableRegionInto = screenCaptureCameraTransformationViewModel;
        this.$outRegion = region;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureOverlayUiKt$fillTouchableRegionInto$1$1 screenCaptureOverlayUiKt$fillTouchableRegionInto$1$1 = new ScreenCaptureOverlayUiKt$fillTouchableRegionInto$1$1(this.$this_fillTouchableRegionInto, this.$outRegion, continuation);
        screenCaptureOverlayUiKt$fillTouchableRegionInto$1$1.L$0 = obj;
        return screenCaptureOverlayUiKt$fillTouchableRegionInto$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureOverlayUiKt$fillTouchableRegionInto$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel = this.$this_fillTouchableRegionInto;
        ScreenCaptureOverlayUiKt$fillTouchableRegionInto$1$1$$ExternalSyntheticLambda0 screenCaptureOverlayUiKt$fillTouchableRegionInto$1$1$$ExternalSyntheticLambda0 = new ScreenCaptureOverlayUiKt$fillTouchableRegionInto$1$1$$ExternalSyntheticLambda0();
        screenCaptureOverlayUiKt$fillTouchableRegionInto$1$1$$ExternalSyntheticLambda0.f$0 = screenCaptureCameraTransformationViewModel;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.m11150sampleHG0u8IE(SnapshotStateKt.snapshotFlow(screenCaptureOverlayUiKt$fillTouchableRegionInto$1$1$$ExternalSyntheticLambda0), ScreenCaptureOverlayUiKt.outsideRegionUpdateSampleDuration), new AnonymousClass2(this.$outRegion, null)), coroutineScope);
        return Unit.INSTANCE;
    }
}
