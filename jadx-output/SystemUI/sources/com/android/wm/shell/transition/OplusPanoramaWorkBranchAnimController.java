package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.AppGlobals;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.Pair;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.animation.PathInterpolator;
import android.window.RemoteTransition;
import android.window.TransitionFilter;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.startingsurface.OplusShellStartingWindowUtils;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.OplusFlexibleRotationHelper;
import com.oplus.flexiblewindow.FlexibleTransitionInfo;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.SharedReflectionHelper;
import com.oplus.zoom.common.ZoomDisplayController;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusPanoramaWorkBranchAnimController {
    public static final int ANIM_PHASE_SETUP_ANIM_HIERARCHY = 2;
    public static final int ANIM_PHASE_SETUP_START_STATE = 1;
    private static final String FEATURE_FOLD = "oplus.hardware.type.fold";
    private static final String FEATURE_PANORAMA_WORKSTATION = "oplus.software.wms.panorama_work_station";
    private static final String FEATURE_REMAP_DISPLAY_DISABLED = "oplus.software.fold_remap_display_disabled";
    private static final String FEATURE_TABLET = "oplus.hardware.type.tablet";
    public static final int FLAG_TOGGLE_SECONDARY_TRANSITION = 128;
    private static final float FLEXIBLE_READY_ROTATE_RADIAN = 0.17453294f;
    public static final int FLEXIBLE_READY_STATE = 8;
    private static final String FLEXIBLE_TASK_PANORAMA_ANIMATION = "flexible_task_panorama_animation";
    private static final int FLEXIBLE_TILING_STATE = 9;
    private static final String GET_FLAGS = "getFlags";
    private static final String GET_FLEXIBLE_TASKINFO_LIST = "getFlexibleTaskInfoList";
    private static final String GET_FLEXIBLE_TASK_BUNDLE = "getFlexibleTaskBundle";
    private static final String GET_FLEXIBLE_TASK_ROTATE_RADIAN_MAP = "getFlexibleTaskRotateRadianMap";
    private static final String GET_MINIMIZED_BUNDLE = "getBundle";
    private static final String GET_PANORAMA_TRANSIT_FINISH_TYPE = "getPanoramaTransitFinishType";
    private static final String KEY_MINIMIZED_CORNER_RADIUS = "androidx.flexible.minimized.corner.radius";
    private static final String KEY_MINIMIZED_CORNER_WEIGHT = "androidx.flexible.minimized.corner.weight";
    private static final String KEY_MINIMIZED_LAUNCH_FROM = "key_minimized_launch_from";
    private static final String KEY_MINIMIZED_LOCATION_RECT = "androidx.flexible.minimized.location.rect";
    private static final String KEY_MINIMIZED_WINDOW_TASK_ID = "key_minimized_window_task_id";
    private static final String KEY_NEW_FLEXIBLE_TASK = "key_new_flexible_task";
    private static final String KEY_PANORAMA_FLEXIBLE_MINI_SCALE = "key_flexible_mini_task_scale";
    private static final String KEY_PANORAMA_FORCE_COLLECT_FLEXIBLE = "key_force_collect_flexible";
    private static final String LAUNCHER_DEBUG_NAME = "QuickstepLaunch";
    private static final String LAUNCHER_DEBUG_NAME_HOME = "QuickstepLaunchHome";
    private static final String LAUNCHER_DEBUG_NAME_RESIDENT = "ResidentRemoteTransitoin";
    private static final HashSet<String> LAUNCHER_REMOTE_DEBUG_NAMES;
    private static final String PERSIST_PANORAMA_BRANCH_FOLDABLE_ENABLE = "persist.oplus.panorama.branch.foldable.enable";
    private static final String PERSIST_PANORAMA_EAR_STATE_TILT_EFFECT = "persist.oplus.panorama.ear_state_tilt_effect.enable";
    private static final String REALME_DEVICE = "realme";
    private static final int RECENT_TASK_ANIM_LAYER = 100;
    private static final boolean SUPPORT_LARGE_FOLD_FEATURE;
    private static final boolean SUPPORT_PANORAMA_WORKSTATION;
    private static final String TAG = "OplusPanoramaWorkBranchAnimController";
    private static final int TYPE_PANORAMA_ALL_FLEXIBLE_TASK_ENTER_MINI = 8;
    private static final int TYPE_PANORAMA_ALL_FLEXIBLE_TASK_ENTER_MINI_CLOUD = 7;
    private static final int TYPE_PANORAMA_ALL_FLEXIBLE_TASK_ENTER_MINI_SPLIT = 5;
    private static final int TYPE_PANORAMA_ALL_FLEXIBLE_TASK_HIDE = 6;
    private static final int TYPE_PANORAMA_ENTER_ORIGINAL = 3;
    private static final int TYPE_PANORAMA_ENTER_READY = 1;
    private static final int TYPE_PANORAMA_ENTER_RECENT = 2;
    private static final int TYPE_PANORAMA_ONE_ENTER_MINI_BY_HOT_ZONE = 4;
    private static final String VALUE_MINIMIZED_LAUNCH_FROM_HOT_ZONE = "hot_zone";
    private static volatile OplusPanoramaWorkBranchAnimController sInstance;
    private static volatile int sPanoramaRemoteFlagCached;
    private Transitions mTransitions;
    private static final boolean IS_PANORAMA_WORKBRANCH_SUPPORT = SystemProperties.getBoolean("persist.oplus.panorama.branch.enable", false);
    private static final float FLEXIBLE_SHADOW_OFFSET_X = SystemProperties.getInt("persist.flexible.shadows.offsetX", 0);
    private static final float FLEXIBLE_SHADOW_OFFSET_Y = SystemProperties.getInt("persist.flexible.shadows.offsetY", 0);
    private static final float FLEXIBLE_SHADOW_SPOT_ALPHA = SystemProperties.getInt("persist.flexible.shadows.spotAlpha", 22) / 100.0f;
    private static final String PERSIST_PANORAMA_PADNEW_ENABLE = "persist.oplus.panorama.branch.padnew.enable";
    public static final boolean IS_PANORAMA_V3_ENABLE = SystemProperties.getBoolean(PERSIST_PANORAMA_PADNEW_ENABLE, true);
    private static final boolean SUPPORT_TABLET_FEATURE = OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.tablet");
    private ConcurrentHashMap<Integer, HashSet<Integer>> mFlexibleTaskValidationMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<SurfaceControl, float[]> mFlexibleTaskMatrix4x4Map = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<IBinder, SurfaceControl.Transaction> mDeferredRecentPanoramaFinishTransactions = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class COUIEaseInterpolator extends PathInterpolator {
        private static final float CONTROL_X1 = 0.33f;
        private static final float CONTROL_X2 = 0.67f;
        private static final float CONTROL_Y1 = 0.0f;
        private static final float CONTROL_Y2 = 1.0f;

        public COUIEaseInterpolator() {
            super(0.33f, 0.0f, CONTROL_X2, 1.0f);
        }
    }

    static {
        boolean z = false;
        if (OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_FOLD) && !OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_REMAP_DISPLAY_DISABLED)) {
            z = true;
        }
        SUPPORT_LARGE_FOLD_FEATURE = z;
        SUPPORT_PANORAMA_WORKSTATION = OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_PANORAMA_WORKSTATION);
        LAUNCHER_REMOTE_DEBUG_NAMES = new HashSet<>(Arrays.asList("QuickstepLaunch", "QuickstepLaunchHome", LAUNCHER_DEBUG_NAME_RESIDENT));
        sInstance = null;
        sPanoramaRemoteFlagCached = -1;
    }

    private OplusPanoramaWorkBranchAnimController() {
    }

    private float[] buildIdentityMatrix4x4() {
        float[] fArr = new float[16];
        Arrays.fill(fArr, 0.0f);
        fArr[0] = 1.0f;
        fArr[5] = 1.0f;
        fArr[10] = 1.0f;
        fArr[15] = 1.0f;
        return fArr;
    }

    private Rect calculateOutScreenBounds(Rect rect) {
        Rect rect2 = new Rect(rect);
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight();
        if (screenWidth == 0 || screenHeight == 0) {
            return rect;
        }
        int i = screenWidth / 2;
        int iCenterX = rect.centerX();
        int i2 = -(Math.abs(screenWidth - screenHeight) + 100);
        rect2.offsetTo(iCenterX < i ? i2 - rect2.width() : screenWidth - i2, rect.top);
        return rect2;
    }

    private void clearFlexibleTaskMatrix4x4Map(String str) {
        if (this.mFlexibleTaskMatrix4x4Map.isEmpty()) {
            return;
        }
        TransitionLog.always("OplusPanoramaWorkBranchAnimController: clearFlexibleTaskMatrix4x4Map reason = " + str);
        this.mFlexibleTaskMatrix4x4Map.clear();
    }

    private RemoteAnimationTarget getAnimationTargetByChange(TransitionInfo.Change change, ArrayList<RemoteAnimationTarget> arrayList) {
        if (change != null && change.getTaskInfo() != null) {
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                RemoteAnimationTarget remoteAnimationTarget = arrayList.get(i);
                i++;
                RemoteAnimationTarget remoteAnimationTarget2 = remoteAnimationTarget;
                if (remoteAnimationTarget2.taskId == taskInfo.taskId) {
                    return remoteAnimationTarget2;
                }
            }
        }
        return null;
    }

    private ArrayList<FlexibleTransitionInfo> getFlexibleWrappers(Bundle bundle) {
        ArrayList<FlexibleTransitionInfo> arrayList = new ArrayList<>();
        Serializable serializable = bundle.getSerializable("oplus_zoom_anim_wrapper");
        if (serializable == null) {
            return arrayList;
        }
        if (serializable instanceof ArrayList) {
            ArrayList arrayList2 = (ArrayList) serializable;
            for (int i = 0; i < arrayList2.size(); i++) {
                if (!(arrayList2.get(i) instanceof FlexibleTransitionInfo)) {
                    return arrayList;
                }
            }
        }
        return (ArrayList) serializable;
    }

    public static OplusPanoramaWorkBranchAnimController getInstance() {
        if (sInstance == null) {
            synchronized (OplusPanoramaWorkBranchAnimController.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OplusPanoramaWorkBranchAnimController();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0046 A[PHI: r2
  0x0046: PHI (r2v2 boolean) = (r2v1 boolean), (r2v3 boolean), (r2v3 boolean) binds: [B:9:0x0013, B:18:0x003d, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.HashMap<java.lang.Integer, java.lang.Float> getTaskRadianMap(android.window.WindowContainerTransaction r7) {
        /*
            r6 = this;
            r6 = 0
            if (r7 != 0) goto L4
            return r6
        L4:
            java.lang.String r0 = "getFlexibleTaskRotateRadianMap"
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.Object r7 = com.oplus.transition.OplusTransitionReflectionHelper.methodInvokeOnExt(r7, r0, r6, r2)
            if (r7 != 0) goto L10
            return r6
        L10:
            boolean r0 = r7 instanceof java.util.HashMap
            r2 = 1
            if (r0 == 0) goto L46
            r0 = r7
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.util.Set r3 = r0.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L20:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3d
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            boolean r5 = r5 instanceof java.lang.Integer
            if (r5 == 0) goto L3c
            boolean r4 = r4 instanceof java.lang.Float
            if (r4 != 0) goto L20
        L3c:
            r2 = r1
        L3d:
            if (r2 == 0) goto L46
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L46
            goto L47
        L46:
            r1 = r2
        L47:
            if (r1 == 0) goto L4c
            java.util.HashMap r7 = (java.util.HashMap) r7
            return r7
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.OplusPanoramaWorkBranchAnimController.getTaskRadianMap(android.window.WindowContainerTransaction):java.util.HashMap");
    }

    private void hideFlexibleTaskIfNeeded(SurfaceControl.Transaction transaction, int i, TransitionInfo.Change change, int i2) {
        SurfaceControl leash = change.getLeash();
        if (leash == null || !leash.isValid() || i != 6 || i2 == 0) {
            return;
        }
        transaction.hide(leash);
    }

    public static boolean isAllFlexibleTasksTransition(TransitionInfo transitionInfo) {
        if (!isTabletPanoramaWorkEnable() || transitionInfo == null || transitionInfo.getChanges().isEmpty()) {
            return false;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        while (it.hasNext()) {
            if (!FlexibleTaskTransitionUtils.isFlexibleTaskChange((TransitionInfo.Change) it.next())) {
                return false;
            }
        }
        TransitionLog.always("isAllFlexibleTasksTransition true, transition: " + transitionInfo.getDebugId());
        return true;
    }

    private boolean isFlexibleAnimInRecent(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!isFunctionEnable() || runningTaskInfo == null || !FlexibleUtils.isFlexibleTaskAndHasCaption(runningTaskInfo)) {
            return false;
        }
        TransitionLog.always("isFlexibleAnimInRecent  taskInfo:" + runningTaskInfo);
        return true;
    }

    public static boolean isFoldPanoramaWorkEnable() {
        if (SystemProperties.getBoolean(PERSIST_PANORAMA_BRANCH_FOLDABLE_ENABLE, false)) {
            return true;
        }
        if (SUPPORT_PANORAMA_WORKSTATION) {
            if (SUPPORT_LARGE_FOLD_FEATURE) {
                return true;
            }
            if (SUPPORT_TABLET_FEATURE && !FullscreenTaskWindowDecorController.sRamSizeSupport) {
                return true;
            }
            if (OplusFlexibleRotationHelper.isPhoneDevice()) {
                if (REALME_DEVICE.equals(Build.BRAND)) {
                    return true;
                }
                if (OplusShellStartingWindowUtils.HIGH_PERFORMANCE_ANIM_LEVEL && FullscreenTaskWindowDecorController.sRamSizeSupport) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isFunctionEnable() {
        if (!SUPPORT_TABLET_FEATURE) {
            return false;
        }
        if (IS_PANORAMA_WORKBRANCH_SUPPORT) {
            return true;
        }
        return SUPPORT_PANORAMA_WORKSTATION && FullscreenTaskWindowDecorController.sRamSizeSupport;
    }

    private static boolean isLauncherRemoteTransition(RemoteTransition remoteTransition) {
        return remoteTransition != null && LAUNCHER_REMOTE_DEBUG_NAMES.contains(remoteTransition.getDebugName());
    }

    public static boolean isPanoramaFlexibleTaskChange(TransitionInfo.Change change) {
        if (isTabletPanoramaWorkEnable()) {
            return FlexibleTaskTransitionUtils.isFlexibleTaskChange(change);
        }
        return false;
    }

    private boolean isRotationChange(TransitionInfo transitionInfo) {
        if (transitionInfo == null || transitionInfo.getType() != 6) {
            return false;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getMode() == 6 && change.hasFlags(32)) {
                return change.getStartRotation() != change.getEndRotation();
            }
        }
        return false;
    }

    public static boolean isSupportPanoramaEarStateTiltEffect() {
        return isTabletPanoramaWorkEnable() && SystemProperties.getBoolean(PERSIST_PANORAMA_EAR_STATE_TILT_EFFECT, false);
    }

    public static boolean isTabletPanoramaWorkEnable() {
        return isFunctionEnable() && !isFoldPanoramaWorkEnable();
    }

    private static boolean isValidEnterMiniFlexibleArgs(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Rect rect, Rect rect2, Bundle bundle) {
        return (surfaceControl2 == null || !surfaceControl2.isValid() || surfaceControl == null || !surfaceControl.isValid() || rect2 == null || rect == null || bundle == null) ? false : true;
    }

    private boolean isValidRect(Rect rect) {
        return rect != null && rect.isValid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ HashSet lambda$setFlexibleTaskPosition$0(Integer num) {
        return new HashSet();
    }

    private int reflectPanoramaRemoteFlag() throws IllegalAccessException, IllegalArgumentException {
        int i;
        int i2 = sPanoramaRemoteFlagCached;
        if (i2 != -1) {
            return i2;
        }
        try {
            i = Class.forName("android.view.WindowManager").getField("TRANSIT_FLAG_PANORAMA_REMOTE").getInt(null);
        } catch (Exception e) {
            TransitionLog.always("reflectPanoramaRemoteFlag error: " + e.getMessage());
            i = 0;
        }
        sPanoramaRemoteFlagCached = i;
        return i;
    }

    private void setFlexibleMatrix(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, Rect rect, TransitionInfo.Change change, Float f) {
        if (!isSupportPanoramaEarStateTiltEffect() || change == null || change.getTaskInfo() == null || f == null || surfaceControl == null || !surfaceControl.isValid() || FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change) == null) {
            return;
        }
        Rect bounds = change.getTaskInfo().getConfiguration().windowConfiguration.getBounds();
        float fWidth = bounds.width();
        float fHeight = bounds.height();
        float[] fArrBuildIdentityMatrix4x4 = buildIdentityMatrix4x4();
        ReflectionHelper.composeFlexibleMatrix(AppGlobals.getInitialApplication(), rect, f.floatValue(), fWidth, fHeight, fArrBuildIdentityMatrix4x4);
        ReflectionHelper.setTransformationMatrix4x4(transaction, surfaceControl, fArrBuildIdentityMatrix4x4);
        TransitionLog.always("OplusPanoramaWorkBranchAnimController: setFlexibleMatrix taskId = " + i + ", radian = " + f + ", surfaceWidth = " + fWidth + ", surfaceHeight = " + fHeight + ", matrix4x4 = " + Arrays.toString(fArrBuildIdentityMatrix4x4));
    }

    private void setFlexibleTaskPosition(Transitions transitions, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, int i, HashMap<Integer, Rect> map, TransitionInfo.Change change, HashMap<Integer, Float> map2) {
        SurfaceControl leash;
        Rect rectCalculateOutScreenBounds;
        OplusPanoramaWorkBranchAnimController oplusPanoramaWorkBranchAnimController;
        SurfaceControl.Transaction transaction2;
        TransitionInfo.Change change2;
        if (change.getTaskInfo() == null || transitionInfo == null || (leash = change.getLeash()) == null || !leash.isValid()) {
            return;
        }
        int track = transitionInfo.getTrack();
        int i2 = change.getTaskInfo().taskId;
        HashSet<Integer> hashSetComputeIfAbsent = this.mFlexibleTaskValidationMap.computeIfAbsent(Integer.valueOf(track), new OplusPanoramaWorkBranchAnimController$$ExternalSyntheticLambda0());
        if (hashSetComputeIfAbsent.contains(Integer.valueOf(change.getTaskInfo().taskId)) || (rectCalculateOutScreenBounds = map.get(Integer.valueOf(i2))) == null) {
            return;
        }
        if (i == 2) {
            if (change.getTaskInfo().getConfiguration() == null || change.getTaskInfo().getConfiguration().windowConfiguration == null || change.getTaskInfo().getConfiguration().windowConfiguration.getBounds() == null) {
                rectCalculateOutScreenBounds = calculateOutScreenBounds(rectCalculateOutScreenBounds);
            } else {
                Rect bounds = change.getTaskInfo().getConfiguration().windowConfiguration.getBounds();
                TransitionLog.always("Finish panorama enter rect taskBounds:" + bounds + " rect:" + rectCalculateOutScreenBounds);
                rectCalculateOutScreenBounds = calculateOutScreenBounds(bounds);
            }
        }
        Rect rect = rectCalculateOutScreenBounds;
        if (map2 == null || !map2.containsKey(Integer.valueOf(i2))) {
            oplusPanoramaWorkBranchAnimController = this;
            transaction2 = transaction;
            change2 = change;
        } else {
            oplusPanoramaWorkBranchAnimController = this;
            transaction2 = transaction;
            change2 = change;
            oplusPanoramaWorkBranchAnimController.setFlexibleMatrix(transaction2, leash, i2, rect, change2, map2.get(Integer.valueOf(i2)));
        }
        transaction2.setPosition(leash, rect.left, rect.top);
        if (transitions != null) {
            Iterator<Map.Entry<IBinder, TransitionInfo>> it = transitions.getPendingInfos().entrySet().iterator();
            while (it.hasNext()) {
                TransitionInfo value = it.next().getValue();
                if (value != null && value.getDebugId() > transitionInfo.getDebugId()) {
                    TransitionLog.always(" pending trantiontion, old:" + transitionInfo.getDebugId() + ", new =" + value.getDebugId());
                    Iterator it2 = value.getChanges().iterator();
                    while (it2.hasNext()) {
                        if (oplusPanoramaWorkBranchAnimController.isOldFlexibleTask((TransitionInfo.Change) it2.next())) {
                            Rect startAbsBounds = change2.getStartAbsBounds();
                            int i3 = startAbsBounds.left;
                            int i4 = rect.left;
                            if (i3 != i4 || startAbsBounds.right != rect.right) {
                                startAbsBounds.offsetTo(i4, rect.right);
                                TransitionLog.always("Finish panorama update position rect: " + rect);
                            }
                        }
                    }
                }
            }
        }
        hashSetComputeIfAbsent.add(Integer.valueOf(i2));
        TransitionLog.always("Finish panorama transition type: " + i + " set position for flexible task: " + i2 + " rect: " + rect);
    }

    private void setFlexibleTaskScaleIfNeed(SurfaceControl.Transaction transaction, int i, TransitionInfo transitionInfo, HashMap<Integer, Rect> map) {
        Bundle flexibleTaskBundleFromChange;
        if (map == null || transitionInfo == null || transitionInfo.getChanges() == null) {
            return;
        }
        if (i == 5 || i == 7 || i == 8 || (IS_PANORAMA_V3_ENABLE && i == 1)) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                SurfaceControl leash = change.getLeash();
                if (leash != null && leash.isValid() && (flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change)) != null) {
                    TransitionLog.always("OplusPanoramaWorkBranchAnimController: setFlexibleTaskScaleIfNeed change = " + change + ", flexibleBundle = " + flexibleTaskBundleFromChange);
                    ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                    if (taskInfo != null && FlexibleUtils.getFlexibleTaskState(taskInfo) != 0 && taskInfo.getActivityType() != 2) {
                        float f = flexibleTaskBundleFromChange.getFloat(KEY_PANORAMA_FLEXIBLE_MINI_SCALE, 1.0f);
                        int i2 = change.getTaskInfo().taskId;
                        Rect rect = map.get(Integer.valueOf(i2));
                        if (rect != null && rect.isValid()) {
                            transaction.setScale(leash, f, f).setPosition(leash, rect.left, rect.top);
                            TransitionLog.always("OplusPanoramaWorkBranchAnimController: setFlexibleTaskScaleIfNeed taskId = " + i2 + ", scale = " + f);
                        }
                    }
                }
            }
        }
    }

    private void showMinimizedWindow(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, WindowContainerTransaction windowContainerTransaction, int i) {
        SurfaceControl leash;
        Bundle minimizedBundle = getMinimizedBundle(windowContainerTransaction);
        if (minimizedBundle != null && i == 5 && VALUE_MINIMIZED_LAUNCH_FROM_HOT_ZONE.equals(minimizedBundle.getString(KEY_MINIMIZED_LAUNCH_FROM))) {
            int i2 = minimizedBundle.getInt(KEY_MINIMIZED_WINDOW_TASK_ID);
            Rect rect = (Rect) minimizedBundle.getParcelable(KEY_MINIMIZED_LOCATION_RECT, Rect.class);
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo != null && (leash = change.getLeash()) != null && leash.isValid()) {
                    Rect appBounds = taskInfo.getConfiguration().windowConfiguration.getAppBounds();
                    if (i2 == taskInfo.taskId && isValidRect(rect) && isValidRect(appBounds)) {
                        float f = minimizedBundle.getFloat(KEY_MINIMIZED_CORNER_WEIGHT);
                        int i3 = minimizedBundle.getInt(KEY_MINIMIZED_CORNER_RADIUS);
                        float fWidth = rect.width() / appBounds.width();
                        transaction.setCrop(leash, new Rect(0, 0, appBounds.width(), appBounds.height())).setMatrix(leash, fWidth, 0.0f, 0.0f, fWidth).setPosition(leash, rect.left, rect.top).show(leash);
                        ReflectionHelper.setCornerRadiusExt(transaction, leash, i3, f);
                        ReflectionHelper.FlexibleWindowManager_adjustEndAbsForFlexibleMinimize();
                    }
                }
            }
        }
    }

    public void adjustChangeInfo(TransitionInfo.Change change, SurfaceControl.Transaction transaction) {
        SurfaceControl leash;
        if (!isTabletPanoramaWorkEnable() || change == null || transaction == null || (leash = change.getLeash()) == null || !leash.isValid() || !FlexibleTaskTransitionUtils.isFlexibleTask(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change))) {
            return;
        }
        float alpha = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
        TransitionLog.debug("OplusPanoramaWorkBranchAnimController change alpha to " + alpha + " for task: " + change.getTaskInfo().taskId);
        transaction.setAlpha(leash, alpha);
    }

    public float adjustScaleForChange(TransitionInfo transitionInfo, TransitionInfo.Change change, IBinder iBinder) {
        Bundle flexibleTaskBundleFromChange;
        if (!isTabletPanoramaWorkEnable() || !FlexibleTaskTransitionUtils.isFlexibleTaskChange(change)) {
            return 1.0f;
        }
        if ((this.mTransitions.isRemoteOpenRequestedFrom(iBinder, "QuickstepLaunch") || isPanoramaRemoteTransition(transitionInfo)) && (flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change)) != null) {
            return flexibleTaskBundleFromChange.getFloat(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_SCALE, 0.0f);
        }
        return 1.0f;
    }

    public boolean applyFlexibleMatrix4x4ForRotation(SurfaceControl.Transaction transaction) {
        if (!isSupportPanoramaEarStateTiltEffect() || transaction == null || this.mFlexibleTaskMatrix4x4Map.isEmpty()) {
            return false;
        }
        for (Map.Entry<SurfaceControl, float[]> entry : this.mFlexibleTaskMatrix4x4Map.entrySet()) {
            SurfaceControl key = entry.getKey();
            float[] value = entry.getValue();
            if (key != null && key.isValid() && value != null) {
                ReflectionHelper.setTransformationMatrix4x4(transaction, key, value);
            }
        }
        return true;
    }

    public void discardDeferredRecentPanoramaFinishTransaction(IBinder iBinder) {
        SurfaceControl.Transaction transactionRemove;
        if (iBinder == null || (transactionRemove = this.mDeferredRecentPanoramaFinishTransactions.remove(iBinder)) == null) {
            return;
        }
        transactionRemove.close();
    }

    public void fillExtraInfoForRemoteAnimationTargets(ArrayList<RemoteAnimationTarget> arrayList, TransitionInfo transitionInfo) {
        if (!isTabletPanoramaWorkEnable() || transitionInfo == null || arrayList == null || arrayList.size() == 0 || !isPanoramaRemoteTransition(transitionInfo)) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            RemoteAnimationTarget remoteAnimationTarget = arrayList.get(i);
            i++;
            RemoteAnimationTarget remoteAnimationTarget2 = remoteAnimationTarget;
            if (remoteAnimationTarget2 != null) {
                TransitionLog.always("fillExtraInfoForRemoteAnimationTargets for RemoteAnimationTarget: " + remoteAnimationTarget2);
                SharedReflectionHelper.setIsPanoramaRemote(remoteAnimationTarget2, true);
            }
        }
    }

    public void finalizeFlexibleTaskState(Transitions transitions, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, WindowContainerTransaction windowContainerTransaction) {
        if (!isTabletPanoramaWorkEnable() || transitionInfo == null) {
            return;
        }
        updateFlexibleTask(transitions, transitionInfo, transaction, windowContainerTransaction);
        this.mFlexibleTaskValidationMap.remove(Integer.valueOf(transitionInfo.getTrack()));
    }

    public boolean finishTransitionFromRecent(Bundle bundle, IBinder iBinder, SurfaceControl.Transaction transaction) {
        Bundle bundle2;
        if (bundle == null || transaction == null || !isTabletPanoramaWorkEnable()) {
            return false;
        }
        if (iBinder != null) {
            transaction = new SurfaceControl.Transaction();
            stashDeferredRecentPanoramaFinishTransaction(iBinder, transaction);
        }
        ArrayList<FlexibleTransitionInfo> flexibleWrappers = getFlexibleWrappers(bundle);
        int size = flexibleWrappers.size();
        int i = 0;
        while (i < size) {
            FlexibleTransitionInfo flexibleTransitionInfo = flexibleWrappers.get(i);
            i++;
            FlexibleTransitionInfo flexibleTransitionInfo2 = flexibleTransitionInfo;
            SurfaceControl surfaceControl = flexibleTransitionInfo2.taskLeash;
            Rect rect = flexibleTransitionInfo2.endRect;
            if (rect == null || !rect.isValid()) {
                TransitionLog.always("finishTransitionFromRecent endRect is null or invalid, " + rect);
            } else if (surfaceControl == null || !surfaceControl.isValid()) {
                TransitionLog.always("finishTransitionFromRecent taskLeash is null or invalid, " + surfaceControl);
            } else {
                TransitionLog.always("finishTransitionFromRecent taskLeash " + surfaceControl + ", setPosition to [left=" + rect.left + ",top=" + rect.top + "]");
                transaction.setPosition(surfaceControl, (float) rect.left, (float) rect.top);
                if (IS_PANORAMA_V3_ENABLE && (bundle2 = flexibleTransitionInfo2.options) != null) {
                    float f = bundle2.getFloat(KEY_PANORAMA_FLEXIBLE_MINI_SCALE, 1.0f);
                    if (f < 1.0f && f > 0.0f) {
                        transaction.setScale(surfaceControl, f, f);
                        TransitionLog.always("finishTransitionFromRecent taskLeash " + surfaceControl + ", setScale to " + f);
                    }
                }
            }
        }
        return bundle.getBoolean("cancel_to_flexible", false);
    }

    public int getFinishType(WindowContainerTransaction windowContainerTransaction) {
        Object objMethodInvokeOnExt;
        if (windowContainerTransaction == null || (objMethodInvokeOnExt = OplusTransitionReflectionHelper.methodInvokeOnExt(windowContainerTransaction, GET_PANORAMA_TRANSIT_FINISH_TYPE, null, new Object[0])) == null) {
            return -1;
        }
        return ((Integer) objMethodInvokeOnExt).intValue();
    }

    public Bundle getMinimizedBundle(WindowContainerTransaction windowContainerTransaction) {
        if (windowContainerTransaction == null) {
            return null;
        }
        Object objMethodInvokeOnExt = OplusTransitionReflectionHelper.methodInvokeOnExt(windowContainerTransaction, GET_MINIMIZED_BUNDLE, null, new Object[0]);
        if (objMethodInvokeOnExt instanceof Bundle) {
            return (Bundle) objMethodInvokeOnExt;
        }
        return null;
    }

    public HashMap<Integer, Rect> getTaskInfoList(WindowContainerTransaction windowContainerTransaction) {
        Object objMethodInvokeOnExt;
        if (windowContainerTransaction == null || (objMethodInvokeOnExt = OplusTransitionReflectionHelper.methodInvokeOnExt(windowContainerTransaction, GET_FLEXIBLE_TASKINFO_LIST, null, new Object[0])) == null) {
            return null;
        }
        return (HashMap) objMethodInvokeOnExt;
    }

    public int getTransitionInfoFlags(TransitionInfo transitionInfo) {
        Integer num;
        if (!isFunctionEnable() || transitionInfo == null || (num = (Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, GET_FLAGS, null, new Object[0])) == null) {
            return -1;
        }
        return num.intValue();
    }

    public void hookRecentsMerge(TransitionInfo transitionInfo, TransitionInfo transitionInfo2, ArrayList<RemoteAnimationTarget> arrayList) {
        RemoteAnimationTarget animationTargetByChange;
        Bundle bundle;
        if (!isTabletPanoramaWorkEnable() || transitionInfo == null || transitionInfo2 == null || arrayList == null || arrayList.size() == 0) {
            return;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
            if (flexibleTaskBundleFromChange != null && (animationTargetByChange = getAnimationTargetByChange(change, arrayList)) != null && (bundle = (Bundle) OplusTransitionReflectionHelper.methodInvokeOnExt(animationTargetByChange, "getFlexibleTaskBundle", null, new Object[0])) != null) {
                bundle.putAll(flexibleTaskBundleFromChange);
            }
        }
    }

    public void hookSetFlexibleWindowIfNeed(TransitionInfo.Change change, boolean z) {
        if (!isTabletPanoramaWorkEnable() || change == null) {
            return;
        }
        TransitionLog.always("isFlexibleAnimInRecent change:" + change + " needSet:" + z);
        if (isFlexibleAnimInRecent(change.getTaskInfo()) && z) {
            TransitionUtil.setIsFlexibleWindow(true);
        } else {
            TransitionUtil.setIsFlexibleWindow(false);
        }
    }

    public boolean ifMergeIntoRemote(RemoteTransition remoteTransition, TransitionInfo transitionInfo) {
        boolean z = false;
        if (isTabletPanoramaWorkEnable() && remoteTransition != null && transitionInfo != null) {
            if ((reflectPanoramaRemoteFlag() & transitionInfo.getFlags()) != 0 && isLauncherRemoteTransition(remoteTransition)) {
                z = true;
            }
            if (z) {
                TransitionLog.always("merge panorama remote " + transitionInfo.getDebugId() + " into launcher remote " + remoteTransition);
            }
        }
        return z;
    }

    public void initFlexibleTaskMatrix4x4ForRotation(SurfaceControl.Transaction transaction, TransitionInfo transitionInfo) {
        if (transitionInfo == null || transaction == null || !isSupportPanoramaEarStateTiltEffect() || !isRotationChange(transitionInfo)) {
            return;
        }
        clearFlexibleTaskMatrix4x4Map("initFlexibleTaskMatrix4x4ForRotation");
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getMode() == 6 && change.getLeash().isValid() && FlexibleTaskTransitionUtils.isFlexibleTaskChange(change) && change.getTaskInfo() != null && FlexibleUtils.getFlexibleTaskState(change.getTaskInfo()) == 8) {
                Rect bounds = change.getTaskInfo().getConfiguration().windowConfiguration.getBounds();
                float fWidth = bounds.width();
                float fHeight = bounds.height();
                float[] fArrBuildIdentityMatrix4x4 = buildIdentityMatrix4x4();
                ReflectionHelper.composeFlexibleMatrix(AppGlobals.getInitialApplication(), bounds, FLEXIBLE_READY_ROTATE_RADIAN, fWidth, fHeight, fArrBuildIdentityMatrix4x4);
                this.mFlexibleTaskMatrix4x4Map.put(change.getLeash(), fArrBuildIdentityMatrix4x4);
                ReflectionHelper.setTransformationMatrix4x4(transaction, change.getLeash(), fArrBuildIdentityMatrix4x4);
                TransitionLog.always("OplusPanoramaWorkBranchAnimController: initFlexibleTaskMatrix4x4ForRotation setTransformationMatrix4x4 matrix4x4 = " + Arrays.toString(fArrBuildIdentityMatrix4x4));
            }
        }
    }

    public boolean isFlexibleTaskAndHasCaption(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!isTabletPanoramaWorkEnable() || !FlexibleUtils.isFlexibleTaskAndHasCaption(runningTaskInfo)) {
            return false;
        }
        TransitionLog.always("OplusPanoramaWorkBranchAnimController: interceptAbortTransition readyTask is flexibleTask");
        return true;
    }

    public boolean isForceCollectFlexible(TransitionInfo.Change change) {
        Bundle flexibleTaskBundleFromChange;
        return (change == null || change.getTaskInfo() == null || (flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change)) == null || !flexibleTaskBundleFromChange.getBoolean(KEY_PANORAMA_FORCE_COLLECT_FLEXIBLE)) ? false : true;
    }

    public boolean isLauncherRemoteOrRecent(TransitionInfo transitionInfo, Transitions.ActiveTransition activeTransition) {
        if (transitionInfo == null || activeTransition == null) {
            return false;
        }
        return AdaptiveSmoothShellAnimManager.getInstance().isRemoteFrom(activeTransition.mToken, transitionInfo, "QuickstepLaunch") || isPanoramaRemoteTransition(transitionInfo) || (activeTransition.mHandler instanceof RecentsTransitionHandler);
    }

    public boolean isOldFlexibleTask(TransitionInfo.Change change) {
        if (isTabletPanoramaWorkEnable() && change != null && change.getTaskInfo() != null) {
            boolean zIsFlexibleTaskAndHasCaption = FlexibleUtils.isFlexibleTaskAndHasCaption(change.getTaskInfo());
            Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
            boolean z = flexibleTaskBundleFromChange != null ? flexibleTaskBundleFromChange.getBoolean(KEY_NEW_FLEXIBLE_TASK, false) : false;
            if (zIsFlexibleTaskAndHasCaption && !z) {
                return true;
            }
        }
        return false;
    }

    public boolean isOnlyFlexibleCloseAnim(TransitionInfo transitionInfo) {
        if (transitionInfo != null && isTabletPanoramaWorkEnable() && TransitionUtil.isClosingType(transitionInfo.getType()) && transitionInfo.getChanges().size() == 1) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(0);
            if (FlexibleTaskTransitionUtils.isFlexibleTaskChange(change) && TransitionUtil.isClosingMode(change.getMode())) {
                return true;
            }
        }
        return false;
    }

    public boolean isPanoramaFlexibleTaskHasDefaultAnimation(Bundle bundle) {
        return isFoldPanoramaWorkEnable() && bundle != null && bundle.getBoolean(FLEXIBLE_TASK_PANORAMA_ANIMATION);
    }

    public boolean isPanoramaOpenAnimation(TransitionInfo transitionInfo) {
        if (isTabletPanoramaWorkEnable() && TransitionUtil.isOpeningType(transitionInfo.getType())) {
            boolean z = false;
            boolean z2 = false;
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if (isOldFlexibleTask(change)) {
                    if (z) {
                        TransitionLog.always("is Panorame Open Animation");
                        return true;
                    }
                    z2 = true;
                } else if (!TransitionUtil.isOrderOnly(change)) {
                    continue;
                } else {
                    if (z2) {
                        TransitionLog.always("is Panorame Open Animation");
                        return true;
                    }
                    z = true;
                }
            }
        }
        return false;
    }

    public boolean isPanoramaRemoteTransition(TransitionInfo transitionInfo) {
        return (reflectPanoramaRemoteFlag() & transitionInfo.getFlags()) != 0;
    }

    public boolean isPanoramaResidentRemoteFilter(Pair<TransitionFilter, RemoteTransition> pair) {
        Object obj;
        if (pair != null && (obj = pair.first) != null) {
            if ((reflectPanoramaRemoteFlag() & ((TransitionFilter) obj).mFlags) != 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isTogglePanoramaSecondaryDefaultAnim(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        if (isTabletPanoramaWorkEnable() && (getTransitionInfoFlags(transitionInfo) & 128) != 0) {
            if ((reflectPanoramaRemoteFlag() & transitionInfo2.getFlags()) != 0) {
                TransitionLog.always("isTogglePanoramaSecondaryDefaultAnim  not merge anim");
                return true;
            }
        }
        return false;
    }

    public void onRotationAnimationKilled() {
        if (isSupportPanoramaEarStateTiltEffect()) {
            clearFlexibleTaskMatrix4x4Map("onRotationAnimationKilled");
        }
    }

    public void putFlexibleWindowChangeToTopIfNeeded(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, int i2) {
        if (isTabletPanoramaWorkEnable() && FlexibleTaskTransitionUtils.isChangeModeFlexibleTaskChange(change)) {
            int i3 = (i * 4) - i2;
            transaction.setLayer(surfaceControl, i3);
            TransitionLog.always("putFlexibleWindowChangeToTop for " + surfaceControl + " layer " + i3);
        }
    }

    public void setTransitions(@NonNull Transitions transitions) {
        this.mTransitions = transitions;
    }

    public boolean shouldSkipResetFlexibleTaskPosition(TransitionInfo.Change change) {
        if (!IS_PANORAMA_V3_ENABLE || !FlexibleTaskTransitionUtils.isFlexibleTaskChange(change)) {
            return false;
        }
        TransitionLog.always("OplusPanoramaWorkBranchAnimController: shouldResetFlexibleTaskPosition change:" + change);
        return true;
    }

    public boolean shouldSkipSetMatrix(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        return isTabletPanoramaWorkEnable() && transitionInfo != null && change != null && FlexibleTaskTransitionUtils.isFlexibleTask(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change)) && isPanoramaRemoteTransition(transitionInfo);
    }

    public boolean skipDefaultTransitionForFlexibleTask(TransitionInfo transitionInfo, TransitionInfo.Change change, SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, Consumer<WindowAnimation> consumer, ArrayList<WindowAnimation> arrayList2) {
        if (isFoldPanoramaWorkEnable()) {
            return AdaptiveSmoothShellAnimManager.getInstance().skipDefaultTransitionForFlexibleTask(transitionInfo, change, transaction, arrayList, consumer, arrayList2);
        }
        return false;
    }

    public boolean skipMergeIntoRemote(TransitionInfo transitionInfo) {
        Transitions.ActiveTransition activeTransition;
        if (transitionInfo != null && isTabletPanoramaWorkEnable() && (activeTransition = this.mTransitions.getActiveTransition(transitionInfo.getTrack())) != null && activeTransition.mInfo != null) {
            if (isPanoramaRemoteTransition(transitionInfo)) {
                TransitionLog.always("skip PanoramaRemote merge into playing remote");
                return true;
            }
            if (this.mTransitions.isRemoteOpenRequestedFrom(activeTransition.mToken, "QuickstepLaunch") && activeTransition.mInfo.getChanges().size() == 1 && TransitionUtil.isClosingType(transitionInfo.getType()) && transitionInfo.getChanges().size() == 1) {
                TransitionInfo.Change change = (TransitionInfo.Change) activeTransition.mInfo.getChanges().get(0);
                TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(0);
                boolean z = (change.getTaskInfo() == null || change2.getTaskInfo() == null || change.getTaskInfo().taskId != change2.getTaskInfo().taskId) ? false : true;
                if (FlexibleTaskTransitionUtils.isFlexibleTaskChange(change) && FlexibleTaskTransitionUtils.isFlexibleTaskChange(change2) && z) {
                    TransitionLog.always("skip merge into flexible launcher remote");
                    return true;
                }
            }
        }
        return false;
    }

    public boolean skipRotationChangeSetAlphaIfNeed(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        if (!isFoldPanoramaWorkEnable() || change == null || !isRotationChange(transitionInfo) || !FlexibleUtils.isFlexibleTaskAndHasCaption(change.getTaskInfo()) || FlexibleUtils.getFlexibleTaskState(change.getTaskInfo()) != 9) {
            return false;
        }
        TransitionLog.always("skipSetAlphaIfNeed for tiling change: " + change);
        return true;
    }

    public boolean skipSetPosition(TransitionInfo.Change change, TransitionInfo transitionInfo, Transitions.ActiveTransition activeTransition, int i) {
        boolean z = false;
        if (isTabletPanoramaWorkEnable() && transitionInfo != null && change != null && activeTransition != null) {
            boolean zIsLauncherRemoteOrRecent = isLauncherRemoteOrRecent(transitionInfo, activeTransition);
            if ((FlexibleTaskTransitionUtils.isFlexibleTask(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change)) && this.mTransitions.isRemoteOpenRequestedFrom(activeTransition.mToken, "QuickstepLaunch")) || (i == 2 && FlexibleTaskTransitionUtils.isChangeModeFlexibleTaskChange(change) && zIsLauncherRemoteOrRecent)) {
                z = true;
            }
            if (z) {
                TransitionLog.debug("OplusPanoramaWorkBranchAnimController skipSetPosition for change: " + change + " phase: " + i + " isLauncherRemoteOrRecent: " + zIsLauncherRemoteOrRecent);
            }
        }
        return z;
    }

    public void stashDeferredRecentPanoramaFinishTransaction(IBinder iBinder, SurfaceControl.Transaction transaction) {
        SurfaceControl.Transaction transactionPut;
        if (iBinder == null || transaction == null || (transactionPut = this.mDeferredRecentPanoramaFinishTransactions.put(iBinder, transaction)) == null) {
            return;
        }
        transactionPut.close();
    }

    public SurfaceControl.Transaction takeDeferredRecentPanoramaFinishTransaction(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        return this.mDeferredRecentPanoramaFinishTransactions.remove(iBinder);
    }

    public void updateFlexibleTask(Transitions transitions, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, WindowContainerTransaction windowContainerTransaction) {
        OplusPanoramaWorkBranchAnimController oplusPanoramaWorkBranchAnimController;
        Transitions transitions2;
        TransitionInfo transitionInfo2;
        SurfaceControl.Transaction transaction2;
        if (!isTabletPanoramaWorkEnable() || transaction == null || windowContainerTransaction == null || transitionInfo == null) {
            return;
        }
        int finishType = getFinishType(windowContainerTransaction);
        HashMap<Integer, Rect> taskInfoList = getTaskInfoList(windowContainerTransaction);
        HashMap<Integer, Float> taskRadianMap = getTaskRadianMap(windowContainerTransaction);
        if (finishType == -1 || taskInfoList == null) {
            return;
        }
        showMinimizedWindow(transitionInfo, transaction, windowContainerTransaction, finishType);
        setFlexibleTaskScaleIfNeed(transaction, finishType, transitionInfo, taskInfoList);
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change) == null || change.getTaskInfo() == null) {
                oplusPanoramaWorkBranchAnimController = this;
                transitions2 = transitions;
                transitionInfo2 = transitionInfo;
                transaction2 = transaction;
            } else {
                this.hideFlexibleTaskIfNeeded(transaction, finishType, change, FlexibleUtils.getFlexibleTaskState(change.getTaskInfo()));
                oplusPanoramaWorkBranchAnimController = this;
                transitions2 = transitions;
                transitionInfo2 = transitionInfo;
                transaction2 = transaction;
                oplusPanoramaWorkBranchAnimController.setFlexibleTaskPosition(transitions2, transitionInfo2, transaction2, finishType, taskInfoList, change, taskRadianMap);
            }
            this = oplusPanoramaWorkBranchAnimController;
            transitions = transitions2;
            transitionInfo = transitionInfo2;
            transaction = transaction2;
        }
    }

    public void updateFlexibleTask(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, WindowContainerTransaction windowContainerTransaction) {
        updateFlexibleTask(null, transitionInfo, transaction, windowContainerTransaction);
    }
}
