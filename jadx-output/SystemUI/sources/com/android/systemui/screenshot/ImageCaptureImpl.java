package com.android.systemui.screenshot;

import android.app.IActivityTaskManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.IWindowManager;
import android.window.ScreenCaptureInternal;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ImageCaptureImpl implements ImageCapture {
    private final IActivityTaskManager atmService;
    private final CoroutineDispatcher bgContext;
    private final IWindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ImageCaptureImpl$captureTask$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ImageCaptureImpl.captureTask$suspendImpl(ImageCaptureImpl.this, 0, this);
        }
    }

    public ImageCaptureImpl(IWindowManager iWindowManager, IActivityTaskManager iActivityTaskManager, CoroutineDispatcher coroutineDispatcher) {
        this.windowManager = iWindowManager;
        this.atmService = iActivityTaskManager;
        this.bgContext = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object captureTask$suspendImpl(com.android.systemui.screenshot.ImageCaptureImpl r5, int r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.android.systemui.screenshot.ImageCaptureImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screenshot.ImageCaptureImpl$captureTask$1 r0 = (com.android.systemui.screenshot.ImageCaptureImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.ImageCaptureImpl$captureTask$1 r0 = new com.android.systemui.screenshot.ImageCaptureImpl$captureTask$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r5 = r0.L$0
            com.android.systemui.screenshot.ImageCaptureImpl r5 = (com.android.systemui.screenshot.ImageCaptureImpl) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = r5.bgContext
            com.android.systemui.screenshot.ImageCaptureImpl$captureTask$snapshot$1 r2 = new com.android.systemui.screenshot.ImageCaptureImpl$captureTask$snapshot$1
            r2.<init>(r6, r3)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L4f
            return r1
        L4f:
            android.window.TaskSnapshot r7 = (android.window.TaskSnapshot) r7
            if (r7 != 0) goto L54
            return r3
        L54:
            android.graphics.Bitmap r5 = r7.wrapToBitmap()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ImageCaptureImpl.captureTask$suspendImpl(com.android.systemui.screenshot.ImageCaptureImpl, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.screenshot.ImageCapture
    public Bitmap captureDisplay(int i, Rect rect) {
        ScreenCaptureInternal.CaptureArgs captureArgsBuild = new ScreenCaptureInternal.CaptureArgs.Builder().setSourceCrop(rect).build();
        ScreenCaptureInternal.SynchronousScreenCaptureListener synchronousScreenCaptureListenerCreateSyncCaptureListener = ScreenCaptureInternal.createSyncCaptureListener();
        this.windowManager.captureDisplay(i, captureArgsBuild, synchronousScreenCaptureListenerCreateSyncCaptureListener);
        ScreenCaptureInternal.ScreenshotHardwareBuffer buffer = synchronousScreenCaptureListenerCreateSyncCaptureListener.getBuffer();
        if (buffer != null) {
            return buffer.asBitmap();
        }
        return null;
    }

    @Override // com.android.systemui.screenshot.ImageCapture
    public Object captureTask(int i, Continuation continuation) {
        return captureTask$suspendImpl(this, i, continuation);
    }
}
