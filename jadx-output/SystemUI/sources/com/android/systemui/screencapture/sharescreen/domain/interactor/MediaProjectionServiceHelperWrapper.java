package com.android.systemui.screencapture.sharescreen.domain.interactor;

import android.media.projection.IMediaProjection;
import android.media.projection.ReviewGrantedConsentResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaProjectionServiceHelperWrapper {
    IMediaProjection createOrReuseProjection(int i, String str, boolean z, int i2, int i3);

    void setReviewedConsentIfNeeded(@ReviewGrantedConsentResult int i, boolean z, IMediaProjection iMediaProjection);
}
