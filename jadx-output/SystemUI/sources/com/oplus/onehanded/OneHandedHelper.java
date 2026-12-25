package com.oplus.onehanded;

import android.graphics.Rect;
import android.os.Handler;
import android.util.Log;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.WindowManager;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.onehanded.OneHanded;
import com.android.wm.shell.onehanded.OneHandedController;
import com.oplus.onehanded.utils.OneHandedLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OneHandedHelper {
    private static final String TAG = "com.oplus.onehanded.OneHandedHelper";
    private static OneHandedHelper mInstance;
    private ShellExecutor mMainExecutor;
    private Handler mMainHandler;
    private WindowManager mWindowManager = null;
    private OneHandedController mOneHandedController = null;
    private OneHanded mOneHanded = null;

    private OneHandedHelper() {
    }

    public static synchronized OneHandedHelper getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new OneHandedHelper();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mInstance;
    }

    public void controlOneHandedMode(int i, String str) {
        boolean zIsOneHandedEnabled = this.mOneHanded.isOneHandedEnabled();
        String str2 = TAG;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "controlOneHandedMode cmd=", ",packageName=", str, ",isEnabled=");
        sbM.append(zIsOneHandedEnabled);
        OneHandedLogUtil.debugD(str2, sbM.toString());
        if (!zIsOneHandedEnabled) {
            Log.w(str2, "controlOneHandedMode  no enable,cmd=" + i + ",packageName=" + str);
            return;
        }
        if (i == 1) {
            Slog.d(str2, "controlOneHandedMode startOneHanded");
            this.mOneHanded.startOneHanded();
        } else if (i == 2) {
            Slog.d(str2, "controlOneHandedMode stopOneHanded");
            this.mOneHanded.stopOneHanded();
        }
    }

    public int getOneHandedOffsetY() {
        return Math.round(this.mWindowManager.getCurrentWindowMetrics().getBounds().height() * 0.5f);
    }

    public int getTutorialAreaHeight(Rect rect) {
        return Math.round(rect.height() * 0.5f);
    }

    public void init(OneHandedController oneHandedController, ShellExecutor shellExecutor, Handler handler, WindowManager windowManager) {
        this.mWindowManager = windowManager;
        this.mOneHandedController = oneHandedController;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mOneHanded = oneHandedController.asOneHanded();
    }

    public boolean isInOneHanded() {
        OneHandedController oneHandedController = this.mOneHandedController;
        if (oneHandedController != null) {
            return oneHandedController.isInOneHanded();
        }
        return false;
    }

    public boolean isWallpaperSurface(SurfaceControl surfaceControl) {
        StringBuilder sb = new StringBuilder("");
        sb.append(surfaceControl);
        return sb.toString().contains("OneHanded:0:1");
    }
}
