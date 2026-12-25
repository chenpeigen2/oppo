package com.android.systemui.mediaprojection;

import android.media.projection.IMediaProjection;
import android.media.projection.IMediaProjectionManager;
import android.media.projection.ReviewGrantedConsentResult;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import android.window.WindowContainerToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaProjectionServiceHelper {
    private static final String TAG = "MediaProjectionServiceHelper";
    public static final Companion Companion = new Companion();
    public static final IMediaProjectionManager service = IMediaProjectionManager.Stub.asInterface(ServiceManager.getService("media_projection"));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final IMediaProjection createOrReuseProjection(int i, String str, boolean z, int i2, int i3) {
            IMediaProjection projection = z ? MediaProjectionServiceHelper.service.getProjection(i, str) : null;
            return projection == null ? MediaProjectionServiceHelper.service.createProjection(i, str, i3, false, i2) : projection;
        }

        public final boolean hasProjectionPermission(int i, String str) {
            return MediaProjectionServiceHelper.service.hasProjectionPermission(i, str);
        }

        public final void setReviewedConsentIfNeeded(@ReviewGrantedConsentResult int i, boolean z, IMediaProjection iMediaProjection) {
            if (!z || i == -1) {
                return;
            }
            try {
                MediaProjectionServiceHelper.service.setUserReviewGrantedConsentResult(i, iMediaProjection);
            } catch (RemoteException e) {
                Log.e(MediaProjectionServiceHelper.TAG, "Unable to set required consent result for token re-use", e);
            }
        }
    }

    public static final IMediaProjection createOrReuseProjection(int i, String str, boolean z, int i2, int i3) {
        return Companion.createOrReuseProjection(i, str, z, i2, i3);
    }

    public static final boolean hasProjectionPermission(int i, String str) {
        return Companion.hasProjectionPermission(i, str);
    }

    public static final void setReviewedConsentIfNeeded(@ReviewGrantedConsentResult int i, boolean z, IMediaProjection iMediaProjection) {
        Companion.setReviewedConsentIfNeeded(i, z, iMediaProjection);
    }

    public final boolean updateTaskRecordingSession(WindowContainerToken windowContainerToken) {
        return true;
    }
}
