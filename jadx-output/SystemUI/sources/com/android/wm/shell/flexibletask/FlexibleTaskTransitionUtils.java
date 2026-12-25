package com.android.wm.shell.flexibletask;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemProperties;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.OplusFlexibleRotationHelper;
import com.oplus.transition.FlexibleTransitionUtils;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.SharedReflectionHelper;
import com.oplus.view.OplusSmoothRoundedManager;
import com.oplus.wrapper.view.SurfaceControl;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Field;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FlexibleTaskTransitionUtils {
    public static final int FLAG_TRANSITION_FLEXIBLE_FULL_SCREEN_CHANGE = 536870912;
    public static final int FLAG_TRANSITION_FLEXIBLE_LAND_APP_ROTATION = 1073741824;
    public static final String FLEXIBLE_ACTIVITY_ADJUST_ANIMATION = "flexible_activity_adjust_animation";
    public static final String FLEXIBLE_ACTIVITY_PARENT_ID = "flexible_activity_parent_id";
    public static final String FLEXIBLE_CLONETASK_NOT_MATCH_REMOTE = "flexible_cloneTask_not_match_remote";
    public static final String FLEXIBLE_ENTER_PIP = "flexible_enter_pip";
    public static final int FLEXIBLE_SEAMLESS_ROTATION_ANIM_V1 = 1;
    public static final int FLEXIBLE_SEAMLESS_ROTATION_ANIM_V2 = 2;
    public static final int FLEXIBLE_SEAMLESS_ROTATION_UNSPECIFIED = 0;
    public static final String FLEXIBLE_TASK_AFTER_ROTATE_SCALE = "flexible_task_after_rotate_scale";
    public static final String FLEXIBLE_TASK_BEEN_EXCHANGE = "flexible_task_been_exchanging";
    public static final String FLEXIBLE_TASK_CHANGED = "flexible_task_changed";
    private static final String FLEXIBLE_TASK_CHANGE_ANIM_START_CORNER_RADIUS = "flexible_task_change_anim_start_corner_radius";
    private static final String FLEXIBLE_TASK_CORNER_RADIUS = "flexible_task_corner_radius";
    public static final String FLEXIBLE_TASK_CORNER_TO_DEFAULT = "flexible_task_corner_to_default";
    public static final String FLEXIBLE_TASK_CORNER_TO_DEFAULT_START_SCALE = "flexible_task_full_to_default_startScale";
    public static final String FLEXIBLE_TASK_CROP_PREFER_RIGHT = "flexible_task_crop_prefer_right";
    public static final String FLEXIBLE_TASK_DEFAULTANIMATION = "flexible_task_animation";
    public static final String FLEXIBLE_TASK_EMBEDDED_BOUNDS = "flexible_task_embedded_bounds";
    public static final String FLEXIBLE_TASK_EXCHANGE_LOCK_ROTATION = "flexible_task_exchange_lock_rotation";
    public static final int FLEXIBLE_TASK_EXIT_CLOSE = 3;
    public static final int FLEXIBLE_TASK_EXIT_FULLSCREEN = 2;
    public static final String FLEXIBLE_TASK_EXIT_REASON = "flexible_task_exit_reason";
    public static final String FLEXIBLE_TASK_EXIT_SPEED = "flexible_task_exit_speed";
    public static final String FLEXIBLE_TASK_FIX_ROTATION_PARENT_BOUNDS = "flexible_task_fix_rotation_parent_bounds";
    public static final String FLEXIBLE_TASK_FIX_ROTATION_SCENE = "flexible_task_fix_rotation_scene";
    public static final String FLEXIBLE_TASK_FIX_ROTATION_TO_MINI_STATE = "flexible_task_fix_rotation_to_mini_state";
    public static final String FLEXIBLE_TASK_FULL_TO_DEFAULT_ANIM = "flexible_task_full_to_default_anim";
    public static final String FLEXIBLE_TASK_LAYER_Z = "flexible_task_layer_z";
    public static final String FLEXIBLE_TASK_MAXIMIAED = "flexible_task_maximized";
    public static final String FLEXIBLE_TASK_PEN_GESTURE_HIDDEN_ALPHA = "flexible_task_pen_gesture_hidden_alpha";
    public static final String FLEXIBLE_TASK_SCALE = "flexible_task_scale";
    public static final String FLEXIBLE_TASK_SCALE_2_FULLSCREEN_SCALEX = "flexible_task_scale_2_fullscreen_scaleX";
    public static final String FLEXIBLE_TASK_SCALE_ICON_SIZE = "flexible_task_scale_icon_size";
    public static final String FLEXIBLE_TASK_SCALE_ICON_SURFACE = "flexible_task_scale_icon_surface";
    public static final String FLEXIBLE_TASK_SCENARIO = "flexible_task_scenario";
    private static final String FLEXIBLE_TASK_SHADOW_RADIUS = "flexible_task_Shadow_Radius";
    public static final String FLEXIBLE_TASK_SKIP_SNAPSHOT = "flexible_task_skip_snapshot";
    public static final String FLEXIBLE_TASK_SUPPORT_MAX_WIN_NUM = "flexible_task_support_max_win_num";
    public static final String FLEXIBLE_TASK_TRANSITION_START_BOUNDS = "flexible_task_transition_start_rotation_bounds";
    public static final String FLEXIBLE_TASK_TRANSITION_START_CORNERRADIUS = "flexible_task_transition_start_rotation_cornerRadius";
    public static final String FLEXIBLE_TASK_TRANSITION_START_PARAMS = "flexible_task_transition_start_rotation_params";
    public static final String FLEXIBLE_TASK_TRANSITION_START_SCALE = "flexible_task_transition_start_rotation_scale";
    public static final String FLEXIBLE_TASK_USE_CROP = "flexible_task_use_crop";
    public static final String KEY_FLEXIBLE_ACTIVITY_TRANSITION = "flexible_activity_transition";
    public static final String METHOD_GET_FINISH_TRANSITION_HANDLER_TYPE = "getFinishTransitionHandlerType";
    public static final String METHOD_GET_FLEXIBLE_SEAMLESS_ROTATION_ANIM = "getFlexibleSeamlessRotationAnim";
    public static final String METHOD_SET_FINISH_TRANSITION_HANDLER_TYPE = "setFinishTransitionHandlerType";
    public static final String PIP_ENTER_FLEXIBLE = "pip_enter_flexible";
    public static final String PIP_EXPAND_PARENT_IN_FLOAT = "pip_expand_parent_in_float";
    public static final int RECENT_WITH_FLEXIBLE_ROTATION_MIXED_HANDLER_TYPE = 1;
    public static final int REMOTE_WITH_FLEXIBLE_ROTATION_MIXED_HANDLER_TYPE = 2;
    public static final int SINGLE_FLEXIBLE_FREEFORM = 1;
    public static final String SYSUI_DEBUG_NAME = "SysUILaunch";
    public static final String SYSUI_PLUGIN_DEBUG_NAME = "SysUIPluginLaunch";
    private static final String TAG = "FlexibleTaskTransitionUtils";
    public static final int DEBUG_FLEXIBLE_TASK_CONER_TYPE = SystemProperties.getInt("persist.debug.flexiblewindow.corner_type", OplusSmoothRoundedManager.getG2CornerType());
    public static final String DEBUG_FLEXIBLE_TASK_CONER_WEIGHT = SystemProperties.get("persist.debug.flexiblewindow.corner_weight", "2.05");
    private static Field mFlexibleTaskBundleField = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface OplusFlexibleTransitionHandlerType {
    }

    public static boolean adjustLeashForCloneActivity(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_ACTIVITY_ADJUST_ANIMATION);
    }

    public static void computePreferLeftTopCoverCropSize(int i, int i2, int i3, int i4, @NonNull int[] iArr) {
        int iMax;
        int iMax2;
        if (iArr.length < 2) {
            Path$$ExternalSyntheticBUOutline0.m("outWh must hold at least 2 ints");
            return;
        }
        if (i <= 0 || i2 <= 0 || i3 <= 0 || i4 <= 0) {
            iArr[0] = Math.max(1, i);
            iArr[1] = Math.max(1, i2);
            return;
        }
        float f = i;
        float f2 = i2;
        float f3 = i3 / i4;
        if (f / f2 > f3) {
            iMax2 = Math.max(1, Math.round(f2 * f3));
            iMax = i2;
        } else {
            iMax = Math.max(1, Math.round(f / f3));
            iMax2 = i;
        }
        iArr[0] = Math.min(iMax2, i);
        iArr[1] = Math.min(iMax, i2);
    }

    public static boolean flexibleFullScreenChange(TransitionInfo transitionInfo) {
        if (transitionInfo == null || transitionInfo.getType() != 6) {
            return false;
        }
        return ((transitionInfo.getFlags() & 536870912) == 0 && (transitionInfo.getFlags() & 1073741824) == 0) ? false : true;
    }

    public static Bundle getChangeTaskInfoExtraBundle(TransitionInfo.Change change) throws NoSuchFieldException {
        if (change == null) {
            return null;
        }
        try {
            Field declaredField = change.getClass().getDeclaredField("mOplusExtraBundle");
            declaredField.setAccessible(true);
            return (Bundle) declaredField.get(change);
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getChangeTaskInfoExtraBundle e:", TAG, e);
            return null;
        }
    }

    public static int getCloneTaskNotMatchRemote(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt(FLEXIBLE_CLONETASK_NOT_MATCH_REMOTE);
        }
        return -1;
    }

    public static float getFlexibleDefaultWeight() {
        if (DEBUG_FLEXIBLE_TASK_CONER_TYPE != OplusSmoothRoundedManager.getG2CornerType()) {
            return OplusSmoothRoundedManager.getDefaultWeight();
        }
        try {
            return Float.parseFloat(DEBUG_FLEXIBLE_TASK_CONER_WEIGHT);
        } catch (NumberFormatException unused) {
            return 3.0f;
        }
    }

    public static int getFlexibleSeamlessRotationAnim(TransitionInfo transitionInfo) {
        Integer num;
        if (transitionInfo == null || (num = (Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, METHOD_GET_FLEXIBLE_SEAMLESS_ROTATION_ANIM, null, new Object[0])) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static float getFlexibleTaskAfterRotatedScale(Bundle bundle) {
        if (bundle != null) {
            return bundle.getFloat(FLEXIBLE_TASK_AFTER_ROTATE_SCALE);
        }
        return 1.0f;
    }

    public static Bundle getFlexibleTaskBundleFromChange(TransitionInfo.Change change) {
        if (change == null) {
            return null;
        }
        if (mFlexibleTaskBundleField == null) {
            try {
                Field declaredField = change.getClass().getDeclaredField(SharedReflectionHelper.FIELD_FLEXIBLE_TASK_BUNDLE);
                declaredField.setAccessible(true);
                mFlexibleTaskBundleField = declaredField;
            } catch (Exception e) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getFlexibleTaskBundleFromChange e: ", TAG, e);
            }
        }
        Field field = mFlexibleTaskBundleField;
        if (field != null) {
            try {
                return (Bundle) field.get(change);
            } catch (Exception e2) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getFlexibleTaskBundleFromChange e: ", TAG, e2);
            }
        }
        return null;
    }

    public static float getFlexibleTaskCornerRadius(Bundle bundle) {
        if (bundle != null) {
            return bundle.getFloat(FLEXIBLE_TASK_CORNER_RADIUS);
        }
        return 1.0f;
    }

    public static Rect getFlexibleTaskEmbeddedBounds(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (Rect) bundle.getParcelable(FLEXIBLE_TASK_EMBEDDED_BOUNDS, Rect.class);
    }

    public static Rect getFlexibleTaskExchangeSnapShotRect(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (Rect) bundle.getParcelable("flexible_task_exchange_snapshot_rect", Rect.class);
    }

    public static int getFlexibleTaskExitReason(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt(FLEXIBLE_TASK_EXIT_REASON);
        }
        return -1;
    }

    public static float getFlexibleTaskExitSpeed(Bundle bundle) {
        if (bundle != null) {
            return bundle.getFloat(FLEXIBLE_TASK_EXIT_SPEED);
        }
        return 0.0f;
    }

    public static Rect getFlexibleTaskFixRotationParentBounds(Bundle bundle) {
        return bundle != null ? (Rect) bundle.getParcelable(FLEXIBLE_TASK_FIX_ROTATION_PARENT_BOUNDS, Rect.class) : new Rect();
    }

    public static int getFlexibleTaskLayerZ(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt(FLEXIBLE_TASK_LAYER_Z);
        }
        return 0;
    }

    public static float getFlexibleTaskScale(Bundle bundle) {
        if (bundle != null) {
            return bundle.getFloat(FLEXIBLE_TASK_SCALE);
        }
        return 1.0f;
    }

    public static float getFlexibleTaskScale2FullscreenScaleX(Bundle bundle) {
        if (bundle != null) {
            return bundle.getFloat(FLEXIBLE_TASK_SCALE_2_FULLSCREEN_SCALEX);
        }
        return -1.0f;
    }

    public static int getFlexibleTaskScaleIconSize(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt(FLEXIBLE_TASK_SCALE_ICON_SIZE);
        }
        return 0;
    }

    public static SurfaceControl getFlexibleTaskScaleIconSurface(Bundle bundle) {
        if (bundle != null) {
            return (SurfaceControl) bundle.getParcelable(FLEXIBLE_TASK_SCALE_ICON_SURFACE, SurfaceControl.class);
        }
        return null;
    }

    public static int getFlexibleTaskShadowRadius(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt(FLEXIBLE_TASK_SHADOW_RADIUS);
        }
        return 0;
    }

    public static float getFlexibleTaskStartCornerRadius(Bundle bundle) {
        if (bundle != null) {
            return bundle.getFloat(FLEXIBLE_TASK_CHANGE_ANIM_START_CORNER_RADIUS);
        }
        return 0.0f;
    }

    public static float getFlexibleTaskStartScale(Bundle bundle) {
        if (bundle != null) {
            return bundle.getFloat(FLEXIBLE_TASK_CORNER_TO_DEFAULT_START_SCALE);
        }
        return 1.0f;
    }

    public static boolean hasFlexibleInSeamlessDisplayChangeTransition(TransitionInfo transitionInfo) {
        if (isSupportFlexibleSeamlessTransition(transitionInfo) && transitionInfo != null && transitionInfo.getType() == 6) {
            boolean z = false;
            boolean z2 = false;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change != null && change.getMode() == 6) {
                    if (change.hasFlags(32) && change.getRotationAnimation() == 3) {
                        z = true;
                    } else if (change.getTaskInfo() != null && change.getTaskInfo().isVisibleRequested && isFlexibleTask(getFlexibleTaskBundleFromChange(change))) {
                        z2 = true;
                    }
                }
            }
            if (z && z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasRootLeashParentHasScale(TransitionInfo transitionInfo) {
        Boolean bool = (Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_NAME_TRANSITION_EXTENDED_INFO_HAS_FLAG, new Class[]{Integer.TYPE}, Integer.valueOf(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE));
        return bool != null && bool.booleanValue();
    }

    public static boolean isCancelFixedRotationTransition(TransitionInfo transitionInfo) {
        Boolean bool = (Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_NAME_TRANSITION_EXTENDED_INFO_HAS_FLAG, new Class[]{Integer.TYPE}, Integer.valueOf(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION));
        return bool != null && bool.booleanValue();
    }

    public static boolean isChangeModeFlexibleTaskChange(TransitionInfo.Change change) {
        return change != null && change.getMode() == 6 && isFlexibleTaskChange(change);
    }

    public static boolean isDisplayRotationToTiling(TransitionInfo transitionInfo) {
        Boolean bool = (Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_NAME_TRANSITION_EXTENDED_INFO_HAS_FLAG, new Class[]{Integer.TYPE}, 8192);
        return bool != null && bool.booleanValue();
    }

    public static boolean isFlexibleEnterPip(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_ENTER_PIP);
    }

    public static boolean isFlexibleExChangeTransition(TransitionInfo transitionInfo) {
        return transitionInfo.getType() == 1107 || isFlexibleExChangeV2(transitionInfo);
    }

    public static boolean isFlexibleExChangeV2(TransitionInfo transitionInfo) {
        return FlexibleUtils.FLEXIBLE_EX_CHANGE_V2 && transitionInfo != null && transitionInfo.getType() == 6 && (transitionInfo.getFlags() & 268435456) != 0;
    }

    public static boolean isFlexibleFixRotationCanEndToMiniState(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean(FLEXIBLE_TASK_FIX_ROTATION_TO_MINI_STATE, false);
    }

    public static boolean isFlexibleFixRotationScene(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_FIX_ROTATION_SCENE, false);
    }

    public static boolean isFlexibleTask(Bundle bundle) {
        return (bundle != null ? bundle.getInt(FLEXIBLE_TASK_SCENARIO) : 0) != 0;
    }

    public static boolean isFlexibleTaskBeenExChanging(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_BEEN_EXCHANGE);
    }

    public static boolean isFlexibleTaskChange(TransitionInfo.Change change) {
        if (change == null) {
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return taskInfo != null ? FlexibleUtils.isFlexibleTaskAndHasCaption(taskInfo) : FlexibleTransitionUtils.isFlexibleActivity(getFlexibleTaskBundleFromChange(change));
    }

    public static boolean isFlexibleTaskChanging(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_CHANGED);
    }

    public static boolean isFlexibleTaskCornerToDefaultAnim(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_CORNER_TO_DEFAULT);
    }

    public static boolean isFlexibleTaskCropPreferRight(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_CROP_PREFER_RIGHT);
    }

    public static boolean isFlexibleTaskExchangeAndLockRotation(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_EXCHANGE_LOCK_ROTATION);
    }

    public static boolean isFlexibleTaskFullToDefaultAnim(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_FULL_TO_DEFAULT_ANIM);
    }

    public static boolean isFlexibleTaskHasDefaultAnimation(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_DEFAULTANIMATION);
    }

    public static boolean isFlexibleTaskMaximized(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_MAXIMIAED);
    }

    public static boolean isFlexibleTaskNotNeedRemoteAnim(TransitionRequestInfo transitionRequestInfo) {
        if (transitionRequestInfo != null && transitionRequestInfo.getTriggerTask() != null) {
            boolean z = transitionRequestInfo.getRemoteTransition() != null && (SYSUI_PLUGIN_DEBUG_NAME.equals(transitionRequestInfo.getRemoteTransition().getDebugName()) || "SysUILaunch".equals(transitionRequestInfo.getRemoteTransition().getDebugName()));
            ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
            if (TransitionAnimationUtil.getScenario(triggerTask.getConfiguration()) == 1 && triggerTask.isVisible() && transitionRequestInfo.getType() == 1 && !z) {
                Log.d(TAG, "isFlexibleTaskNotNeedRemoteAnim true requestInfo=" + transitionRequestInfo);
                return true;
            }
        }
        return false;
    }

    public static boolean isFlexibleTaskSkipSnapshot(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_SKIP_SNAPSHOT);
    }

    public static boolean isFlexibleTaskUseCrop(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_USE_CROP);
    }

    public static boolean isForceFlexibleSeamlessTransition(TransitionInfo transitionInfo) {
        Boolean bool = (Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_NAME_TRANSITION_EXTENDED_INFO_HAS_FLAG, new Class[]{Integer.TYPE}, 4096);
        return bool != null && bool.booleanValue();
    }

    public static boolean isPenGestureHiddenAlphaLaunch(Bundle bundle) {
        return bundle != null && bundle.getBoolean(FLEXIBLE_TASK_PEN_GESTURE_HIDDEN_ALPHA);
    }

    public static boolean isPipEnterFlexible(Bundle bundle) {
        return bundle != null && bundle.getBoolean(PIP_ENTER_FLEXIBLE);
    }

    public static boolean isPipExpandParentInFloat(Bundle bundle) {
        return bundle != null && bundle.getBoolean(PIP_EXPAND_PARENT_IN_FLOAT);
    }

    public static boolean isSupportFlexibleSeamlessTransition(TransitionInfo transitionInfo) {
        Boolean bool;
        if (OplusFlexibleRotationHelper.isPhoneDevice()) {
            return true;
        }
        if (transitionInfo == null || (bool = (Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_NAME_TRANSITION_EXTENDED_INFO_HAS_FLAG, new Class[]{Integer.TYPE}, 1024)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static SurfaceControl.Transaction setSmoothCornerRadius(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f) {
        setSmoothCornerRadius(transaction, surfaceControl, f, getFlexibleDefaultWeight());
        return transaction;
    }

    public static SurfaceControl.Transaction setSmoothCornerRadius(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f, float f2) {
        SurfaceControl.Transaction.setSmoothCornerRadius(transaction, surfaceControl, f, f2, DEBUG_FLEXIBLE_TASK_CONER_TYPE);
        return transaction;
    }
}
