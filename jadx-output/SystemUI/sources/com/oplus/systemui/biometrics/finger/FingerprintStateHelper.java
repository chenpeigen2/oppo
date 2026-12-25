package com.oplus.systemui.biometrics.finger;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.utils.Util;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FingerprintStateHelper {
    public static final Companion Companion = new Companion();
    private static final String OPLUS_WALLET_PACKAGE_NAME = "com.finshell.wallet";
    private static final String TAG = "FingerprintStateHelper";
    private static volatile FingerprintStateHelper instance;
    private final Context context;
    public boolean isLockLater;
    public boolean isPendingLock;
    public boolean shouldRealseFingerprint;
    private String topActivityNameWhenOccluded = "";
    private String topPkgName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FingerprintStateHelper getInstance(Context context) {
            FingerprintStateHelper fingerprintStateHelper;
            FingerprintStateHelper fingerprintStateHelper2 = FingerprintStateHelper.instance;
            if (fingerprintStateHelper2 != null) {
                return fingerprintStateHelper2;
            }
            synchronized (FingerprintStateHelper.class) {
                fingerprintStateHelper = FingerprintStateHelper.instance;
                if (fingerprintStateHelper == null) {
                    fingerprintStateHelper = new FingerprintStateHelper(context);
                    FingerprintStateHelper.instance = fingerprintStateHelper;
                }
            }
            return fingerprintStateHelper;
        }
    }

    public FingerprintStateHelper(Context context) {
        this.context = context;
    }

    public final String getTopActivityNameWhenOccluded() {
        return this.topActivityNameWhenOccluded;
    }

    public final boolean isAppForground(String str) {
        return TextUtils.equals(str, this.topPkgName);
    }

    public final void setKeyguardOccluded(boolean z) {
        String installedCameraPkgName;
        if (z) {
            this.topActivityNameWhenOccluded = AppInfoUtil.getTopActivityComponentName();
        } else {
            this.topActivityNameWhenOccluded = "";
        }
        if (z) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportCameraFpShutter()) {
                ActivityManager.RunningTaskInfo topPackageTaskInfo = KeyguardUtils.Companion.getTopPackageTaskInfo(this.context);
                if (topPackageTaskInfo != null) {
                    ComponentName componentName = topPackageTaskInfo.topActivity;
                    this.topPkgName = componentName != null ? componentName.getPackageName() : null;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("setKeyguardOccluded Occluded pkg", this.topPkgName, "FingerprintStateHelper-->", "SystemUi--Keyguard");
                    }
                    if (KeyguardFeatureOption.isSupportCameraFpShutter() && (installedCameraPkgName = Util.getInstalledCameraPkgName(this.context)) != null && TextUtils.equals(installedCameraPkgName, this.topPkgName)) {
                        this.shouldRealseFingerprint = true;
                        return;
                    } else if (TextUtils.equals(OPLUS_WALLET_PACKAGE_NAME, this.topPkgName)) {
                        this.shouldRealseFingerprint = true;
                        return;
                    }
                } else {
                    this.topPkgName = null;
                }
            }
        }
        this.shouldRealseFingerprint = false;
    }

    public final void setLockLater(boolean z) {
        this.isLockLater = z;
    }

    public final void setPendingLock(boolean z) {
        this.isPendingLock = z;
    }
}
