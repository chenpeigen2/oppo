package com.android.systemui.mediaprojection;

import android.media.projection.IMediaProjectionManager;
import android.os.RemoteException;
import android.util.Log;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaProjectionMetricsLogger {
    public static final Companion Companion = new Companion();
    public static final String TAG = "MediaProjectionMetricsLogger";
    private final IMediaProjectionManager service;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaProjectionMetricsLogger(IMediaProjectionManager iMediaProjectionManager) {
        this.service = iMediaProjectionManager;
    }

    public final void notifyAppSelectorDisplayed(int i) {
        try {
            this.service.notifyAppSelectorDisplayed(i);
        } catch (RemoteException e) {
            Log.e(TAG, "Error notifying server of app selector displayed", e);
        }
    }

    public final void notifyPermissionRequestDisplayed(int i) {
        try {
            this.service.notifyPermissionRequestDisplayed(i);
        } catch (RemoteException e) {
            Log.e(TAG, "Error notifying server of projection displayed", e);
        }
    }

    public final void notifyProjectionInitiated(int i, SessionCreationSource sessionCreationSource) {
        try {
            IMediaProjectionManager iMediaProjectionManager = this.service;
            int iOrdinal = sessionCreationSource.ordinal();
            int i2 = 1;
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    i2 = 2;
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i2 = 0;
                    }
                } else {
                    i2 = 3;
                }
            }
            iMediaProjectionManager.notifyPermissionRequestInitiated(i, i2);
        } catch (RemoteException e) {
            Log.e(TAG, "Error notifying server of projection initiated", e);
        }
    }

    public final void notifyProjectionRequestCancelled(int i) {
        try {
            this.service.notifyPermissionRequestCancelled(i);
        } catch (RemoteException e) {
            Log.e(TAG, "Error notifying server of projection cancelled", e);
        }
    }
}
