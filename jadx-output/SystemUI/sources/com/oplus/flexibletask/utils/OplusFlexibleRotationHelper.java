package com.oplus.flexibletask.utils;

import android.os.SystemProperties;
import android.window.TransitionInfo;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.splitscreen.observer.DisplayFoldObserver;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusFlexibleRotationHelper {
    public static final int DEBUG_CALLER_DEPTH = 10;
    public static final int DEBUG_CALLER_SIMPLE_DEPTH = 5;
    public static final int RECENT_TO_FLEXIBLE_WINDOW = 4;
    public static final int RECENT_TO_HOME = 1;
    public static final int RECENT_TO_LAST_TASK = 5;
    public static final int RECENT_TO_RECENT = 2;
    public static final int RECENT_TO_REVERSE_OPEN = 6;
    public static final int RECENT_TO_SPLIT_SCREEN = 3;
    public static final String PERSIST_ENABLE_OPLUS_FLEXIBLE_FIX_ROTATION_SEAMLESS = "persist.oplus.flexible.fix_rotation.seamless.enable";
    public static final boolean IS_ENABLE_OPLUS_FLEXIBLE_FIXROTATION_SEAMLESS = SystemProperties.getBoolean(PERSIST_ENABLE_OPLUS_FLEXIBLE_FIX_ROTATION_SEAMLESS, true);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DeviceTypeHolder {
        static final boolean IS_PHONE_DEVICE = OplusFlexibleRotationHelper.isPhoneDeviceInner();

        private DeviceTypeHolder() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes6.dex */
    public @interface OplusRecentUpToScene {
    }

    public static int getEndFixedRotationForInfo(TransitionInfo transitionInfo) {
        return ((Integer) Objects.requireNonNullElse((Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, ShellContinuousTransitionController.GET_END_FIXED_ROTATION_FOR_INFO, null, new Object[0]), -1)).intValue();
    }

    private static boolean isFlipDeviceOpenState() {
        return TransitionAnimationUtil.isFlipDevice() && !DisplayFoldObserver.getInstance().mDisplayFolded;
    }

    public static boolean isPhoneDevice() {
        return DeviceTypeHolder.IS_PHONE_DEVICE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPhoneDeviceInner() {
        OplusFeatureConfigManager oplusFeatureConfigManager = OplusFeatureConfigManager.getInstance();
        return (oplusFeatureConfigManager.hasFeature(FantasyWindowDBConstants.FEATURE_TABLET) || oplusFeatureConfigManager.hasFeature("oplus.software.fold_remap_display_disabled") || oplusFeatureConfigManager.hasFeature("oplus.hardware.type.fold")) ? false : true;
    }

    public static boolean isSupportFlexibleFixRotationSeamlessV2() {
        if (IS_ENABLE_OPLUS_FLEXIBLE_FIXROTATION_SEAMLESS) {
            return DeviceTypeHolder.IS_PHONE_DEVICE || AdaptiveSmoothShellAnimManager.getInstance().isDeviceFolded() || isFlipDeviceOpenState();
        }
        return false;
    }
}
