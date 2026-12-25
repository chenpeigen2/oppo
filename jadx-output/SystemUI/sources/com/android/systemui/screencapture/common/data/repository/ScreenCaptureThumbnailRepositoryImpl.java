package com.android.systemui.screencapture.common.data.repository;

import android.graphics.Bitmap;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureThumbnailRepositoryImpl implements ScreenCaptureThumbnailRepository {
    private final ActivityManagerWrapper activityManager;
    private final CoroutineContext bgContext;

    public ScreenCaptureThumbnailRepositoryImpl(CoroutineContext coroutineContext, ActivityManagerWrapper activityManagerWrapper) {
        this.bgContext = coroutineContext;
        this.activityManager = activityManagerWrapper;
    }

    public static final Bitmap access$getLatestThumbnail(ScreenCaptureThumbnailRepositoryImpl screenCaptureThumbnailRepositoryImpl, int i) {
        screenCaptureThumbnailRepositoryImpl.activityManager.getClass();
        Bitmap thumbnail = ActivityManagerWrapper.takeTaskThumbnail(i).getThumbnail();
        if (thumbnail != null) {
            return thumbnail;
        }
        screenCaptureThumbnailRepositoryImpl.activityManager.getClass();
        return ActivityManagerWrapper.getTaskThumbnail(i).getThumbnail();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepository
    /* renamed from: loadThumbnail-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo6579loadThumbnailgIAlus(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1 r0 = (com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1 r0 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L45
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.coroutines.CoroutineContext r7 = r5.bgContext
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2 r2 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2
            r2.<init>(r5, r6, r3)
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r5 = r7.m10820unboximpl()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl.mo6579loadThumbnailgIAlus(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
