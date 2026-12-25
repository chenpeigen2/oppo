package com.android.systemui.screencapture.ui;

import android.graphics.Region;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.android.systemui.util.view.ViewTreeObserverExtKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureOverlayUi$DialogContent$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Region $cameraTouchableRegion;
    final /* synthetic */ Region $drawingTouchableRegion;
    final /* synthetic */ Window $window;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureOverlayUi$DialogContent$1$1(Window window, Region region, Region region2, Continuation continuation) {
        super(2, continuation);
        this.$window = window;
        this.$drawingTouchableRegion = region;
        this.$cameraTouchableRegion = region2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureOverlayUi$DialogContent$1$1(this.$window, this.$drawingTouchableRegion, this.$cameraTouchableRegion, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureOverlayUi$DialogContent$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ViewTreeObserver viewTreeObserver = this.$window.getDecorView().getViewTreeObserver();
            Region region = this.$drawingTouchableRegion;
            Region region2 = this.$cameraTouchableRegion;
            ScreenCaptureOverlayUi$DialogContent$1$1$$ExternalSyntheticLambda0 screenCaptureOverlayUi$DialogContent$1$1$$ExternalSyntheticLambda0 = new ScreenCaptureOverlayUi$DialogContent$1$1$$ExternalSyntheticLambda0();
            screenCaptureOverlayUi$DialogContent$1$1$$ExternalSyntheticLambda0.f$0 = region;
            screenCaptureOverlayUi$DialogContent$1$1$$ExternalSyntheticLambda0.f$1 = region2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ViewTreeObserverExtKt.listenToComputeInternalInsets(viewTreeObserver, screenCaptureOverlayUi$DialogContent$1$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
