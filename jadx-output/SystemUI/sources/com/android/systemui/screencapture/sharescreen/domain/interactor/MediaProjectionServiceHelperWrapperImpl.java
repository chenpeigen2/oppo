package com.android.systemui.screencapture.sharescreen.domain.interactor;

import android.media.projection.IMediaProjection;
import com.android.systemui.mediaprojection.MediaProjectionServiceHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionServiceHelperWrapperImpl implements MediaProjectionServiceHelperWrapper {
    @Override // com.android.systemui.screencapture.sharescreen.domain.interactor.MediaProjectionServiceHelperWrapper
    public IMediaProjection createOrReuseProjection(int i, String str, boolean z, int i2, int i3) {
        return MediaProjectionServiceHelper.Companion.createOrReuseProjection(i, str, z, i2, i3);
    }

    @Override // com.android.systemui.screencapture.sharescreen.domain.interactor.MediaProjectionServiceHelperWrapper
    public void setReviewedConsentIfNeeded(int i, boolean z, IMediaProjection iMediaProjection) {
        MediaProjectionServiceHelper.Companion.setReviewedConsentIfNeeded(i, z, iMediaProjection);
    }
}
