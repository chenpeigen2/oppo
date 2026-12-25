package com.android.systemui.camera;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class CameraIntents {
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_INSECURE_CAMERA_INTENT_ACTION = "android.media.action.STILL_IMAGE_CAMERA";
    private static final String DEFAULT_SECURE_CAMERA_INTENT_ACTION = "android.media.action.STILL_IMAGE_CAMERA_SECURE";
    public static final String EXTRA_LAUNCH_SOURCE = "com.android.systemui.camera_launch_source";
    public static final String TAG = "CameraIntents";
    private static final String VIDEO_CAMERA_INTENT_ACTION = "android.media.action.VIDEO_CAMERA";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getDEFAULT_INSECURE_CAMERA_INTENT_ACTION() {
            return CameraIntents.DEFAULT_INSECURE_CAMERA_INTENT_ACTION;
        }

        public final String getDEFAULT_SECURE_CAMERA_INTENT_ACTION() {
            return CameraIntents.DEFAULT_SECURE_CAMERA_INTENT_ACTION;
        }

        public final Intent getInsecureCameraIntent(Context context, int i) {
            Intent intent = new Intent(getDEFAULT_INSECURE_CAMERA_INTENT_ACTION());
            String overrideCameraPackage = getOverrideCameraPackage(context, i);
            if (overrideCameraPackage != null) {
                intent.setPackage(overrideCameraPackage);
            }
            return intent;
        }

        public final String getOverrideCameraPackage(Context context, int i) {
            String installedCameraPkgName = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().getInstalledCameraPkgName(context);
            if (installedCameraPkgName == null || TextUtils.isEmpty(installedCameraPkgName)) {
                return null;
            }
            return installedCameraPkgName;
        }

        public final Intent getSecureCameraIntent(Context context, int i) {
            Intent intent = new Intent(getDEFAULT_SECURE_CAMERA_INTENT_ACTION());
            String overrideCameraPackage = getOverrideCameraPackage(context, i);
            if (overrideCameraPackage != null) {
                intent.setPackage(overrideCameraPackage);
            }
            return intent.addFlags(8388608);
        }

        public final Intent getVideoCameraIntent(int i) {
            return new Intent(CameraIntents.VIDEO_CAMERA_INTENT_ACTION);
        }

        public final boolean isInsecureCameraIntent(Intent intent) {
            String action;
            if (intent == null || (action = intent.getAction()) == null) {
                return false;
            }
            return action.equals(getDEFAULT_INSECURE_CAMERA_INTENT_ACTION());
        }

        public final boolean isSecureCameraIntent(Intent intent) {
            String action;
            if (intent == null || (action = intent.getAction()) == null) {
                return false;
            }
            return action.equals(getDEFAULT_SECURE_CAMERA_INTENT_ACTION());
        }
    }

    public static final Intent getInsecureCameraIntent(Context context, int i) {
        return Companion.getInsecureCameraIntent(context, i);
    }

    public static final String getOverrideCameraPackage(Context context, int i) {
        return Companion.getOverrideCameraPackage(context, i);
    }

    public static final Intent getSecureCameraIntent(Context context, int i) {
        return Companion.getSecureCameraIntent(context, i);
    }

    public static final Intent getVideoCameraIntent(int i) {
        return Companion.getVideoCameraIntent(i);
    }

    public static final boolean isInsecureCameraIntent(Intent intent) {
        return Companion.isInsecureCameraIntent(intent);
    }

    public static final boolean isSecureCameraIntent(Intent intent) {
        return Companion.isSecureCameraIntent(intent);
    }
}
