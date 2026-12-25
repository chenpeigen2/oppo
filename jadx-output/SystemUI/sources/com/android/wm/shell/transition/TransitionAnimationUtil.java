package com.android.wm.shell.transition;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemProperties;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.activityembedding.OplusEmbedReflectionUtils;
import com.android.wm.shell.common.SchedUtil;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransitionUtil;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.content.OplusIntent;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.transition.OplusShellLightOSTransition;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionUtils;
import com.oplus.util.OplusTypeCastingHelper;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.stream.Stream;
import oplus.content.res.OplusExtraConfiguration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TransitionAnimationUtil {
    private static final int DARK_MODE_STATE_OPEN = 1;
    private static final int FLEXIBLE_WINDOW_NO_SENSIBLE = 1;
    private static final String GET_IS_FROM_HOME = "getIsFromHome";
    private static final String GET_MERGE_SECOND_TASK_ID = "getMergeSecondTaskId";
    private static final String KEY_ANIM_NEED_ROUNDCORNER = "anim_need_roundcorner";
    private static final String KEY_LAUNCH_INSENSIBLE = "androidx.activity.LaunchInsensible";
    private static final String KEY_TF_COMPONENT_NAME = "tf_component_name";
    private static final String LAUNCHER_SHORT_COMP = "com.android.launcher/.Launcher";
    private static final int NIGHT_MODE = 32;
    private static final int NIGHT_MODE_FLAG = 48;
    private static final int OPLUS_FLAG_POCKET_STUDIO_CANVAS = 16384;
    private static final String OPLUS_GET_CPU_CONFIDENTIAL_NODE = "ro.product.cputype";
    private static final String OPLUS_GET_CPU_NODE = "ro.product.oplus.cpuinfo";
    private static final String PKG_HEYTAP_MARKET = "com.heytap.market";
    private static final String PKG_LAUNCHER = "com.android.launcher";
    private static final String SM_6115 = "SM6115";
    private static final String TABLET_FEATURE = "oplus.hardware.type.tablet";
    private static final String TAG = "TransitionAnimationUtil";
    private static final int UIFIRST_OPT_SET_PRIORITY = 512;
    private static final int UIFIRST_PRIORITY_TOP_APP = 167772160;
    private static int sDarkWallpaperState;
    private static volatile Method sGetOplusFlagsMethod;
    private static volatile Method sGetScenarioMethod;
    private static boolean sLOWPLATFORM;
    private static int sMainExecutorTid;
    private static final String FOLD_FEATURE = "oplus.hardware.type.fold";
    private static final boolean IS_FOLD = OplusFeatureConfigManager.getInstance().hasFeature(FOLD_FEATURE);
    private static final boolean IS_TABLET = OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.tablet");
    private static final String FEATURE_FOLD_REMAP_DISPLAY_DISABLED = "oplus.software.fold_remap_display_disabled";
    private static final boolean IS_FLIP = OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_FOLD_REMAP_DISPLAY_DISABLED);

    static {
        sLOWPLATFORM = SystemProperties.get(OPLUS_GET_CPU_NODE).toUpperCase().contains(SM_6115) || SystemProperties.get(OPLUS_GET_CPU_CONFIDENTIAL_NODE).toUpperCase().contains(SM_6115);
        sMainExecutorTid = 0;
        sDarkWallpaperState = 0;
    }

    public static boolean compareInfo(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        int i;
        int iIntValue;
        boolean z;
        int i2;
        if (transitionInfo != null && transitionInfo2 != null) {
            boolean z2 = transitionInfo.getChanges().size() == 1 && ShellContinuousTransitionUtils.isLaunchUnityStartOnly(transitionInfo, null);
            boolean z3 = ((Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, "getIsFromHome", null, new Object[0])).booleanValue() && transitionInfo.getChanges().size() == 1 && !ShellContinuousTransitionUtils.isLaunchUnityStartOnly(transitionInfo, null);
            boolean zIsPredictiveToBackAnimation = ShellContinuousTransitionUtils.isPredictiveToBackAnimation(transitionInfo);
            boolean z4 = ((Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo2, "getIsFromHome", null, new Object[0])).booleanValue() && transitionInfo2.getChanges().size() == 1 && !ShellContinuousTransitionUtils.isLaunchUnityStartOnly(transitionInfo2, null);
            boolean z5 = isOpenContainsBack(transitionInfo) && transitionInfo2.getType() == 2;
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    i = 0;
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) it.next();
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo != null && ((isTranslucentOpenTask(transitionInfo.getType(), taskInfo, change.getFlags()) || isOpenTaskFromLaunchUnityStart(transitionInfo.getType(), taskInfo, z2) || (z3 && taskInfo.getActivityType() != 2)) && isOpeningTypeOrMoveToTop(change))) {
                    i = taskInfo.taskId;
                    break;
                }
                if (taskInfo != null && isChangeTaskFromPredictiveBack(change.getMode(), taskInfo, zIsPredictiveToBackAnimation)) {
                    i = taskInfo.taskId;
                    break;
                }
                if (z5 && taskInfo != null && TransitionUtil.isOpeningMode(change.getMode())) {
                    i = taskInfo.taskId;
                    break;
                }
            }
            Integer num = (Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, GET_MERGE_SECOND_TASK_ID, null, new Object[0]);
            if (num != null) {
                iIntValue = num.intValue();
                ExifInterface$$ExternalSyntheticOutline1.m("hasSameTasksInBothTransition compareInfo, mergeSecondTaskId = ", iIntValue, i, ", activeTaskId = ", TAG);
            } else {
                iIntValue = -1;
            }
            if (i == 0 && iIntValue == -1) {
                i2 = 0;
                if (i == 0) {
                }
            } else {
                Iterator it2 = transitionInfo2.getChanges().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    TransitionInfo.Change change2 = (TransitionInfo.Change) it2.next();
                    ActivityManager.RunningTaskInfo taskInfo2 = change2.getTaskInfo();
                    if (taskInfo2 != null && ("com.android.launcher".equals(getPackageNameFromTaskInfo(taskInfo2)) || isLauncherRootTask(taskInfo2))) {
                        if (isOpeningTypeOrMoveToTop(change2)) {
                            Log.d(TAG, "hasSameTasksInBothTransition compareInfo, isBackToHome = true");
                            z = true;
                            break;
                        }
                    }
                }
                for (TransitionInfo.Change change3 : transitionInfo2.getChanges()) {
                    ActivityManager.RunningTaskInfo taskInfo3 = change3.getTaskInfo();
                    if (taskInfo3 != null && ((isTranslucentOpenTask(transitionInfo2.getType(), taskInfo3, change3.getFlags()) || z) && TransitionUtil.isClosingType(change3.getMode()))) {
                        i2 = taskInfo3.taskId;
                        ExifInterface$$ExternalSyntheticOutline1.m(i2, "hasSameTasks compareInfo, readyTaskId = ", TAG);
                        break;
                    }
                    if (taskInfo3 != null && z4 && zIsPredictiveToBackAnimation && isOpeningTypeOrMoveToTop(change3) && change3.hasFlags(131072)) {
                        Fragment$5$$ExternalSyntheticOutline0.m(taskInfo3.taskId, TAG, new StringBuilder(" next open from launcher in predictive, readyTaskId "));
                        i2 = taskInfo3.taskId;
                        break;
                    }
                }
                i2 = 0;
                if ((i == 0 && i == i2) || (iIntValue != -1 && iIntValue == i2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static float dip2px(float f, Context context) {
        return RowView$$ExternalSyntheticOutline0.m(context, 1, f);
    }

    private static ArrayList<Integer> filterFlexibleTaskIdsForV3(ArrayList<Integer> arrayList, TransitionInfo transitionInfo) {
        if (OplusPanoramaWorkBranchAnimController.isFunctionEnable() && OplusPanoramaWorkBranchAnimController.IS_PANORAMA_V3_ENABLE && arrayList != null && !arrayList.isEmpty() && !transitionInfo.getChanges().isEmpty()) {
            Stream stream = transitionInfo.getChanges().stream();
            OplusPanoramaWorkBranchAnimController oplusPanoramaWorkBranchAnimController = OplusPanoramaWorkBranchAnimController.getInstance();
            Objects.requireNonNull(oplusPanoramaWorkBranchAnimController);
            TransitionAnimationUtil$$ExternalSyntheticLambda1 transitionAnimationUtil$$ExternalSyntheticLambda1 = new TransitionAnimationUtil$$ExternalSyntheticLambda1();
            transitionAnimationUtil$$ExternalSyntheticLambda1.f$0 = oplusPanoramaWorkBranchAnimController;
            VarHandle.storeStoreFence();
            arrayList.removeAll(stream.filter(transitionAnimationUtil$$ExternalSyntheticLambda1).map(new TransitionAnimationUtil$$ExternalSyntheticLambda2()).toList());
        }
        return arrayList;
    }

    public static ComponentName getComponentNameFromChange(TransitionInfo.Change change) {
        if (change == null) {
            return null;
        }
        if (change.getActivityComponent() != null) {
            return change.getActivityComponent();
        }
        if (change.getTaskInfo() != null) {
            return change.getTaskInfo().realActivity != null ? change.getTaskInfo().realActivity : change.getTaskInfo().topActivity;
        }
        Bundle bundleTransitionInfo_Change_PriBundle = OplusEmbedReflectionUtils.TransitionInfo_Change_PriBundle(change);
        if (bundleTransitionInfo_Change_PriBundle != null) {
            return (ComponentName) bundleTransitionInfo_Change_PriBundle.getParcelable(KEY_TF_COMPONENT_NAME, ComponentName.class);
        }
        return null;
    }

    public static int getLastParentTaskIdBeforePip(TransitionInfo transitionInfo) {
        int i;
        if (transitionInfo == null) {
            return -1;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        while (it.hasNext()) {
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) it.next()).getTaskInfo();
            if (taskInfo != null && (i = ((TaskInfo) taskInfo).lastParentTaskIdBeforePip) != -1) {
                return i;
            }
        }
        return -1;
    }

    public static String getMapKeyByComponentAndMode(ComponentName componentName, int i) {
        StringBuilder sb = new StringBuilder();
        if (componentName != null) {
            String shortString = componentName.toShortString();
            if (shortString == null || shortString.isEmpty()) {
                sb.append("unknown_component");
            } else {
                sb.append(shortString);
            }
        } else {
            sb.append("null_component");
        }
        sb.append("_mode_");
        sb.append(i);
        return sb.toString();
    }

    public static int getOplusFlags(Intent intent) throws NoSuchMethodException, SecurityException {
        try {
            Method method = sGetOplusFlagsMethod;
            if (method == null) {
                method = OplusIntent.class.getMethod("getOplusFlags", Intent.class);
                method.setAccessible(true);
                sGetOplusFlagsMethod = method;
            }
            return ((Integer) method.invoke(null, intent)).intValue();
        } catch (Exception e) {
            TransitionLog.e(e, "getOplusFlags: ");
            return 0;
        }
    }

    private static String getPackageName(TransitionInfo.Change change) {
        String packageNameFromChange = getPackageNameFromChange(change);
        if (TextUtils.isEmpty(packageNameFromChange)) {
            Bundle windowInfoBundleFromChange = OplusTransitionReflectionHelper.getWindowInfoBundleFromChange(change);
            packageNameFromChange = "";
            if (windowInfoBundleFromChange != null) {
                return windowInfoBundleFromChange.getString("package_name", "");
            }
        }
        return packageNameFromChange;
    }

    public static String getPackageNameFromChange(TransitionInfo.Change change) {
        ComponentName componentName;
        ComponentName componentName2;
        if (change == null) {
            return "";
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return (taskInfo == null || (componentName2 = ((TaskInfo) taskInfo).baseActivity) == null) ? (taskInfo == null || (componentName = ((TaskInfo) taskInfo).realActivity) == null) ? change.getActivityComponent() != null ? change.getActivityComponent().getPackageName() : "" : componentName.getPackageName() : componentName2.getPackageName();
    }

    public static ArrayList<String> getPackageNameFromTargets(TransitionInfo transitionInfo, boolean z) {
        if (transitionInfo == null) {
            return new ArrayList<>();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (!change.hasFlags(2)) {
                if (change.getTaskInfo() == null && z) {
                    return new ArrayList<>();
                }
                String packageNameFromChange = getPackageNameFromChange(change);
                if (!TextUtils.isEmpty(packageNameFromChange)) {
                    arrayList.add(packageNameFromChange);
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static String getPackageNameFromTaskInfo(TaskInfo taskInfo) {
        ComponentName componentName = taskInfo.baseActivity;
        if (componentName != null) {
            return componentName.getPackageName();
        }
        ComponentName componentName2 = taskInfo.realActivity;
        return componentName2 != null ? componentName2.getPackageName() : "";
    }

    public static int getScenario(Configuration configuration) {
        OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, configuration);
        OplusExtraConfiguration oplusExtraConfiguration = oplusBaseConfiguration != null ? oplusBaseConfiguration.getOplusExtraConfiguration() : null;
        if (oplusExtraConfiguration != null) {
            try {
                Method method = sGetScenarioMethod;
                if (method == null) {
                    Class[] clsArr = new Class[0];
                    method = OplusExtraConfiguration.class.getMethod("getScenario", null);
                    sGetScenarioMethod = method;
                }
                return ((Integer) method.invoke(oplusExtraConfiguration, null)).intValue();
            } catch (Exception e) {
                TransitionLog.e(e, "getScenario: ");
            }
        }
        return 0;
    }

    public static ArrayList<Integer> getTaskIdFromTargets(TransitionInfo transitionInfo) {
        if (transitionInfo == null) {
            return new ArrayList<>();
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getTaskInfo() != null) {
                arrayList.add(Integer.valueOf(change.getTaskInfo().taskId));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static boolean hasLastParentTaskIdBeforePip(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        int lastParentTaskIdBeforePip;
        if (transitionInfo != null && transitionInfo2 != null) {
            ArrayList<Integer> taskIdFromTargets = getTaskIdFromTargets(transitionInfo);
            if (!taskIdFromTargets.isEmpty() && (lastParentTaskIdBeforePip = getLastParentTaskIdBeforePip(transitionInfo2)) != -1 && taskIdFromTargets.contains(Integer.valueOf(lastParentTaskIdBeforePip))) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasSameActivityInBothTransition(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        if (transitionInfo == null || transitionInfo2 == null) {
            return false;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getActivityComponent() != null && change.getAnimationOptions() != null && change.getAnimationOptions().getType() != 1) {
                for (TransitionInfo.Change change2 : transitionInfo2.getChanges()) {
                    if (change2.getActivityComponent() != null && change2.getActivityComponent().equals(change.getActivityComponent()) && change2.getAnimationOptions() != null && change2.getAnimationOptions().getType() != 1 && ((TransitionUtil.isOpeningMode(change2.getMode()) && TransitionUtil.isClosingMode(change.getMode())) || ((TransitionUtil.isClosingMode(change2.getMode()) && TransitionUtil.isOpeningMode(change.getMode())) || (change2.getMode() == 6 && change2.hasFlags(131072) && TransitionUtil.isOpeningMode(change.getMode()))))) {
                        break;
                    }
                }
            }
            return false;
        }
        Log.d(TAG, " hasSameActivityInBothTransition for activeInfo " + transitionInfo + " readyInfo " + transitionInfo2);
        return true;
    }

    public static boolean hasSamePkgNamesInBothTransition(TransitionInfo transitionInfo, TransitionInfo transitionInfo2, boolean z) {
        if (transitionInfo != null && transitionInfo2 != null) {
            ArrayList<String> packageNameFromTargets = getPackageNameFromTargets(transitionInfo, z);
            ArrayList<String> packageNameFromTargets2 = getPackageNameFromTargets(transitionInfo2, z);
            if (!packageNameFromTargets.isEmpty() && !packageNameFromTargets2.isEmpty() && packageNameFromTargets.equals(packageNameFromTargets2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasSameTaskIdInBothTransition(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        if (transitionInfo != null && transitionInfo2 != null) {
            ArrayList<Integer> arrayListFilterFlexibleTaskIdsForV3 = filterFlexibleTaskIdsForV3(getTaskIdFromTargets(transitionInfo), transitionInfo);
            ArrayList<Integer> arrayListFilterFlexibleTaskIdsForV32 = filterFlexibleTaskIdsForV3(getTaskIdFromTargets(transitionInfo2), transitionInfo2);
            if (!arrayListFilterFlexibleTaskIdsForV3.isEmpty() && arrayListFilterFlexibleTaskIdsForV3.equals(arrayListFilterFlexibleTaskIdsForV32)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasSameTaskIdOrMatchInfo(TransitionInfo transitionInfo, TransitionInfo transitionInfo2) {
        if (transitionInfo != null && transitionInfo2 != null) {
            if (hasSameTaskIdInBothTransition(transitionInfo, transitionInfo2)) {
                Log.d(TAG, "hasSameTaskIdOrMatchInfo, sameTaskId = true");
                return true;
            }
            if (compareInfo(transitionInfo, transitionInfo2)) {
                Log.d(TAG, "hasSameTaskIdOrMatchInfo, matchInfo = true");
                return true;
            }
        }
        return false;
    }

    public static boolean isCanvasTask(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo;
        return (change == null || (taskInfo = change.getTaskInfo()) == null || (getOplusFlags(taskInfo.baseIntent) & 16384) == 0) ? false : true;
    }

    public static boolean isChangeTaskFromPredictiveBack(int i, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (!z || runningTaskInfo == null) {
            return false;
        }
        if ((i != 6 && i != 4) || runningTaskInfo.getActivityType() == 2) {
            return false;
        }
        TransitionLog.always("change task from predictive back return to home");
        return true;
    }

    public static boolean isDarkWallpaperOpen() {
        return sDarkWallpaperState == 1;
    }

    public static boolean isFlipDevice() {
        return IS_FLIP;
    }

    public static boolean isFoldDevice() {
        return IS_FOLD;
    }

    private static boolean isLauncherRootTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName;
        if (runningTaskInfo != null && runningTaskInfo.getActivityType() == 2 && runningTaskInfo.parentTaskId <= 0) {
            Intent intent = runningTaskInfo.baseIntent;
            ComponentName component = intent != null ? intent.getComponent() : null;
            if (component != null && "com.android.launcher".equals(component.getPackageName()) && (componentName = runningTaskInfo.topActivity) != null && "com.android.launcher/.Launcher".equals(componentName.flattenToShortString())) {
                TransitionLog.debug("isLauncherRootTask taskInfo = " + runningTaskInfo.taskId);
                return true;
            }
        }
        return false;
    }

    public static boolean isLowPlatform() {
        return sLOWPLATFORM;
    }

    public static boolean isNightMode(Context context) {
        Configuration configuration;
        return (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null || 32 != (configuration.uiMode & 48)) ? false : true;
    }

    public static boolean isNoInsensibleTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Bundle bundleOplusExtraBundle;
        return (runningTaskInfo == null || (bundleOplusExtraBundle = FlexibleUtils.oplusExtraBundle(runningTaskInfo)) == null || (bundleOplusExtraBundle.getInt(KEY_LAUNCH_INSENSIBLE) & 1) == 0) ? false : true;
    }

    public static boolean isOpenContainsBack(TransitionInfo transitionInfo) {
        if (transitionInfo.getType() == 1 && transitionInfo.getChanges().size() == 2) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if (change.getTaskInfo() != null && change.getMode() == 4 && change.getTaskInfo().getActivityType() != 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isOpenTaskFromLaunchUnityStart(int i, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (!z || runningTaskInfo == null || i != 1 || runningTaskInfo.getActivityType() == 2) {
            return false;
        }
        TransitionLog.always("open task from launch unity start");
        return true;
    }

    public static boolean isOpeningTypeOrMoveToTop(TransitionInfo.Change change) {
        if (change == null) {
            return false;
        }
        return TransitionUtil.isOpeningType(change.getMode()) || change.getMode() == 6;
    }

    public static boolean isStartingWindowTransferTransition(TransitionInfo transitionInfo) {
        boolean z = false;
        boolean zHasFlags = false;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            z |= change.getTaskInfo() != null;
            zHasFlags |= change.hasFlags(8);
        }
        return !z && zHasFlags;
    }

    public static boolean isSystemApp(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TransitionConstants.SYSTEM_APPS.contains(str)) {
            return true;
        }
        for (String str2 : TransitionConstants.SYSTEM_APP_PREFIXES) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isTabletDevice() {
        return IS_TABLET;
    }

    public static boolean isTargetNeedRoundCorner(TransitionInfo.Change change) {
        Bundle windowInfoBundleFromChange;
        return (change == null || (windowInfoBundleFromChange = OplusTransitionReflectionHelper.getWindowInfoBundleFromChange(change)) == null || !windowInfoBundleFromChange.getBoolean(KEY_ANIM_NEED_ROUNDCORNER, false)) ? false : true;
    }

    public static boolean isTaskLevelTransition(TransitionInfo transitionInfo) {
        if (transitionInfo == null || transitionInfo.getChanges().isEmpty()) {
            return false;
        }
        return !transitionInfo.getChanges().stream().anyMatch(new TransitionAnimationUtil$$ExternalSyntheticLambda0());
    }

    public static boolean isTranslucentOpenTask(int i, ActivityManager.RunningTaskInfo runningTaskInfo, int i2) {
        return (runningTaskInfo == null || i != 1 || runningTaskInfo.getActivityType() == 2 || (i2 & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$filterFlexibleTaskIdsForV3$1(TransitionInfo.Change change) {
        return Integer.valueOf(change.getTaskInfo().taskId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isTaskLevelTransition$2(TransitionInfo.Change change) {
        return change.getTaskInfo() == null && !change.hasFlags(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAnimationThreadUx$0() {
        setAnimationThreadUx(true, Process.myTid());
        sMainExecutorTid = Process.myTid();
    }

    public static boolean needAdjustAnimSystemApp(String str) {
        return !TextUtils.isEmpty(str) && TransitionConstants.ADJUST_ANIM_SYSTEM_APPS.contains(str);
    }

    public static boolean needShowBackEffect(Context context) {
        return (isNightMode(context) && isDarkWallpaperOpen()) ? false : true;
    }

    public static boolean onlyHasTranslucentActivity(TransitionInfo transitionInfo) {
        if (transitionInfo != null && transitionInfo.getChanges().size() == 1) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(0);
            if (change.getActivityComponent() != null && change.hasFlags(4)) {
                return true;
            }
        }
        return false;
    }

    public static void setAnimationHasRoundedCorners(Animation animation, boolean z) {
        if (animation != null) {
            animation.setHasRoundedCorners(!OplusShellLightOSTransition.IS_LIGHTOS && z);
        }
    }

    public static void setAnimationThreadUx(boolean z, int i) {
        if (i <= 0) {
            return;
        }
        if (i != sMainExecutorTid || z) {
            Trace.traceBegin(32L, KeyguardLogger$$ExternalSyntheticOutline0.m("setAnimationThreadUx tid=", i, " applyToUx=", z));
            SchedUtil.optimizeThreadSched(z, i);
            Trace.traceEnd(32L);
        } else {
            TransitionLog.debug("transition setAnimationThreadUx " + z + " tid:" + i + " return");
        }
    }

    public static boolean shouldLoadCustomAnimation(TransitionInfo.Change change, int i) {
        TransitionInfo.AnimationOptions animationOptions;
        if (change == null) {
            return false;
        }
        String packageName = getPackageName(change);
        if (TransitionConstants.SKIP_OPLUS_ANIM_LIST.contains(packageName)) {
            return true;
        }
        if (TextUtils.isEmpty(packageName) || (animationOptions = change.getAnimationOptions()) == null || animationOptions.getType() != 14 || (TransitionAnimationHelper.getCustomActivityTransition(i, animationOptions) == null && (animationOptions.getAnimations() & (-16777216)) == 16777216)) {
            return false;
        }
        boolean zContains = TransitionConstants.SKIP_CUMSTOM_ANIM_LIST.contains(packageName);
        if (zContains) {
            TransitionLog.w("Skip custom activity animation, packeName:" + packageName);
        }
        return !zContains;
    }

    public static boolean transitionWillAbort(TransitionInfo transitionInfo) {
        return isStartingWindowTransferTransition(transitionInfo) && !AdaptiveSmoothShellAnimManager.getInstance().ignoreAbort(transitionInfo);
    }

    public static void updateDarkWallpaperState(int i) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "updateDarkWallpaperState state = ", TAG);
        sDarkWallpaperState = i;
    }

    public static void setAnimationThreadUx(ShellExecutor shellExecutor) {
        Trace.traceBegin(32L, "setAnimationThreadUx sMainExecutorTid=" + sMainExecutorTid);
        if (sMainExecutorTid > 0) {
            Trace.traceEnd(32L);
        } else {
            shellExecutor.execute(new TransitionAnimationUtil$$ExternalSyntheticLambda3());
            Trace.traceEnd(32L);
        }
    }

    public static void setAnimationThreadUx(boolean z) {
        setAnimationThreadUx(z, Process.myTid());
    }
}
