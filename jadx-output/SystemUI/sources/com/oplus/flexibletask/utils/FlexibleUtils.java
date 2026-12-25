package com.oplus.flexibletask.utils;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.OplusActivityTaskManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.SurfaceControl;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.SchedUtil;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.flexibletask.common.FlexibleTaskPositionInfo;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.flexiblewindow.IFlexibleTaskListener;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplus.view.IJankManager;
import com.oplus.view.JankManager;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FlexibleUtils {
    public static final int ANIMATION_TYPE_ENTER_OR_EXIT = 20105;
    private static final int ANIMATION_TYPE_ID = 20102;
    public static final int ANIMATION_TYPE_STATE_CHANGE = 20106;
    public static final int BIG_SCREEN_SMALLEST_SWDP = 600;
    private static final double DAMPING_COEFFICIENT = 0.5d;
    public static final int DEBUG_CALLER_DEPTH = 6;
    public static final String DEFAULT_TAG = "NULL";
    private static final float DIFF_DP_VALUE = 0.5f;
    private static final String FEATURE_FOLD_REMAP_DISPLAY_DISABLED = "oplus.software.fold_remap_display_disabled";
    public static final int FLEXIBLE_ANIM_TYPE_CHANGING_APP = 101;
    public static final int FLEXIBLE_ANIM_TYPE_NONE = -1;
    public static final int FLEXIBLE_DEFAULT_STATE = 1;
    public static final int FLEXIBLE_EXITED_STATE = 0;
    public static final int FLEXIBLE_FIRST_SYSTEM_EVENT = 1000;
    public static final int FLEXIBLE_FIRST_TASK_EVENT = 2000;
    public static final int FLEXIBLE_FLOAT_STATE = 4;
    public static final int FLEXIBLE_MINI_STATE = 2;
    public static final int FLEXIBLE_SUPER_MINI_STATE = 3;
    public static final int FLEXIBLE_SYSTEM_EVENT_CAST_AGAINST_INSENSIBLE = 1008;
    public static final int FLEXIBLE_SYSTEM_EVENT_FREEFORM_FLING = 1004;
    public static final int FLEXIBLE_SYSTEM_EVENT_FREEFORM_MOVING_START = 1003;
    public static final int FLEXIBLE_SYSTEM_EVENT_FREEFORM_SCALE = 1005;
    public static final int FLEXIBLE_SYSTEM_EVENT_FULL_SCREEN = 1006;
    public static final int FLEXIBLE_SYSTEM_EVENT_HIDE_MENU = 1002;
    public static final int FLEXIBLE_SYSTEM_EVENT_INSENSIBLE_AGAINST_CAST = 1007;
    public static final int FLEXIBLE_SYSTEM_EVENT_SHOW_MENU = 1001;
    public static final int FLEXIBLE_SYSTEM_EVENT_THERMAL_LEVEL_13 = 1013;
    public static final int FLEXIBLE_SYSTEM_EVENT_THERMAL_LEVEL_14 = 1014;
    public static final int FLEXIBLE_TASK_ALPHA_ADJUST_EVENT = 2005;
    public static final int FLEXIBLE_TASK_ALPHA_EVENT = 2200;
    public static final int FLEXIBLE_TASK_CHANGE_EVENT = 2004;
    public static final int FLEXIBLE_TASK_CLEAR_ALPHA_EVENT = 2204;
    public static final int FLEXIBLE_TASK_CLOSE_EVENT = 2003;
    public static final int FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT = 2017;
    public static final int FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_CLICK_EVENT = 2015;
    public static final int FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_END_EVENT = 2016;
    public static final int FLEXIBLE_TASK_FULL_EVENT = 2001;
    public static final int FLEXIBLE_TASK_HIDE_HANDLE_EVENT = 2201;
    public static final int FLEXIBLE_TASK_HIDE_SEEKBAR_EVENT = 2203;
    public static final int FLEXIBLE_TASK_LINGGUANG_TIP_HIDDEN_EVENT = 2014;
    public static final int FLEXIBLE_TASK_LINGGUANG_TIP_SHOWN_EVENT = 2013;
    public static final int FLEXIBLE_TASK_MENU_DISMISS_EVENT = 2012;
    public static final int FLEXIBLE_TASK_MENU_SHOW_EVENT = 2011;
    public static final int FLEXIBLE_TASK_MENU_TO_SPLIT_SCREEN_EVENT = 2100;
    public static final int FLEXIBLE_TASK_MINI_EVENT = 2002;
    public static final int FLEXIBLE_TASK_SHOW_HANDLE_EVENT = 2202;
    public static final String FLEXIBLE_TASK_START_FROM = "flexibleStartFrom";
    private static final String FOLD_FEATURE = "oplus.hardware.type.fold";
    public static final String FOLD_MODE = "oplus_system_folding_mode";
    public static final String FOLD_OPEN_MODE = "1";
    public static final int FULL_MENU_TO_ZOOM_ANIMATION = 1;
    private static final String KEY_EXCHANGE_SWITCH_ENABLE = "key.exchange.switch.enable";
    public static final String KEY_FLEXIBLE_FLOATPOINT = "androidx.flexible.floatPoint";
    public static final String KEY_FLEXIBLE_LIGHT_OPEN_CLOSE_BY_BACK = "key_flexible_light_open_close_by_back";
    public static final String KEY_FLEXIBLE_REAL_BOUNDS = "androidx.flexible.RealBounds";
    public static final String KEY_FLEXIBLE_TASK_ALPHA = "androidx.flexible.Alpha";
    private static final String KEY_FLEXIBLE_TASK_ANIMATING_TYPE = "key_flexible_task_animating_type";
    private static final String KEY_FLEXIBLE_TASK_IS_FULLSCREEN_BOUNDS = "key_is_fullScreen_bounds";
    public static final String KEY_FLEXIBLE_TASK_STATE = "key_flexible_task_state";
    public static final String KEY_FLEXIBLE_VISUAL_BOUNDS = "androidx.flexible.VisualBounds";
    public static final String KEY_IME_ATTACHED_TO_APP = "androidx.activity.ImeAttachedToApp";
    public static final String KEY_LAUNCH_TASK_CANVAS = "androidx.activity.IsTaskCanvas";
    public static final String KEY_LAUNCH_TASK_CAPTIONVIEW_MAXSCALE = "androidx.activity.flexibleTaskCaptionViewMaxScale";
    public static final String KEY_LAUNCH_TASK_CONTAINER = "androidx.activity.IsTaskContainer";
    public static final String KEY_LAUNCH_TASK_HAS_CAPTION = "androidx.activity.HasCaption";
    public static final String KEY_LAUNCH_TASK_SCALE = "androidx.activity.LaunchScale";
    public static final String KEY_LAUNCH_TASK_SCENARIO = "androidx.activity.LaunchScenario";
    public static final String KEY_LAUNCH_TASK_SURFACE = "androidx.activity.flexibleTaskSurface";
    public static final String KEY_LAUNCH_TASK_TO_FULLSCREEN = "flexible_launch_task_to_fullscreen";
    private static final int LATENCY_THRESHOLD_MS = 2000;
    private static final long LATENCY_THRESHOLD_NS = 2000000000;
    public static final int LAUNCH_SCENARIO_DEFAULT = 0;
    public static final int LAUNCH_SCENARIO_FLEXIBLE = 1;
    private static final int MS_TO_NS = 1000000;
    public static final String NOTIFICATION_CLICKED_TAG = "NOTIFICATION_CLICKED_";
    private static final String OPLUS_AUTO_TEST = "oplus.autotest.skipguide";
    private static final float PHONE_DISPLAY_RATIO = 1.7f;
    private static final String RO_BUILD_VERSION_SDK_INT = "ro.build.version.sdk";
    private static final String RO_OPLUS_EXP_REGION = "ro.oplus.image.system_ext.area";
    private static final String RO_PRODUCT_FIRST_API_LEVEL = "ro.product.first_api_level";
    private static final int SCENE_TYPE_GFX_FRAME = 2;
    private static final int SCENE_TYPE_LATENCY = 0;
    private static final int SKIPPED_FRAME = 6;
    private static final int START_NUMBER = 500;
    private static final String SYSTEM_AGING_TEST = "persist.sys.agingtest";
    private static final String TABLET_FEATURE = "oplus.hardware.type.tablet";
    public static final String TAG = "FlexibleUtils";
    public static final String ZOOM_SIMPLE_MODE = "setting_zoom_simple_mode";
    public static final int ZOOM_TO_CANVAS_SATE_CANVAS_TWO_BIG_DOWN = 605;
    public static final int ZOOM_TO_CANVAS_SATE_TWO_APP_MINIMIZED_BIG_DOWN = 205;
    public static final int ZOOM_TO_CANVAS_STATE_CANVAS_TWO = 600;
    public static final int ZOOM_TO_CANVAS_STATE_CANVAS_TWO_BIG_LEFT = 606;
    public static final int ZOOM_TO_CANVAS_STATE_CANVAS_TWO_BIG_RIGHT = 607;
    public static final int ZOOM_TO_CANVAS_STATE_CANVAS_TWO_BIG_UP = 604;
    public static final int ZOOM_TO_CANVAS_STATE_CANVAS_TWO_HORIZONTAL = 602;
    public static final int ZOOM_TO_CANVAS_STATE_CANVAS_TWO_LINE_HORIZONTAL = 611;
    public static final int ZOOM_TO_CANVAS_STATE_CANVAS_TWO_LINE_VERTICAL = 610;
    public static final int ZOOM_TO_CANVAS_STATE_CANVAS_TWO_VERTICAL = 601;
    public static final int ZOOM_TO_CANVAS_STATE_FULL_HORIZONTAL = 502;
    public static final int ZOOM_TO_CANVAS_STATE_FULL_NO_SUPPORT = 1;
    public static final int ZOOM_TO_CANVAS_STATE_FULL_VERTICAL = 501;
    public static final int ZOOM_TO_CANVAS_STATE_IS_CANVAS_THEE = 300;
    public static final int ZOOM_TO_CANVAS_STATE_IS_FULL_SCREEN = 500;
    public static final int ZOOM_TO_CANVAS_STATE_IS_LAUNCHER = 400;
    public static final int ZOOM_TO_CANVAS_STATE_IS_LAUNCHER_VERTICAL = 401;
    public static final int ZOOM_TO_CANVAS_STATE_MINMIZED_HORIZONTAL = 102;
    public static final int ZOOM_TO_CANVAS_STATE_MINMIZED_VERTICAL = 101;
    public static final int ZOOM_TO_CANVAS_STATE_ONE_APP_MINIMIZED = 100;
    public static final int ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED = 200;
    public static final int ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_LEFT = 206;
    public static final int ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_RIGHT = 207;
    public static final int ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_UP = 204;
    public static final int ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_HORIZONTAL = 211;
    public static final int ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_VERTICAL = 210;
    public static final int ZOOM_TO_CANVAS_STATE_ZOOM_NO_SUPPORT = 0;
    private static Object sFlexibleWindowManager;
    private static volatile Method sGetCurrentZoomToSplitStateMethod;
    private static volatile Method sGetInstanceMethod;
    private static volatile Method sGetUriForFlexibleWindowMethod;
    private static volatile Method sIsSplitScreenEnabledMethod;
    private static volatile Field sMenuHeightField;
    private static volatile Field sMenuWidthField;
    private static volatile Method sNotifyFlexibleTaskEventMethod;
    private static volatile Method sNotifyFullscreenTaskIndicatorStatusMethod;
    private static volatile Field sOplusExtraBundleField;
    private static volatile Method sRegisterFlexibleTaskListenerMethod;
    private static final int mDynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
    public static final float BOUNCE_0_TO_DAMPING_RATIO = getDampingRatioFromBounce(0.0f);
    public static final float RESPONSE_0_25_TO_STIFFNESS = getStiffnessFromResponse(0.25f);
    public static final float RESPONSE_0_20_TO_STIFFNESS = getStiffnessFromResponse(0.2f);
    public static final float RESPONSE_0_30_TO_STIFFNESS = getStiffnessFromResponse(0.3f);
    public static final float RESPONSE_0_35_TO_STIFFNESS = getStiffnessFromResponse(0.35f);
    public static final float RESPONSE_0_4_TO_STIFFNESS = getStiffnessFromResponse(0.4f);
    public static final boolean FLEXIBLE_EXCHANGE_CONTINUOUS_ANIMATION = SystemProperties.getBoolean("persist.wm.flexible.exchange_continuous_animation", false);
    public static final boolean FLEXIBLE_EX_CHANGE_V2 = SystemProperties.getBoolean("persist.wm.flexible.ex_change_v2", true);
    public static final String OPLUS_FEATURE_FLEXIBLE_EXCHANGE_ANIMATION = "oplus.software.flexible_exchange_animation";
    public static final boolean SUPPORT_FLEXIBLE_EXCHANGE_CONTINUOUS_ANIMATION = OplusFeatureConfigManager.getInstance().hasFeature(OPLUS_FEATURE_FLEXIBLE_EXCHANGE_ANIMATION);
    private static final Map<Integer, String> BREENO_RECOMMEND_CARD_TAG_VERSION_15 = new HashMap(Map.of(0, "FZTJ0213", 9, "FZTJ0213", 19, "FZTJ0213", 29, "FZTJ0215", 39, "FZTJ0216", 49, "FZTJ0216"));
    private static final Map<Integer, String> BREENO_RECOMMEND_CARD_TAG_VERSION_15_FOLD = new HashMap(Map.of(0, "FZTJ0214", 9, "FZTJ0214", 19, "FZTJ0214", 29, "FZTJ0215", 39, "FZTJ0216", 49, "FZTJ0216"));
    private static final Map<Integer, String> BREENO_RECOMMEND_CARD_TAG_VERSION_16 = new HashMap(Map.of(0, "FZTJ0217", 9, "FZTJ0217", 19, "FZTJ0217", 29, "FZTJ0219", 39, "FZTJ0220", 49, "FZTJ0220"));
    private static final Map<Integer, String> BREENO_RECOMMEND_CARD_TAG_VERSION_16_FOLD = new HashMap(Map.of(0, "FZTJ0218", 9, "FZTJ0218", 19, "FZTJ0218", 29, "FZTJ0219", 39, "FZTJ0220", 49, "FZTJ0220"));
    private static final boolean DEBUG_JANK_METRICS = SystemProperties.getBoolean("persist.debug.flexiblewindow", false);
    private static Class<?> sFlexibleWindowClazz = findClass("com.oplus.flexiblewindow.FlexibleWindowManager");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface NotificationClickListener {
        void onNotificationClicked(int i);
    }

    private static String animationTypeToString(int i) {
        int i2 = 500 - i;
        return i2 != 1 ? String.valueOf(i2) : "FULL_MENU_TO_ZOOM_ANIMATION";
    }

    public static void beginGfxScene(Context context, int i) {
        Context applicationContext = toApplicationContext(context);
        if (applicationContext == null) {
            return;
        }
        if (DEBUG_JANK_METRICS) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "beginGfxScene animationType=", ", description=");
            sbM.append(animationTypeToString(i));
            sbM.append(", jankType=2, SKIPPED_FRAME=6");
            Log.d(TAG, sbM.toString());
        }
        JankManager.getInstance().gfxSceneBegin(applicationContext, createGfxSceneInfo(applicationContext, i));
    }

    public static void beginLatencyAndGfxScene(Context context, int i, long j) {
        if (i <= -1 || context == null) {
            if (DEBUG_JANK_METRICS) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "beginLatencyAndGfxScene return.  animationType: ", TAG);
            }
        } else {
            int i2 = 500 - i;
            beginLatencyScene(context, i2);
            beginGfxScene(context, i2);
        }
    }

    public static void beginLatencyScene(Context context, int i) {
        Context applicationContext = toApplicationContext(context);
        if (applicationContext == null) {
            return;
        }
        if (DEBUG_JANK_METRICS) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "beginLatencyScene animationType=", ", description=");
            sbM.append(animationTypeToString(i));
            sbM.append(", jankType=0, latencyThresholdMs=2000");
            Log.d(TAG, sbM.toString());
        }
        JankManager.getInstance().latencySceneBegin(applicationContext, createLatencySceneInfo(applicationContext, i));
    }

    public static RectF calculateFinalBounds(Matrix matrix, RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        float[] fArr = {f, f2, f3, f2, f, f4, f3, f4};
        matrix.mapPoints(fArr);
        float fMin = Float.MAX_VALUE;
        float fMax = Float.MIN_VALUE;
        float fMax2 = Float.MIN_VALUE;
        float fMin2 = Float.MAX_VALUE;
        for (int i = 0; i < 8; i += 2) {
            float f5 = fArr[i];
            float f6 = fArr[i + 1];
            fMin = Math.min(fMin, f5);
            fMax = Math.max(fMax, f5);
            fMin2 = Math.min(fMin2, f6);
            fMax2 = Math.max(fMax2, f6);
        }
        return new RectF(fMin, fMin2, fMax, fMax2);
    }

    private static IJankManager.SceneInfo createGfxSceneInfo(Context context, int i) {
        IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo();
        sceneInfo.initBasicInfo(context, 2, i, animationTypeToString(i));
        sceneInfo.updateThreshold(0L, 0L, 0, 0L, 6, 0L);
        return sceneInfo;
    }

    private static IJankManager.SceneInfo createLatencySceneInfo(Context context, int i) {
        IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo();
        sceneInfo.initBasicInfo(context, 0, i, animationTypeToString(i));
        sceneInfo.updateThreshold(LATENCY_THRESHOLD_NS, 0L, 0, 0L, 0, 0L);
        return sceneInfo;
    }

    public static int dip2px(Context context, float f) {
        return (int) (f * context.getResources().getDisplayMetrics().density);
    }

    public static int dip2pxAndScale(Context context, float f, float f2) {
        return (int) ((0.5f / f2) + (f * context.getResources().getDisplayMetrics().density));
    }

    public static void endGfxScene(Context context, int i) {
        Context applicationContext = toApplicationContext(context);
        if (applicationContext == null) {
            return;
        }
        if (DEBUG_JANK_METRICS) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "endGfxScene animationType=", ", description=");
            sbM.append(animationTypeToString(i));
            sbM.append(", jankType=2, SKIPPED_FRAME=6");
            Log.d(TAG, sbM.toString());
        }
        JankManager.getInstance().gfxSceneEnd(applicationContext, i);
    }

    public static void endLatencyAndGfxScene(Context context, int i) {
        if (i <= -1 || context == null) {
            if (DEBUG_JANK_METRICS) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "endLatencyAndGfxScene return.  animationType: ", TAG);
            }
        } else {
            int i2 = 500 - i;
            endLatencyScene(context, i2);
            endGfxScene(context, i2);
        }
    }

    public static void endLatencyScene(Context context, int i) {
        Context applicationContext = toApplicationContext(context);
        if (applicationContext == null) {
            return;
        }
        if (DEBUG_JANK_METRICS) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "endLatencyScene animationType=", ", description=");
            sbM.append(animationTypeToString(i));
            sbM.append(", jankType=0, latencyThresholdMs=2000");
            Log.d(TAG, sbM.toString());
        }
        JankManager.getInstance().latencySceneEnd(applicationContext, i, (ArrayList) null);
    }

    private static Class<?> findClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            Log.e(TAG, "findClass: " + e.getMessage());
            return null;
        }
    }

    public static double getChangeDumping(float f, float f2, float f3) {
        if (f < 0.0f) {
            return (int) f;
        }
        double d = f2;
        return (1.0d - (1.0d / (((f * DAMPING_COEFFICIENT) / d) + 1.0d))) * d;
    }

    private static Context getContextForDisplay(int i, Context context) {
        if (context == null) {
            return null;
        }
        try {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
            if (displayManager == null) {
                Log.e(TAG, "getContextForDisplay: DisplayManager is null");
                return null;
            }
            Display display = displayManager.getDisplay(i);
            if (display == null) {
                Log.e(TAG, "getContextForDisplay: Display is null for displayId=" + i);
                return null;
            }
            Context contextCreateDisplayContext = context.createDisplayContext(display);
            Log.d(TAG, "getContextForDisplay: created context for displayId=" + i);
            return contextCreateDisplayContext;
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getContextForDisplay: exception = "), TAG);
            return null;
        }
    }

    public static int getCurrentZoomToSplitState(int i) throws NoSuchMethodException, SecurityException {
        if (sFlexibleWindowClazz == null) {
            return 0;
        }
        try {
            Method declaredMethod = sGetCurrentZoomToSplitStateMethod;
            if (declaredMethod == null) {
                declaredMethod = sFlexibleWindowClazz.getDeclaredMethod("getCurrentZoomToSplitState", Integer.TYPE);
                declaredMethod.setAccessible(true);
                sGetCurrentZoomToSplitStateMethod = declaredMethod;
            }
            return ((Integer) declaredMethod.invoke(getFlexibleWindowManager(), Integer.valueOf(i))).intValue();
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getCurrentZoomToSplitState: "), TAG);
            return 0;
        }
    }

    public static float getDampingRatioFromBounce(float f) {
        float f2 = 1.0f - f;
        if (f2 <= 0.0f) {
            return 1.0f;
        }
        return f2;
    }

    public static Context getDisplayContext(int i, @NonNull Context context) {
        Context contextForDisplay;
        if (i == 0 || (contextForDisplay = getContextForDisplay(i, context)) == null) {
            return context;
        }
        try {
            return contextForDisplay.getDisplay().getType() == 2 ? contextForDisplay : context;
        } catch (UnsupportedOperationException e) {
            Log.e(TAG, "Exception thrown when checking display type " + e);
            return context;
        }
    }

    public static SurfaceControl getFleixbleTaskSurfaceControl(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return null;
        }
        return (SurfaceControl) bundleOplusExtraBundle.getParcelable(KEY_LAUNCH_TASK_SURFACE, SurfaceControl.class);
    }

    public static int getFlexibleAnimatingType(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return -1;
        }
        return bundleOplusExtraBundle.getInt(KEY_FLEXIBLE_TASK_ANIMATING_TYPE, -1);
    }

    public static boolean getFlexibleExchangeEnable(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean(KEY_EXCHANGE_SWITCH_ENABLE);
    }

    public static Point getFlexibleFloatPoint(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo != null && (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) != null) {
            return (Point) bundleOplusExtraBundle.getParcelable(KEY_FLEXIBLE_FLOATPOINT, Point.class);
        }
        return new Point();
    }

    public static float getFlexibleTaskCaptionViewMaxScale(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return 1.0f;
        }
        return bundleOplusExtraBundle.getFloat(KEY_LAUNCH_TASK_CAPTIONVIEW_MAXSCALE, 1.0f);
    }

    public static float getFlexibleTaskCornerRadius(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return 0.0f;
        }
        return bundleOplusExtraBundle.getInt("androidx.activity.LaunchCornerRadius", 0);
    }

    public static FlexibleTaskPositionInfo getFlexibleTaskPositionInfo(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        Rect flexibleTaskScaleBounds = getFlexibleTaskScaleBounds(runningTaskInfo);
        float flexibleTaskScale = getFlexibleTaskScale(runningTaskInfo);
        if (flexibleTaskScaleBounds == null) {
            return null;
        }
        return new FlexibleTaskPositionInfo(flexibleTaskScaleBounds, flexibleTaskScale, surfaceControl, runningTaskInfo.taskId);
    }

    public static Rect getFlexibleTaskRealBounds(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo != null && (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) != null) {
            return (Rect) bundleOplusExtraBundle.getParcelable(KEY_FLEXIBLE_REAL_BOUNDS, Rect.class);
        }
        return new Rect();
    }

    public static float getFlexibleTaskScale(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return 1.0f;
        }
        return bundleOplusExtraBundle.getFloat(KEY_LAUNCH_TASK_SCALE, 1.0f);
    }

    public static Rect getFlexibleTaskScaleBounds(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo != null && (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) != null) {
            return (Rect) bundleOplusExtraBundle.getParcelable(KEY_FLEXIBLE_VISUAL_BOUNDS, Rect.class);
        }
        return new Rect();
    }

    public static float getFlexibleTaskShadowRadius(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return 0.0f;
        }
        return bundleOplusExtraBundle.getInt("androidx.activity.LaunchShadowRadius", 0);
    }

    public static int getFlexibleTaskState(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return 0;
        }
        return bundleOplusExtraBundle.getInt(KEY_FLEXIBLE_TASK_STATE, 1);
    }

    private static Object getFlexibleWindowManager() throws NoSuchMethodException, SecurityException {
        if (sFlexibleWindowManager == null) {
            try {
                Method declaredMethod = sGetInstanceMethod;
                if (declaredMethod == null) {
                    Class[] clsArr = new Class[0];
                    declaredMethod = sFlexibleWindowClazz.getDeclaredMethod("getInstance", null);
                    declaredMethod.setAccessible(true);
                    sGetInstanceMethod = declaredMethod;
                }
                sFlexibleWindowManager = declaredMethod.invoke(null, null);
            } catch (Exception e) {
                IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getFlexibleWindowManager: "), TAG);
            }
        }
        return sFlexibleWindowManager;
    }

    public static int getFullScreenRatioMaxVisualWidth(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return -1;
        }
        return bundleOplusExtraBundle.getInt("flexible_task_fullscreen_max_width", -1);
    }

    public static int getFullScreenRatioMinHeight(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return -1;
        }
        return bundleOplusExtraBundle.getInt("flexible_task_fullscreen_min_height", -1);
    }

    public static int getFullScreenRatioMinWidth(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return -1;
        }
        return bundleOplusExtraBundle.getInt("flexible_task_fullscreen_min_width", -1);
    }

    public static boolean getLaunchTaskToFullscreen(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean(KEY_LAUNCH_TASK_TO_FULLSCREEN, false);
    }

    public static int getMenuHeight(COUIPopupMenuRootView cOUIPopupMenuRootView) {
        if (cOUIPopupMenuRootView == null) {
            return 0;
        }
        try {
            Field declaredField = sMenuHeightField;
            if (declaredField == null) {
                declaredField = COUIPopupMenuRootView.class.getDeclaredField("mMainMenuHeight");
                declaredField.setAccessible(true);
                sMenuHeightField = declaredField;
            }
            return ((Integer) declaredField.get(cOUIPopupMenuRootView)).intValue();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int getMenuWidth(COUIPopupMenuRootView cOUIPopupMenuRootView) throws NoSuchFieldException {
        if (cOUIPopupMenuRootView == null) {
            return 0;
        }
        try {
            Field declaredField = sMenuWidthField;
            if (declaredField == null) {
                declaredField = COUIPopupMenuRootView.class.getDeclaredField("mMainMenuWidth");
                declaredField.setAccessible(true);
                sMenuWidthField = declaredField;
            }
            return ((Integer) declaredField.get(cOUIPopupMenuRootView)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static float getStiffnessFromResponse(float f) {
        if (f == 0.0f) {
            f = 1.0f;
        }
        float fPow = (float) Math.pow(6.283185307179586d / f, 2.0d);
        if (fPow <= 0.0f) {
            return 1500.0f;
        }
        return fPow;
    }

    public static int getSystemApiLevel() {
        return SystemProperties.getInt("ro.product.first_api_level", -1);
    }

    public static int getSystemSdkVersion() {
        return SystemProperties.getInt(RO_BUILD_VERSION_SDK_INT, -1);
    }

    public static String getTagByVersionAndCount(int i, boolean z) {
        int systemSdkVersion = getSystemSdkVersion();
        ExifInterface$$ExternalSyntheticOutline1.m("getTagByVersionAndCount: sdkVersion = ", systemSdkVersion, i, ", count = ", TAG);
        return systemSdkVersion == 35 ? z ? BREENO_RECOMMEND_CARD_TAG_VERSION_15_FOLD.getOrDefault(Integer.valueOf(i), DEFAULT_TAG) : BREENO_RECOMMEND_CARD_TAG_VERSION_15.getOrDefault(Integer.valueOf(i), DEFAULT_TAG) : systemSdkVersion > 35 ? z ? BREENO_RECOMMEND_CARD_TAG_VERSION_16_FOLD.getOrDefault(Integer.valueOf(i), DEFAULT_TAG) : BREENO_RECOMMEND_CARD_TAG_VERSION_16.getOrDefault(Integer.valueOf(i), DEFAULT_TAG) : DEFAULT_TAG;
    }

    public static int getTaskTopOpaqueSystemBarsAppearance(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return -1;
        }
        return bundleOplusExtraBundle.getInt("topOpaqueSystemBarsAppearance", -1);
    }

    public static ComponentName getTopActivity(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName;
        if (runningTaskInfo == null || (componentName = runningTaskInfo.topActivity) == null) {
            return null;
        }
        return "com.android.permissioncontroller".equals(componentName.getPackageName()) ? runningTaskInfo.baseActivity : componentName;
    }

    public static int getTopFocusedDisplayId(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return -1;
        }
        return bundleOplusExtraBundle.getInt("top_focused_display_id", 0);
    }

    public static int getTopRunningActivityHash(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return -1;
        }
        return bundleOplusExtraBundle.getInt("topRunningActivityHash", -1);
    }

    public static int getUnSupportToastString(Context context) {
        return !isZoomWindowSupport(context) ? R.string.oplus_floating_feature_disabled_text_v0 : !isZoomWindowEnabled(context) ? R.string.oplus_floating_feature_disabled_text_v2 : R.string.full_tips_not_support_zoom;
    }

    public static String getUriForFlexibleWindow(String str) throws NoSuchMethodException, SecurityException {
        if (sFlexibleWindowClazz == null) {
            return null;
        }
        try {
            Method declaredMethod = sGetUriForFlexibleWindowMethod;
            if (declaredMethod == null) {
                declaredMethod = sFlexibleWindowClazz.getDeclaredMethod("getUriForFlexibleWindow", String.class);
                declaredMethod.setAccessible(true);
                sGetUriForFlexibleWindowMethod = declaredMethod;
            }
            return (String) declaredMethod.invoke(getFlexibleWindowManager(), str);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getUriForFlexibleWindow: "), TAG);
            return null;
        }
    }

    private static boolean invokeBoolean(String str, Context context) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (sFlexibleWindowClazz == null) {
            return true;
        }
        try {
            Object flexibleWindowManager = getFlexibleWindowManager();
            Method declaredMethod = sFlexibleWindowClazz.getDeclaredMethod(str, Context.class);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(flexibleWindowManager, context);
            if (objInvoke instanceof Boolean) {
                if (((Boolean) objInvoke).booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getCurrentZoomToSplitState: "), TAG);
            return true;
        }
    }

    public static boolean isAgingVersion() {
        return SystemProperties.get(SYSTEM_AGING_TEST, "0").equals("1");
    }

    public static boolean isAutoTest() {
        return SystemProperties.getBoolean(OPLUS_AUTO_TEST, false);
    }

    public static boolean isExpRegion() {
        return TextUtils.equals(SystemProperties.get(RO_OPLUS_EXP_REGION, "domestic"), "domestic");
    }

    public static boolean isExternalDisplay(int i, Context context) {
        Context contextForDisplay;
        if (i == 0 || context == null || !FlexibleWindowManager.getInstance().isConnectedDisplaySupported() || (contextForDisplay = getContextForDisplay(i, context)) == null) {
            return false;
        }
        try {
            return contextForDisplay.getDisplay().getType() == 2;
        } catch (UnsupportedOperationException e) {
            Log.e(TAG, "Exception thrown when checking display type " + e);
            return false;
        }
    }

    public static boolean isFlexibleContainerAndImeAttachTda(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        return (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null || !bundleOplusExtraBundle.getBoolean(KEY_LAUNCH_TASK_CONTAINER, false) || bundleOplusExtraBundle.getBoolean(KEY_LAUNCH_TASK_CANVAS, false) || bundleOplusExtraBundle.getBoolean(KEY_IME_ATTACHED_TO_APP, true)) ? false : true;
    }

    public static boolean isFlexibleEmbedded(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean("androidx.activity.LaunchEmbedded", false);
    }

    public static boolean isFlexibleTaskAndHasCaption(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean(KEY_LAUNCH_TASK_HAS_CAPTION, false) && bundleOplusExtraBundle.getInt(KEY_LAUNCH_TASK_SCENARIO, 0) == 1;
    }

    public static boolean isFlipDevice() {
        return OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_FOLD_REMAP_DISPLAY_DISABLED);
    }

    public static boolean isFoldDevice() {
        return OplusFeatureConfigManager.getInstance().hasFeature(FOLD_FEATURE);
    }

    public static boolean isFoldOpenMode(Context context) {
        return TextUtils.equals("1", Settings.Global.getString(context.getContentResolver(), "oplus_system_folding_mode"));
    }

    public static boolean isFullScreenBounds(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean(KEY_FLEXIBLE_TASK_IS_FULLSCREEN_BOUNDS, false);
    }

    public static boolean isFullScreenSplitInnerAnimation(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean("flexible_task_split_inner_animation", false);
    }

    public static boolean isFullscreenRatioSupport(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean("flexible_task_fullscreen_is_fullscreen_ratio_support", false);
    }

    public static boolean isLargeScreen(Context context) {
        return context.getResources().getConfiguration().smallestScreenWidthDp >= 600;
    }

    public static boolean isLightOpenCloseByBack(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo);
        return bundleOplusExtraBundle != null && bundleOplusExtraBundle.getBoolean(KEY_FLEXIBLE_LIGHT_OPEN_CLOSE_BY_BACK, false);
    }

    public static boolean isOplusCloneTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean("is_oplus_clone_task", false);
    }

    public static boolean isPhoneDisplay(Context context) {
        float f = context.getResources().getConfiguration().screenWidthDp;
        float f2 = context.getResources().getConfiguration().screenHeightDp;
        return f > f2 * PHONE_DISPLAY_RATIO || f * PHONE_DISPLAY_RATIO < f2;
    }

    public static boolean isSplitScreenEnabled(Context context) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (context != null && sFlexibleWindowClazz != null) {
            try {
                Method declaredMethod = sIsSplitScreenEnabledMethod;
                if (declaredMethod == null) {
                    declaredMethod = sFlexibleWindowClazz.getDeclaredMethod("isSplitScreenEnabled", Context.class);
                    declaredMethod.setAccessible(true);
                    sIsSplitScreenEnabledMethod = declaredMethod;
                }
                Object objInvoke = declaredMethod.invoke(getFlexibleWindowManager(), context);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return true;
            } catch (Exception e) {
                IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("isSplitScreenEnabled reflect error: "), TAG);
            }
        }
        return true;
    }

    public static boolean isStateFromSuperMini(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean("flexible_super_mini_state", false);
    }

    public static boolean isSupportFlexibleExchangeContinuousAnimation() {
        return FLEXIBLE_EXCHANGE_CONTINUOUS_ANIMATION || SUPPORT_FLEXIBLE_EXCHANGE_CONTINUOUS_ANIMATION;
    }

    public static boolean isSupportFreeform(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Bundle bundle) {
        if (runningTaskInfo == null) {
            return false;
        }
        ComponentName topActivity = getTopActivity(runningTaskInfo);
        String strFlattenToShortString = topActivity != null ? topActivity.flattenToShortString() : null;
        ComponentName componentName = runningTaskInfo.baseActivity;
        String strFlattenToShortString2 = componentName != null ? componentName.flattenToShortString() : null;
        int i2 = runningTaskInfo.taskId;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        if (i2 > 0) {
            bundle2.putInt("taskId", i2);
        }
        if (!TextUtils.isEmpty(strFlattenToShortString)) {
            bundle2.putString("topActivityName", strFlattenToShortString);
            return OplusZoomWindowManager.getInstance().isSupportZoomMode(strFlattenToShortString, i, "com.android.launcher", bundle2);
        }
        if (TextUtils.isEmpty(strFlattenToShortString2)) {
            return false;
        }
        return OplusZoomWindowManager.getInstance().isSupportZoomMode(strFlattenToShortString2, i, "com.android.launcher", bundle2);
    }

    public static boolean isSupportNewWindow(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo == null || runningTaskInfo.baseActivity == null) {
            Log.d(TAG, "isSupportNewWindow taskInfo is null or baseActivity is null");
            return false;
        }
        try {
            return OplusActivityTaskManager.getInstance().isSupportMultiInstance(runningTaskInfo.baseActivity.getPackageName());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
            return false;
        }
    }

    public static boolean isTabletDevice() {
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.tablet");
    }

    public static boolean isTopSupportAppInnerSplit(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return false;
        }
        return bundleOplusExtraBundle.getBoolean("topActivitySupportAppInnerSplit", false);
    }

    public static boolean isZoomWindowEnabled(Context context) {
        return invokeBoolean("isZoomWindowEnabled", context);
    }

    public static boolean isZoomWindowSupport(Context context) {
        return invokeBoolean("isZoomWindowSupport", context);
    }

    public static void notifyFlexibleTaskEvent(int i, int i2, Bundle bundle) {
        if (sFlexibleWindowClazz == null) {
            return;
        }
        try {
            Method declaredMethod = sNotifyFlexibleTaskEventMethod;
            if (declaredMethod == null) {
                Class<?> cls = sFlexibleWindowClazz;
                Class<?> cls2 = Integer.TYPE;
                declaredMethod = cls.getDeclaredMethod("notifyFlexibleTaskEvent", cls2, cls2, Bundle.class);
                declaredMethod.setAccessible(true);
                sNotifyFlexibleTaskEventMethod = declaredMethod;
            }
            declaredMethod.invoke(getFlexibleWindowManager(), Integer.valueOf(i), Integer.valueOf(i2), bundle);
        } catch (Throwable th) {
            Log.e(TAG, "notifyFlexibleTaskEvent: " + th.getMessage());
        }
    }

    public static void notifyFullscreenTaskIndicatorStatus(int i, Bundle bundle) {
        if (sFlexibleWindowClazz == null) {
            return;
        }
        try {
            Method declaredMethod = sNotifyFullscreenTaskIndicatorStatusMethod;
            if (declaredMethod == null) {
                declaredMethod = sFlexibleWindowClazz.getDeclaredMethod("notifyFullscreenTaskIndicatorStatus", Integer.TYPE, Bundle.class);
                declaredMethod.setAccessible(true);
                sNotifyFullscreenTaskIndicatorStatusMethod = declaredMethod;
            }
            declaredMethod.invoke(getFlexibleWindowManager(), Integer.valueOf(i), bundle);
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("notifyFullscreenTaskIndicatorStatus: "), TAG);
        }
    }

    public static Bundle oplusExtraBundle(TaskInfo taskInfo) throws NoSuchFieldException {
        if (taskInfo == null) {
            return null;
        }
        try {
            Field declaredField = sOplusExtraBundleField;
            if (declaredField == null) {
                declaredField = TaskInfo.class.getDeclaredField("mOplusExtraBundle");
                declaredField.setAccessible(true);
                sOplusExtraBundleField = declaredField;
            }
            return (Bundle) declaredField.get(taskInfo);
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("oplusExtraBundle: "), TAG);
            return null;
        }
    }

    public static void registerFlexibleTaskListener(IFlexibleTaskListener iFlexibleTaskListener) {
        if (sFlexibleWindowClazz == null) {
            return;
        }
        try {
            Method declaredMethod = sRegisterFlexibleTaskListenerMethod;
            if (declaredMethod == null) {
                declaredMethod = sFlexibleWindowClazz.getDeclaredMethod("registerFlexibleTaskListener", IFlexibleTaskListener.class);
                declaredMethod.setAccessible(true);
                sRegisterFlexibleTaskListenerMethod = declaredMethod;
            }
            declaredMethod.invoke(getFlexibleWindowManager(), iFlexibleTaskListener);
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("registerFlexibleTaskListener: "), TAG);
        }
    }

    public static void scaleBounds(float f, Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        rect.scale(f);
        rect.offsetTo(i, i2);
    }

    public static void setFrameRateIfNeed(SurfaceControl surfaceControl, boolean z, int i) {
        boolean frameRate;
        try {
            if (DynamicFrameRateManager.getDynamicFrameRateType() == 0) {
                return;
            }
            if (!DynamicFrameRateManager.isTypeEnable(i)) {
                Log.d(TAG, "setFrameRateEnd invalid typeId return!");
                return;
            }
            if (surfaceControl != null && surfaceControl.isValid()) {
                if (i == 20106 || i == 20105) {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    if (surfaceControl.isValid()) {
                        frameRate = DynamicFrameRateManager.setFrameRate(surfaceControl, transaction, i, z ? -1 : -2, (Bundle) null);
                    } else {
                        frameRate = false;
                    }
                    transaction.apply();
                    Log.d(TAG, "setFrameRateIfNeed frResult = " + frameRate + " start = " + z + " animationTypeId= " + i);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "setFrameRateIfNeed error e=" + e + " trace:" + Arrays.toString(e.getStackTrace()));
        }
    }

    public static void setSystemUIThreadUx(boolean z) {
        OplusUIFirstManager.getInstance().setUxThreadValue(Process.myPid(), Process.myTid(), String.valueOf(z ? AFConstants.DEVICE_BOND_STATE_NONE : 0));
        SchedUtil.optimizeRenderThread(z);
    }

    public static void setTaskTopOpaqueSystemBarsAppearance(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        Bundle bundleOplusExtraBundle;
        if (runningTaskInfo == null || (bundleOplusExtraBundle = oplusExtraBundle(runningTaskInfo)) == null) {
            return;
        }
        bundleOplusExtraBundle.putInt("topOpaqueSystemBarsAppearance", i);
    }

    private static Context toApplicationContext(Context context) {
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static float getFlexibleTaskScale(Bundle bundle) {
        if (bundle == null) {
            return 1.0f;
        }
        return bundle.getFloat(KEY_LAUNCH_TASK_SCALE, 1.0f);
    }

    public static int getFlexibleTaskState(Bundle bundle) {
        if (bundle == null) {
            return 0;
        }
        return bundle.getInt(KEY_FLEXIBLE_TASK_STATE, 0);
    }

    public static float getFlexibleTaskCornerRadius(Bundle bundle) {
        if (bundle == null) {
            return 0.0f;
        }
        return bundle.getInt("androidx.activity.LaunchCornerRadius", 0);
    }

    public static float getFlexibleTaskShadowRadius(Bundle bundle) {
        if (bundle == null) {
            return 0.0f;
        }
        return bundle.getInt("androidx.activity.LaunchShadowRadius", 0);
    }

    public static Rect getFlexibleTaskRealBounds(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (Rect) bundle.getParcelable(KEY_FLEXIBLE_REAL_BOUNDS, Rect.class);
    }

    public static Bundle oplusExtraBundle(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return oplusExtraBundle((TaskInfo) runningTaskInfo);
    }

    public static void setFrameRateIfNeed(SurfaceControl surfaceControl, boolean z) {
        try {
            if (mDynamicFrameRateType != 0 && DynamicFrameRateManager.isTypeEnable(ANIMATION_TYPE_ID) && surfaceControl != null && surfaceControl.isValid()) {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                boolean frameRate = DynamicFrameRateManager.setFrameRate(surfaceControl, transaction, ANIMATION_TYPE_ID, z ? -1 : -2, (Bundle) null);
                transaction.apply();
                Log.d(TAG, "setFrameRateIfNeed frResult = " + frameRate + " start = " + z);
            }
        } catch (Exception e) {
            Log.e(TAG, "setFrameRateIfNeed error e=" + e + " trace:" + Arrays.toString(e.getStackTrace()));
        }
    }
}
