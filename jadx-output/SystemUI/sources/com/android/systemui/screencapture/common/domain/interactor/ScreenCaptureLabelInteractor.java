package com.android.systemui.screencapture.common.domain.interactor;

import com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureLabelInteractor {
    private final ScreenCaptureLabelRepository repository;

    public ScreenCaptureLabelInteractor(ScreenCaptureLabelRepository screenCaptureLabelRepository) {
        this.repository = screenCaptureLabelRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: loadLabel-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6581loadLabelgIAlus(com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1 r0 = (com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1 r0 = new com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1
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
            android.content.ComponentName r6 = r5.getComponent()
            if (r6 != 0) goto L53
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Component cannot be null"
            r4.<init>(r5)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m10817constructorimpl(r4)
            return r4
        L53:
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepository r4 = r4.repository
            android.content.ComponentName r6 = r5.getComponent()
            int r2 = r5.getUserId()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.mo6578loadLabelBWLJW6A(r6, r2, r3, r0)
            if (r4 != r1) goto L6c
            return r1
        L6c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor.m6581loadLabelgIAlus(com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
