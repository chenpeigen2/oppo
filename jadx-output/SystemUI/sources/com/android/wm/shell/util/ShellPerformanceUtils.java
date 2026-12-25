package com.android.wm.shell.util;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ServiceManager;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ShellPerformanceUtils {
    private static final int OPLUS_CODE_ANIMATION = 21020;
    private static final int SF_SHORT_DURATION = 400;
    private static final String TAG = "WindowManagerShell";

    public static void notifySfAnimating(int i) {
        IBinder service = ServiceManager.getService("SurfaceFlinger");
        if (service == null) {
            Log.w(TAG, "notifySfAnimating not found surfaceflinger", new Exception());
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
        try {
            try {
                if (i < 0) {
                    parcelObtain.writeInt(400);
                } else {
                    parcelObtain.writeInt(i);
                }
                service.transact(OPLUS_CODE_ANIMATION, parcelObtain, null, 1);
                parcelObtain.recycle();
            } catch (Exception e) {
                Log.e(TAG, "Exception notifySfAnimating", e);
                parcelObtain.recycle();
            }
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }
}
