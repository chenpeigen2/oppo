package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PreCaptureViewModel$beginPartialScreenshot$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Rect $regionBoxRect;
    int label;
    final /* synthetic */ PreCaptureViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreCaptureViewModel$beginPartialScreenshot$1(PreCaptureViewModel preCaptureViewModel, Rect rect, Continuation continuation) {
        super(2, continuation);
        this.this$0 = preCaptureViewModel;
        this.$regionBoxRect = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreCaptureViewModel$beginPartialScreenshot$1(this.this$0, this.$regionBoxRect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreCaptureViewModel$beginPartialScreenshot$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (r6.requestPartialScreenshot(r1, r4, r3, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L12:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L19:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2b
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            r5.label = r3
            r3 = 200(0xc8, double:9.9E-322)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
            if (r6 != r0) goto L2b
            goto L47
        L2b:
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel r6 = r5.this$0
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor r6 = com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel.access$getScreenshotInteractor$p(r6)
            android.graphics.Rect r1 = r5.$regionBoxRect
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel r3 = r5.this$0
            int r4 = r3.displayId
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel r3 = r3.getToolbarViewModel()
            android.net.Uri r3 = r3.getCurrentSaveLocationUri()
            r5.label = r2
            java.lang.Object r5 = r6.requestPartialScreenshot(r1, r4, r3, r5)
            if (r5 != r0) goto L48
        L47:
            return r0
        L48:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel$beginPartialScreenshot$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
