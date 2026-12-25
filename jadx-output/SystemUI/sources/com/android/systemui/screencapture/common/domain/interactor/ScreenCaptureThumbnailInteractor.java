package com.android.systemui.screencapture.common.domain.interactor;

import com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepository;
import com.android.systemui.screenshot.ImageCapture;
import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureThumbnailInteractor {
    private final CoroutineContext bgContext;
    private final ImageCapture imageCapture;
    private final ScreenCaptureThumbnailRepository repository;

    public ScreenCaptureThumbnailInteractor(CoroutineContext coroutineContext, ScreenCaptureThumbnailRepository screenCaptureThumbnailRepository, ImageCapture imageCapture) {
        this.bgContext = coroutineContext;
        this.repository = screenCaptureThumbnailRepository;
        this.imageCapture = imageCapture;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: loadThumbnail-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6582loadThumbnailgIAlus(com.android.systemui.screencapture.common.domain.model.ScreenCaptureDisplay r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$2
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$2 r0 = (com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$2 r0 = new com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$2
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r5 = r0.L$0
            com.android.systemui.screencapture.common.domain.model.ScreenCaptureDisplay r5 = (com.android.systemui.screencapture.common.domain.model.ScreenCaptureDisplay) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.coroutines.CoroutineContext r7 = r5.bgContext
            com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$3 r2 = new com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$3
            r2.<init>(r5, r6, r3)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r5 = r7.m10820unboximpl()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor.m6582loadThumbnailgIAlus(com.android.systemui.screencapture.common.domain.model.ScreenCaptureDisplay, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: loadThumbnail-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6583loadThumbnailgIAlus(com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$1 r0 = (com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$1 r0 = new com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor$loadThumbnail$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$0
            com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask r4 = (com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask) r4
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r4 = r6.m10820unboximpl()
            return r4
        L33:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepository r4 = r4.repository
            int r6 = r5.getTaskId()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.mo6579loadThumbnailgIAlus(r6, r0)
            if (r4 != r1) goto L52
            return r1
        L52:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureThumbnailInteractor.m6583loadThumbnailgIAlus(com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
