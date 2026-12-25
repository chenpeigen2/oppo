package com.android.systemui.screencapture.common.data.repository;

import android.content.pm.PackageManager;
import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureLabelRepositoryImpl implements ScreenCaptureLabelRepository {
    private final CoroutineContext bgContext;
    private final PackageManager packageManager;

    public ScreenCaptureLabelRepositoryImpl(CoroutineContext coroutineContext, PackageManager packageManager) {
        this.bgContext = coroutineContext;
        this.packageManager = packageManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepository
    /* renamed from: loadLabel-BWLJW6A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo6578loadLabelBWLJW6A(android.content.ComponentName r11, int r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1
            if (r0 == 0) goto L13
            r0 = r14
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1 r0 = (com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1 r0 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r10 = r0.L$0
            android.content.ComponentName r10 = (android.content.ComponentName) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto L56
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L34:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.coroutines.CoroutineContext r14 = r10.bgContext
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$2 r4 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$2
            r9 = 0
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r10
            r0.I$0 = r7
            r0.Z$0 = r8
            r0.label = r3
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r4, r0)
            if (r14 != r1) goto L56
            return r1
        L56:
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r10 = r14.m10820unboximpl()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl.mo6578loadLabelBWLJW6A(android.content.ComponentName, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
