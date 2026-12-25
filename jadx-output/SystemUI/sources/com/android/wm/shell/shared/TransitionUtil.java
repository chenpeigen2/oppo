package com.android.wm.shell.shared;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Debug;
import android.os.SystemProperties;
import android.util.ArrayMap;
import android.util.Slog;
import android.util.SparseBooleanArray;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticLambda10;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.SharedReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionController;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TransitionUtil {
    public static final int FLAG_CANCEL_RECENT_WHEN_KEYGUARD_IS_LOCK = 536870912;
    public static final int FLAG_IS_DESKTOP_WALLPAPER_ACTIVITY = 268435456;
    public static final int FLAG_IS_DIM_LAYER = 134217728;
    public static final int FLAG_IS_DIVIDER_BAR = 67108864;
    public static final int FLAG_TRANSITION_FINISH_RELEASE = 1073741824;
    private static final String KEY_NEW_FLEXIBLE_TASK = "key_new_flexible_task";
    private static final String TAG = "TransitionUtil";
    public static final int TYPE_SPLIT_SCREEN_DIM_LAYER = 3000;
    private static final int WINDOWING_MODE_ZOOM = 100;
    private static BiConsumer<TransitionInfo.Change, Integer> sAnimLayerZOrderConsumer;
    private static boolean sRemoteContinuous;
    private static boolean sRemoteToRemoteContinuous;
    private static final boolean PANIC_DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final boolean IS_PANORAMA_V3_ENABLE = SystemProperties.getBoolean("persist.oplus.panorama.branch.padnew.enable", true);
    private static boolean sIsFlexibleWindow = false;
    private static Rect sOplusZoomTaskScaleRect = new Rect();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class LeafTaskFilter implements Predicate<TransitionInfo.Change> {
        private final SparseBooleanArray mTaskTargetsWithChildren = new SparseBooleanArray();

        public LeafTaskFilter(TransitionInfo transitionInfo) {
            int i;
            List changes = transitionInfo.getChanges();
            int size = changes.size();
            for (int i2 = 0; i2 < size; i2++) {
                ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) changes.get(i2)).getTaskInfo();
                if (taskInfo != null && taskInfo.hasParentTask() && (i = taskInfo.parentTaskId) != taskInfo.taskId) {
                    this.mTaskTargetsWithChildren.put(i, true);
                }
            }
        }

        @Override // java.util.function.Predicate
        public boolean test(TransitionInfo.Change change) {
            return (change.getTaskInfo() == null || this.mTaskTargetsWithChildren.get(change.getTaskInfo().taskId)) ? false : true;
        }
    }

    public static int calculateAnimLayer(@NonNull TransitionInfo.Change change, int i, int i2, int i3) {
        int i4 = i2 + 1;
        boolean zIsOpeningType = isOpeningType(i3);
        boolean zIsClosingType = isClosingType(i3);
        int mode = change.getMode();
        if (mode == 1 || mode == 3) {
            if (!zIsOpeningType && zIsClosingType) {
                return i4 - i;
            }
        } else if (mode == 2 || mode == 4) {
            if (zIsOpeningType || change.hasFlags(2)) {
                return i4 - i;
            }
        } else if (zIsClosingType || isStationary(change)) {
            return i4 - i;
        }
        return (i4 + i2) - i;
    }

    @SuppressLint({"NewApi"})
    public static SurfaceControl createLeash(TransitionInfo transitionInfo, TransitionInfo.Change change, int i, SurfaceControl.Transaction transaction) {
        if (change.getParent() != null && (change.getFlags() & 2) != 0) {
            return change.getLeash();
        }
        int iRootIndexFor = rootIndexFor(change, transitionInfo);
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName(change.getLeash().toString() + "_transition-leash").setContainerLayer().setHidden(false).setParent(transitionInfo.getRoot(iRootIndexFor).getLeash()).build();
        setupLeash(surfaceControlBuild, change, DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, i), transitionInfo, transaction);
        transaction.reparent(change.getLeash(), surfaceControlBuild);
        transaction.setAlpha(change.getLeash(), 1.0f);
        if (!isDividerBar(change) && (!sRemoteContinuous || isNewFlexibleTaskFromChange(change))) {
            transaction.setPosition(change.getLeash(), 0.0f, 0.0f);
        }
        transaction.setLayer(change.getLeash(), 0);
        boolean zShowChangeLeashIfNeed = showChangeLeashIfNeed(transitionInfo, change, transaction, surfaceControlBuild);
        if (zShowChangeLeashIfNeed) {
            transaction.show(change.getLeash());
        }
        if (PANIC_DEBUG) {
            Slog.d(TAG, "createLeash leashSurface=" + surfaceControlBuild + ", showChangeLeash=" + zShowChangeLeashIfNeed + ", info=" + transitionInfo + ", change=" + change + ", call by=" + Debug.getCallers(10));
        }
        return surfaceControlBuild;
    }

    private static RemoteAnimationTarget getDimLayerTarget(TransitionInfo.Change change, SurfaceControl surfaceControl) {
        return new RemoteAnimationTarget(-1, newModeToLegacyMode(change.getMode()), surfaceControl, false, (Rect) null, (Rect) null, Integer.MAX_VALUE, new Point(0, 0), change.getStartAbsBounds(), change.getStartAbsBounds(), new WindowConfiguration(), true, (SurfaceControl) null, (Rect) null, (ActivityManager.RunningTaskInfo) null, false, 3000);
    }

    private static RemoteAnimationTarget getDividerTarget(TransitionInfo.Change change, SurfaceControl surfaceControl) {
        return new RemoteAnimationTarget(-1, newModeToLegacyMode(change.getMode()), surfaceControl, false, (Rect) null, (Rect) null, Integer.MAX_VALUE, new Point(0, 0), change.getStartAbsBounds(), change.getStartAbsBounds(), new WindowConfiguration(), true, (SurfaceControl) null, (Rect) null, (ActivityManager.RunningTaskInfo) null, false, 2034);
    }

    @NonNull
    public static TransitionInfo.Root getRootFor(@NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo) {
        return transitionInfo.getRoot(rootIndexFor(change, transitionInfo));
    }

    private static boolean hasAnimationInMode(@NonNull TransitionInfo transitionInfo, Predicate<Integer> predicate) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.hasFlags(131072) && predicate.test(Integer.valueOf(change.getMode()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasDisplayChange(@NonNull TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getMode() == 6 && change.hasFlags(32)) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasStationaryOnlyDisplayChange(@NonNull TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getMode() == 6 && change.hasFlags(32) && !isStationary(change)) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasToBackTaskAbove(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        TransitionInfo.Change change2;
        List changes = transitionInfo.getChanges();
        for (int i = 0; i < changes.size() && (change2 = (TransitionInfo.Change) changes.get(i)) != change; i++) {
            if (change2.getMode() == 4 && change2.getTaskInfo() != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAllNoAnimation(TransitionInfo transitionInfo) {
        if (isClosingType(transitionInfo.getType())) {
            return false;
        }
        boolean z = false;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (!isClosingType(change.getMode())) {
                if (change.hasFlags(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION)) {
                    z = true;
                } else if (!isStationary(change) && !change.hasFlags(32768)) {
                    return false;
                }
            }
        }
        return z;
    }

    public static boolean isAllStationary(TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            if (!isStationary((TransitionInfo.Change) transitionInfo.getChanges().get(iM))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isClosingMode(int i) {
        return i == 2 || i == 4;
    }

    public static boolean isClosingType(int i) {
        return i == 2 || i == 4;
    }

    public static boolean isDimLayer(TransitionInfo.Change change) {
        return isNonApp(change) && change.hasFlags(134217728);
    }

    public static boolean isDividerBar(TransitionInfo.Change change) {
        return isNonApp(change) && change.hasFlags(67108864);
    }

    public static boolean isDreamTransition(@NonNull TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getTaskInfo() != null && change.getTaskInfo().topActivityType == 5) {
                return true;
            }
        }
        return false;
    }

    public static boolean isHomeTransitionEndingOnDisplay(@Nullable TransitionInfo transitionInfo, int i) {
        if (transitionInfo != null && transitionInfo.getChanges() != null) {
            for (int i2 = 0; i2 < transitionInfo.getChanges().size(); i2++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i2);
                if (change.getEndDisplayId() == i && change.getTaskInfo() != null && change.getTaskInfo().getActivityType() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isNewFlexibleTaskFromChange(TransitionInfo.Change change) throws NoSuchFieldException {
        if (change == null || !IS_PANORAMA_V3_ENABLE) {
            return false;
        }
        Object value = SharedReflectionHelper.getValue(TransitionInfo.Change.class, change, SharedReflectionHelper.FIELD_FLEXIBLE_TASK_BUNDLE);
        if (value instanceof Bundle) {
            return ((Bundle) value).getBoolean(KEY_NEW_FLEXIBLE_TASK, false);
        }
        return false;
    }

    public static boolean isNonApp(TransitionInfo.Change change) {
        return (change.getTaskInfo() != null || change.hasFlags(2) || change.hasFlags(512)) ? false : true;
    }

    public static boolean isNotGestureBackTransition(@NonNull TransitionInfo transitionInfo) {
        return !hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda10(0));
    }

    public static boolean isOpenOrCloseMode(int i) {
        return isOpeningMode(i) || isClosingMode(i);
    }

    public static boolean isOpeningMode(int i) {
        return i == 1 || i == 3;
    }

    public static boolean isOpeningType(int i) {
        return i == 1 || i == 3 || i == 7 || i == 13;
    }

    public static boolean isOrderOnly(TransitionInfo.Change change) {
        return isStationary(change) && (change.getFlags() & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0;
    }

    public static boolean isRemoteToRecentContinuous() {
        return sRemoteToRemoteContinuous;
    }

    public static boolean isStationary(TransitionInfo.Change change) {
        if (change.getMode() == 6 && (change.getFlags() & 34603008) != 0 && change.getStartAbsBounds().equals(change.getEndAbsBounds())) {
            return (change.getLastParent() == null || change.getLastParent().equals(change.getParent())) && change.getStartRotation() == change.getEndRotation();
        }
        return false;
    }

    public static boolean isWallpaper(TransitionInfo.Change change) {
        return change.getTaskInfo() == null && change.hasFlags(2) && !change.hasFlags(512);
    }

    private static int newModeToLegacyMode(int i) {
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            if (i == 3) {
                return 0;
            }
            if (i != 4) {
                return 2;
            }
        }
        return 1;
    }

    public static RemoteAnimationTarget newSyntheticTarget(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, int i, int i2, boolean z) {
        WindowConfiguration windowConfiguration;
        int i3;
        boolean z2 = true;
        if (runningTaskInfo != null) {
            i3 = runningTaskInfo.taskId;
            z2 = true ^ runningTaskInfo.isRunning;
            windowConfiguration = runningTaskInfo.configuration.windowConfiguration;
        } else {
            windowConfiguration = new WindowConfiguration();
            i3 = -1;
        }
        boolean z3 = z2;
        WindowConfiguration windowConfiguration2 = windowConfiguration;
        Rect bounds = windowConfiguration2.getBounds();
        return new RemoteAnimationTarget(i3, newModeToLegacyMode(i), surfaceControl, z, (Rect) null, new Rect(0, 0, 0, 0), i2, (Point) null, bounds, bounds, windowConfiguration2, z3, (SurfaceControl) null, bounds, runningTaskInfo, false, -1);
    }

    public static RemoteAnimationTarget newTarget(TransitionInfo.Change change, int i, SurfaceControl surfaceControl, boolean z) {
        WindowConfiguration windowConfiguration;
        int i2;
        boolean z2;
        if (isDividerBar(change)) {
            return getDividerTarget(change, surfaceControl);
        }
        if (isDimLayer(change)) {
            return getDimLayerTarget(change, surfaceControl);
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            i2 = taskInfo.taskId;
            boolean z3 = !taskInfo.isRunning;
            windowConfiguration = taskInfo.configuration.windowConfiguration;
            z2 = z3;
        } else {
            windowConfiguration = new WindowConfiguration();
            i2 = -1;
            z2 = true;
        }
        WindowConfiguration windowConfiguration2 = windowConfiguration;
        Rect rect = new Rect(change.getEndAbsBounds());
        rect.offsetTo(change.getEndRelOffset().x, change.getEndRelOffset().y);
        if (windowConfiguration2.getWindowingMode() == 100 && !sOplusZoomTaskScaleRect.isEmpty()) {
            rect.set(sOplusZoomTaskScaleRect);
        }
        RemoteAnimationTarget remoteAnimationTarget = new RemoteAnimationTarget(i2, newModeToLegacyMode(change.getMode()), surfaceControl, z || (change.getFlags() & 4) != 0, (Rect) null, new Rect(0, 0, 0, 0), i, (Point) null, rect, new Rect(change.getEndAbsBounds()), windowConfiguration2, z2, (SurfaceControl) null, new Rect(change.getStartAbsBounds()), taskInfo, change.isAllowEnterPip(), -1);
        remoteAnimationTarget.setWillShowImeOnTarget((change.getFlags() & 2048) != 0);
        remoteAnimationTarget.setRotationChange(change.getEndRotation() - change.getStartRotation());
        remoteAnimationTarget.backgroundColor = change.getBackgroundColor();
        SharedReflectionHelper.setRemoteTaskLeash(remoteAnimationTarget, change.getLeash());
        transferBundleFromChangeToTarget(change, remoteAnimationTarget);
        return remoteAnimationTarget;
    }

    public static boolean notReparentLeash(SurfaceControl surfaceControl, SurfaceControl surfaceControl2) {
        if (surfaceControl == null || surfaceControl2 == null || !surfaceControl.toString().contains("WindowedMagnification") || !surfaceControl2.toString().contains("Transition Root: Task")) {
            return false;
        }
        Slog.d(TAG, "notReparentLeash leash:" + surfaceControl + ", rootLeash: " + surfaceControl2);
        return true;
    }

    public static int rootIndexFor(@NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo) {
        int iFindRootIndex = transitionInfo.findRootIndex(change.getEndDisplayId());
        if (iFindRootIndex >= 0) {
            return iFindRootIndex;
        }
        int iFindRootIndex2 = transitionInfo.findRootIndex(change.getStartDisplayId());
        if (iFindRootIndex2 >= 0) {
            return iFindRootIndex2;
        }
        return 0;
    }

    public static void setIsFlexibleWindow(boolean z) {
        sIsFlexibleWindow = z;
    }

    public static void setOplusZoomTaskScaleRect(Rect rect) {
        sOplusZoomTaskScaleRect.set(rect);
    }

    public static void setRemoteContinuous(boolean z) {
        sRemoteContinuous = z;
    }

    public static void setRemoteToRecentContinuous(boolean z) {
        sRemoteToRemoteContinuous = z;
    }

    public static void setUpSurface(@NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo, int i, @NonNull SurfaceControl.Transaction transaction, boolean z, int i2) {
        SurfaceControl leash = change.getLeash();
        if (skipReparenting(change, transitionInfo)) {
            return;
        }
        boolean z2 = change.getParent() != null;
        TransitionInfo.Root rootFor = getRootFor(change, transitionInfo);
        if (!z2 && !z) {
            transaction.reparent(leash, rootFor.getLeash());
            transaction.setPosition(leash, change.getStartAbsBounds().left - rootFor.getOffset().x, change.getStartAbsBounds().top - rootFor.getOffset().y);
        }
        int iCalculateAnimLayer = calculateAnimLayer(change, i - i2, DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, i2), transitionInfo.getType());
        transaction.setLayer(leash, iCalculateAnimLayer);
        BiConsumer<TransitionInfo.Change, Integer> biConsumer = sAnimLayerZOrderConsumer;
        if (biConsumer != null) {
            biConsumer.accept(change, Integer.valueOf(iCalculateAnimLayer));
        }
    }

    public static void setsAnimLayerZOrderConsumer(BiConsumer<TransitionInfo.Change, Integer> biConsumer) {
        sAnimLayerZOrderConsumer = biConsumer;
    }

    @SuppressLint({"NewApi"})
    private static void setupLeash(@NonNull SurfaceControl surfaceControl, @NonNull TransitionInfo.Change change, int i, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction) {
        boolean zIsOpeningType = isOpeningType(transitionInfo.getType());
        int size = transitionInfo.getChanges().size();
        int mode = change.getMode();
        transaction.reparent(surfaceControl, transitionInfo.getRoot(rootIndexFor(change, transitionInfo)).getLeash());
        Rect endAbsBounds = mode == 1 ? change.getEndAbsBounds() : change.getStartAbsBounds();
        transaction.setPosition(surfaceControl, endAbsBounds.left - transitionInfo.getRoot(r3).getOffset().x, endAbsBounds.top - transitionInfo.getRoot(r3).getOffset().y);
        if (isDividerBar(change)) {
            if (isOpeningType(mode)) {
                transaction.setAlpha(surfaceControl, 0.0f);
            }
            transaction.setPosition(surfaceControl, 0.0f, 0.0f);
            transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
            return;
        }
        if ((change.getFlags() & 2) != 0) {
            if (mode == 1 || mode == 3) {
                transaction.setLayer(surfaceControl, (transitionInfo.getChanges().size() + (-size)) - i);
                return;
            } else {
                transaction.setLayer(surfaceControl, (-size) - i);
                return;
            }
        }
        if (isOpeningType(mode)) {
            if (!zIsOpeningType) {
                transaction.setLayer(surfaceControl, size - i);
                return;
            }
            transaction.setLayer(surfaceControl, (transitionInfo.getChanges().size() + size) - i);
            if ((change.getFlags() & 8) == 0) {
                transaction.setAlpha(surfaceControl, 0.0f);
                return;
            }
            return;
        }
        if (!isClosingType(mode)) {
            transaction.setLayer(surfaceControl, (transitionInfo.getChanges().size() + size) - i);
        } else if (zIsOpeningType) {
            transaction.setLayer(surfaceControl, size - i);
        } else {
            transaction.setLayer(surfaceControl, (transitionInfo.getChanges().size() + size) - i);
        }
    }

    private static boolean showChangeLeashIfNeed(TransitionInfo transitionInfo, TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        if ((transitionInfo.getFlags() & 47360) == 0 || (transitionInfo.getFlags() & 536870912) == 0 || !((transitionInfo.getType() == 3 || transitionInfo.getType() == 2) && change.getMode() == 4)) {
            if ((transitionInfo.getFlags() & 2048) == 0 || change.getTaskInfo() == null || (transitionInfo.getFlags() & 64) == 0 || change.getMode() != 4) {
                return true;
            }
            if (transitionInfo.getType() == 6) {
                transaction.hide(surfaceControl);
            }
            return false;
        }
        if (change.getTaskInfo() != null && change.getTaskInfo().getActivityType() == 2 && hasToBackTaskAbove(transitionInfo, change)) {
            Slog.d(TAG, "need hide launcher under to-back tasks, change=" + change);
            transaction.hide(surfaceControl);
        }
        return false;
    }

    public static boolean skipReparenting(@NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo) {
        if (TransitionInfo.isIndependent(change, transitionInfo) && change.getLeash() != null && change.getLeash().isValid()) {
            return change.hasFlags(32) && isStationary(change) && change.getStartRotation() == change.getEndRotation();
        }
        return true;
    }

    private static void transferBundleFromChangeToTarget(TransitionInfo.Change change, RemoteAnimationTarget remoteAnimationTarget) throws NoSuchFieldException {
        if (change == null || remoteAnimationTarget == null) {
            return;
        }
        Object value = SharedReflectionHelper.getValue(TransitionInfo.Change.class, change, SharedReflectionHelper.FIELD_FLEXIBLE_TASK_BUNDLE);
        Object objMethodInvokeOnExt = SharedReflectionHelper.methodInvokeOnExt(remoteAnimationTarget, SharedReflectionHelper.GET_FLEXIBLE_TASK_BUNDLE, null, new Object[0]);
        if (value == null || objMethodInvokeOnExt == null) {
            return;
        }
        ((Bundle) objMethodInvokeOnExt).putAll((Bundle) value);
    }

    public static void setUpSurface(@NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo, int i, @NonNull SurfaceControl.Transaction transaction) {
        setUpSurface(change, transitionInfo, i, transaction, false, 0);
    }

    public static RemoteAnimationTarget newTarget(TransitionInfo.Change change, int i, boolean z, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, @Nullable ArrayMap<SurfaceControl, SurfaceControl> arrayMap) {
        SurfaceControl surfaceControlCreateLeash = createLeash(transitionInfo, change, i, transaction);
        if (arrayMap != null) {
            arrayMap.put(change.getLeash(), surfaceControlCreateLeash);
        }
        return newTarget(change, i, surfaceControlCreateLeash, z);
    }

    public static RemoteAnimationTarget newTarget(TransitionInfo.Change change, int i, SurfaceControl surfaceControl) {
        return newTarget(change, i, surfaceControl, false);
    }

    public static RemoteAnimationTarget newTarget(TransitionInfo.Change change, int i, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, @Nullable ArrayMap<SurfaceControl, SurfaceControl> arrayMap) {
        return newTarget(change, i, false, transitionInfo, transaction, arrayMap);
    }
}
