package com.android.wm.shell.transition;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.TransitionAnimation;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.animation.SizeChangeAnimation;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.SchedUtil;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.flexiblewindow.FlexibleWindowTransitionHandler$$ExternalSyntheticLambda3;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.TransitionAnimationHelper;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.animation.MultiSpringAnimation;
import com.oplus.transition.FlexibleTransitionUtils;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.SharedReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionUtils;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DefaultTransitionHandler implements Transitions.TransitionHandler {
    private static final int GC_MODE = 101;
    private static final int MERGE_ANIMATION_DURATION = 400;
    private static final int SIZE_CHANGE_ANIMATION_DURATION = 400;
    private static final String START_TASK_BAR_ANIM = "start_task_bar_anim";
    private final ShellExecutor mAnimExecutor;
    private BackAnimationController.BackTransitionHandler mBackAnimHandler;
    private final Context mContext;
    private final DevicePolicyManager mDevicePolicyManager;
    private final DisplayController mDisplayController;
    private Drawable mEnterpriseThumbnailDrawable;
    final InteractionJankMonitor mInteractionJankMonitor;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private final RootTaskDisplayAreaOrganizer mRootTDAOrganizer;
    private final TransitionAnimationHelper.RoundedContentTracker mRoundedContentBounds;
    private final TransactionPool mTransactionPool;
    private final TransitionAnimation mTransitionAnimation;
    private final ArrayMap<IBinder, ArrayList<WindowAnimation>> mTransitionAnimators = new ArrayMap<>();
    private final ArrayMap<IBinder, Transitions.TransitionFinishCallback> mFinishCallbacks = new ArrayMap<>();
    private final CounterRotatorHelper mRotator = new CounterRotatorHelper();
    private final Rect mInsets = new Rect(0, 0, 0, 0);
    private float mTransitionAnimationScaleSetting = 1.0f;
    private BroadcastReceiver mEnterpriseResourceUpdatedReceiver = new BroadcastReceiver() { // from class: com.android.wm.shell.transition.DefaultTransitionHandler.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getIntExtra("android.app.extra.RESOURCE_TYPE", -1) != 1) {
                return;
            }
            DefaultTransitionHandler.this.updateEnterpriseThumbnailDrawable();
        }
    };
    private final ArrayMap<IBinder, TransitionInfo> mTransitionInfos = new ArrayMap<>();
    private final int mCurrentUserId = UserHandle.myUserId();

    public DefaultTransitionHandler(@NonNull Context context, @NonNull ShellInit shellInit, @NonNull DisplayController displayController, @NonNull DisplayInsetsController displayInsetsController, @NonNull TransactionPool transactionPool, @NonNull ShellExecutor shellExecutor, @NonNull Handler handler, @NonNull ShellExecutor shellExecutor2, @NonNull RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @NonNull InteractionJankMonitor interactionJankMonitor) {
        this.mDisplayController = displayController;
        this.mTransactionPool = transactionPool;
        this.mContext = context;
        this.mMainHandler = handler;
        this.mMainExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
        this.mTransitionAnimation = new TransitionAnimation(context, false, "ShellTransitions");
        this.mDevicePolicyManager = (DevicePolicyManager) context.getSystemService(DevicePolicyManager.class);
        DefaultTransitionHandler$$ExternalSyntheticLambda2 defaultTransitionHandler$$ExternalSyntheticLambda2 = new DefaultTransitionHandler$$ExternalSyntheticLambda2(0);
        defaultTransitionHandler$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(defaultTransitionHandler$$ExternalSyntheticLambda2, this);
        this.mRootTDAOrganizer = rootTaskDisplayAreaOrganizer;
        this.mRoundedContentBounds = new TransitionAnimationHelper.RoundedContentTracker(displayController, displayInsetsController);
        this.mInteractionJankMonitor = interactionJankMonitor;
    }

    private void addBackgroundColor(@NonNull TransitionInfo transitionInfo, int i, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        Color colorValueOf = Color.valueOf(i);
        float[] fArr = {colorValueOf.red(), colorValueOf.green(), colorValueOf.blue()};
        boolean z = false;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            z |= change.getTaskInfo() != null && change.getTaskInfo().getWindowingMode() == 6;
        }
        for (int i2 = 0; i2 < transitionInfo.getRootCount(); i2++) {
            int displayId = transitionInfo.getRoot(i2).getDisplayId();
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("animation-background for #" + transitionInfo.getDebugId()).setCallsite("DefaultTransitionHandler").setColorLayer().setParent(transitionInfo.getRoot(i2).getLeash()).build();
            transaction.setColor(surfaceControlBuild, fArr).setLayer(surfaceControlBuild, -1).show(surfaceControlBuild);
            if (z) {
                try {
                    this.mRootTDAOrganizer.relZToDisplayArea(displayId, surfaceControlBuild, transaction, -1);
                } catch (NoSuchElementException unused) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[5]) {
                        ProtoLogImpl_938057023.wtf(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 12109505223802670L, 1L, Long.valueOf(displayId));
                    }
                }
            }
            transaction2.remove(surfaceControlBuild);
        }
    }

    private Optional<WindowAnimation> attachCrossProfileThumbnailAnimation(@NonNull Consumer<WindowAnimation> consumer, TransitionInfo.Change change, float f) {
        HardwareBuffer hardwareBufferCreateCrossProfileAppsThumbnail;
        Rect endAbsBounds = change.getEndAbsBounds();
        Drawable drawable = change.hasFlags(4096) ? this.mContext.getDrawable(R.drawable.ic_clone_icon_badge) : change.hasFlags(8192) ? this.mEnterpriseThumbnailDrawable : null;
        if (drawable != null && (hardwareBufferCreateCrossProfileAppsThumbnail = this.mTransitionAnimation.createCrossProfileAppsThumbnail(drawable, endAbsBounds)) != null) {
            return startThumbnailAnimation(consumer, change, f, hardwareBufferCreateCrossProfileAppsThumbnail, this.mTransitionAnimation.createCrossProfileAppsThumbnailAnimationLocked(endAbsBounds));
        }
        return Optional.empty();
    }

    private Optional<WindowAnimation> attachThumbnail(@NonNull Consumer<WindowAnimation> consumer, TransitionInfo.Change change, TransitionInfo.AnimationOptions animationOptions, float f) {
        boolean zIsOpeningType = TransitionUtil.isOpeningType(change.getMode());
        boolean zIsClosingType = TransitionUtil.isClosingType(change.getMode());
        if (zIsOpeningType) {
            if (animationOptions.getType() == 12) {
                return attachCrossProfileThumbnailAnimation(consumer, change, f);
            }
            if (animationOptions.getType() == 3) {
                return attachThumbnailAnimation(consumer, change, animationOptions, f);
            }
        } else if (zIsClosingType && animationOptions.getType() == 4) {
            return attachThumbnailAnimation(consumer, change, animationOptions, f);
        }
        return Optional.empty();
    }

    private Optional<WindowAnimation> attachThumbnailAnimation(@NonNull Consumer<WindowAnimation> consumer, TransitionInfo.Change change, TransitionInfo.AnimationOptions animationOptions, float f) {
        return startThumbnailAnimation(consumer, change, f, animationOptions.getThumbnail(), this.mTransitionAnimation.createThumbnailAspectScaleAnimationLocked(change.getEndAbsBounds(), this.mInsets, animationOptions.getThumbnail(), this.mContext.getResources().getConfiguration().orientation, (Rect) null, animationOptions.getTransitionBounds(), animationOptions.getType() == 3));
    }

    private void endAllAnimations(List<WindowAnimation> list, boolean z, @NonNull IBinder iBinder) {
        int i = 1;
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowAnimation windowAnimation = list.get(size);
            if (z && windowAnimation.getAnimator() != null) {
                AdaptiveSmoothShellAnimManager.getInstance().saveIgnoreUpdateToAnimator(windowAnimation.getAnimator(), true);
            }
            if (!AdaptiveSmoothShellAnimManager.getInstance().getSpringSlideAnimationController().endTargetSpringSlideAnim(iBinder, windowAnimation.getAnimator())) {
                ShellExecutor shellExecutor = this.mAnimExecutor;
                DefaultTransitionHandler$$ExternalSyntheticLambda2 defaultTransitionHandler$$ExternalSyntheticLambda2 = new DefaultTransitionHandler$$ExternalSyntheticLambda2(i);
                defaultTransitionHandler$$ExternalSyntheticLambda2.f$0 = windowAnimation;
                VarHandle.storeStoreFence();
                shellExecutor.execute(defaultTransitionHandler$$ExternalSyntheticLambda2);
            }
        }
    }

    private void finishTransition(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (z) {
            this.mInteractionJankMonitor.end(128);
        }
        this.mTransitionAnimators.remove(iBinder);
        this.mFinishCallbacks.remove(iBinder);
        boolean defaultTransitionContinueState = Transitions.getDefaultTransitionContinueState(iBinder);
        TransitionInfo transitionInfoRemove = this.mTransitionInfos.remove(iBinder);
        boolean z2 = (transitionInfo == transitionInfoRemove || transitionInfoRemove != null) && TransitionUtil.isOpeningType(transitionInfo.getType());
        if (!defaultTransitionContinueState || !z2) {
            transitionInfo.releaseAllSurfaces();
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (ShellContinuousTransitionUtils.LOG_DEBUG) {
            TransitionLog.always("DefaultTransitionHandler#onAnimFinish=> transition=" + iBinder + ", backAnimContinue=" + defaultTransitionContinueState + ", callers=" + Debug.getCallers(8));
        }
        SharedReflectionHelper.setBackAnimContinuous(windowContainerTransaction, defaultTransitionContinueState);
        AdaptiveSmoothShellAnimManager.getInstance().removeTransitionBackground(transitionInfo, transaction);
        if (!defaultTransitionContinueState) {
            windowContainerTransaction = null;
        }
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        TransitionJankTracker.getInstance().taskAnimationEnd(true);
        if (this.mTransitionAnimators.isEmpty()) {
            this.mAnimExecutor.execute(new DefaultTransitionHandler$$ExternalSyntheticLambda0());
        }
    }

    @VisibleForTesting
    public static int getRotationAnimationHint(@NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo, @NonNull DisplayController displayController) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7541648108389319031L, 0L, null);
        }
        if (change.getRotationAnimation() == 3) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -318194249311505831L, 0L, null);
            }
            return 3;
        }
        int size = transitionInfo.getChanges().size();
        ActivityManager.RunningTaskInfo runningTaskInfo = null;
        boolean z = false;
        boolean z2 = false;
        int rotationAnimation = 0;
        for (int i = 0; i < size; i++) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change2.getMode() == 6 && change2.getEndRotation() != change2.getStartRotation()) {
                if ((change2.getFlags() & 32) != 0) {
                    if ((change2.getFlags() & 128) != 0) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7261468683300714502L, 0L, null);
                        }
                        z2 = true;
                    }
                    rotationAnimation = change2.getRotationAnimation();
                } else if ((change2.getFlags() & 2) != 0) {
                    if (change2.getRotationAnimation() != 3) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5449828478871288392L, 0L, null);
                        }
                        z2 = true;
                    }
                } else if (change2.getTaskInfo() != null && change2.getTaskInfo().getWindowingMode() != 100 && !FlexibleTaskTransitionUtils.isChangeModeFlexibleTaskChange(change2)) {
                    int rotationAnimation2 = change2.getRotationAnimation();
                    ActivityManager.RunningTaskInfo taskInfo = change2.getTaskInfo();
                    boolean z3 = runningTaskInfo == null;
                    if (z3) {
                        if (rotationAnimation2 == -1 || rotationAnimation2 == 3) {
                            runningTaskInfo = taskInfo;
                        } else {
                            runningTaskInfo = taskInfo;
                            rotationAnimation = rotationAnimation2;
                        }
                    }
                    if (rotationAnimation2 != 3) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -2736282678145239828L, 1L, Long.valueOf(taskInfo.taskId));
                        }
                        z = false;
                    } else if (z3) {
                        z = true;
                    }
                }
            }
        }
        if (z && !z2) {
            DisplayLayout displayLayout = displayController.getDisplayLayout(runningTaskInfo.displayId);
            if (displayLayout.allowSeamlessRotationDespiteNavBarMoving()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 6706234276054184697L, 0L, null);
                }
                return 3;
            }
            int upsideDownRotation = displayLayout.getUpsideDownRotation();
            if (change.getStartRotation() != upsideDownRotation && change.getEndRotation() != upsideDownRotation) {
                if (displayLayout.navigationBarCanMove()) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -2751141420127473180L, 0L, null);
                    }
                    return 3;
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2597835766514531195L, 0L, null);
                    return rotationAnimation;
                }
            } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8225236208583391558L, 0L, null);
            }
        }
        return rotationAnimation;
    }

    private static int getWallpaperTransitType(TransitionInfo transitionInfo) {
        boolean wallPaperChangeRemoved = false;
        boolean z = false;
        boolean z2 = false;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if ((change.getFlags() & 1) != 0 || (2 & change.getFlags()) != 0) {
                if (TransitionUtil.isOpeningType(change.getMode())) {
                    z = true;
                    z2 = true;
                } else if (TransitionUtil.isClosingType(change.getMode())) {
                    wallPaperChangeRemoved = true;
                    z2 = true;
                } else {
                    z2 = true;
                }
            }
        }
        if (!wallPaperChangeRemoved) {
            wallPaperChangeRemoved = AdaptiveSmoothShellAnimManager.getInstance().getWallPaperChangeRemoved(transitionInfo);
        }
        if (z && wallPaperChangeRemoved) {
            return TransitionUtil.isOpeningType(transitionInfo.getType()) ? 4 : 5;
        }
        if (z) {
            return 2;
        }
        if (wallPaperChangeRemoved) {
            return 3;
        }
        return z2 ? 1 : 0;
    }

    public static boolean isActivityLevelOnly(@NonNull TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            if (((TransitionInfo.Change) transitionInfo.getChanges().get(iM)).getActivityComponent() == null) {
                return false;
            }
        }
        return true;
    }

    private boolean isAnimationsDisabledForAnyDisplay(@NonNull TransitionInfo transitionInfo) {
        int rootCount = transitionInfo.getRootCount();
        boolean zIsAnimationsDisabled = false;
        for (int i = 0; i < rootCount; i++) {
            zIsAnimationsDisabled |= this.mDisplayController.isAnimationsDisabled(transitionInfo.getRoot(i).getDisplayId());
        }
        return zIsAnimationsDisabled;
    }

    private boolean isChangeInDiffTask(TransitionInfo transitionInfo) {
        Bundle flexibleTaskBundleFromChange;
        int i;
        Bundle flexibleTaskBundleFromChange2;
        if (transitionInfo == null) {
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change != null && change.getActivityComponent() != null && TransitionUtil.isOpeningMode(change.getMode()) && (flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change)) != null && (i = flexibleTaskBundleFromChange.getInt(FlexibleTaskTransitionUtils.FLEXIBLE_ACTIVITY_PARENT_ID, -1)) != -1) {
                for (int iM2 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM2 >= 0; iM2--) {
                    TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM2);
                    if (change2 != null && change2 != change && change2.getActivityComponent() != null && (flexibleTaskBundleFromChange2 = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change2)) != null) {
                        int i2 = flexibleTaskBundleFromChange2.getInt(FlexibleTaskTransitionUtils.FLEXIBLE_ACTIVITY_PARENT_ID, -1);
                        if (TransitionUtil.isClosingMode(change2.getMode()) && i2 != -1) {
                            if (i2 != i) {
                                z = true;
                            } else {
                                z2 = true;
                            }
                        }
                    }
                }
                if (z && z2) {
                    TransitionLog.always("Change is in different task, and leash should update the scale.");
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isOnlyTranslucent(@NonNull TransitionInfo transitionInfo) {
        int i = 0;
        int i2 = 0;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getMode() != 6) {
                if (!change.hasFlags(4)) {
                    return false;
                }
                if (TransitionUtil.isOpeningType(change.getMode())) {
                    i++;
                } else {
                    i2++;
                }
            }
        }
        return i + i2 > 0;
    }

    public static boolean isSupportedOverrideAnimation(@NonNull TransitionInfo.AnimationOptions animationOptions) {
        int type = animationOptions.getType();
        return type == 1 || type == 2 || type == 3 || type == 4 || type == 11 || type == 12 || type == 14;
    }

    public static boolean isTaskTransition(@NonNull TransitionInfo transitionInfo) {
        if (transitionInfo.getChanges().size() != 2) {
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getTaskInfo() == null) {
                return false;
            }
            int mode = change.getMode();
            z |= mode == 1 || mode == 3;
            z2 |= mode == 2 || mode == 4;
        }
        return z && z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$finishTransition$3() {
        OplusTransitionReflectionHelper.callGcDesupression();
        TransitionAnimationUtil.setAnimationThreadUx(false);
        SchedUtil.setStartWindowUAH(false);
    }

    private /* synthetic */ void lambda$mergeAnimation$4(ArrayList arrayList, IBinder iBinder, TransitionInfo transitionInfo, Transitions.TransitionFinishCallback transitionFinishCallback, WindowAnimation windowAnimation) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        arrayList.remove(windowAnimation);
        if (arrayList.isEmpty()) {
            finishTransition(iBinder, transitionInfo, transitionFinishCallback, true);
        }
    }

    private static /* synthetic */ void lambda$mergeAnimation$5(List list, List list2) {
        list.forEach(new DefaultTransitionHandler$$ExternalSyntheticLambda3(0));
        list2.forEach(new FlexibleWindowTransitionHandler$$ExternalSyntheticLambda3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$1(ArrayList arrayList, IBinder iBinder, TransitionInfo transitionInfo, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, boolean z, WindowAnimation windowAnimation) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        arrayList.remove(windowAnimation);
        if (arrayList.isEmpty()) {
            finishTransition(iBinder, transitionInfo, transitionFinishCallback, transaction, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$2(ArrayList arrayList, IBinder iBinder, ArrayList arrayList2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ValueAnimator animator;
        if (!arrayList.isEmpty()) {
            TransitionAnimationUtil.setAnimationThreadUx(true);
            OplusTransitionReflectionHelper.callGcSupression();
            SchedUtil.setStartWindowUAH(true);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            WindowAnimation windowAnimation = (WindowAnimation) arrayList.get(i);
            if (windowAnimation != null && (animator = windowAnimation.getAnimator()) != null && !AdaptiveSmoothShellAnimManager.getInstance().getSpringSlideAnimationController().startSpringSlideAnimInstead(iBinder, animator)) {
                windowAnimation.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            Object obj = arrayList2.get(i2);
            if (obj instanceof MultiSpringAnimation) {
                ((MultiSpringAnimation) obj).start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startBoundsChangeAnimation$7(Animator animator) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startRotationAnimation$6(ScreenRotationAnimation screenRotationAnimation, SurfaceControl.Transaction transaction, Consumer consumer, WindowAnimation windowAnimation) {
        AdaptiveSmoothShellAnimManager.getInstance().setHdrCaptureSkipTrue();
        screenRotationAnimation.kill(transaction);
        consumer.accept(windowAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startThumbnailAnimation$8(WindowThumbnail windowThumbnail, SurfaceControl.Transaction transaction, Consumer consumer, WindowAnimation windowAnimation) {
        windowThumbnail.destroy(transaction);
        this.mTransactionPool.release(transaction);
        consumer.accept(windowAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Drawable lambda$updateEnterpriseThumbnailDrawable$0() {
        return this.mContext.getDrawable(R.drawable.ic_input_extract_action_previous);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc A[PHI: r2
  0x00bc: PHI (r2v8 android.view.animation.Animation) = (r2v6 android.view.animation.Animation), (r2v9 android.view.animation.Animation) binds: [B:61:0x012c, B:43:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c3  */
    @android.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.animation.Animation loadAnimation(int r18, @android.annotation.NonNull android.window.TransitionInfo r19, @android.annotation.NonNull android.window.TransitionInfo.Change r20, int r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.DefaultTransitionHandler.loadAnimation(int, android.window.TransitionInfo, android.window.TransitionInfo$Change, int, boolean, boolean):android.view.animation.Animation");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        updateEnterpriseThumbnailDrawable();
        this.mContext.registerReceiver(this.mEnterpriseResourceUpdatedReceiver, new IntentFilter("android.app.action.DEVICE_POLICY_RESOURCE_UPDATED"), null, this.mMainHandler);
        TransitionAnimation.initAttributeCache(this.mContext, this.mMainHandler);
        AdaptiveSmoothShellAnimManager.getInstance().registerReceiverForPkgRemoved();
        this.mRoundedContentBounds.init();
    }

    private static boolean shouldAnimateEmbeddedWithParentChange(@NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo) {
        TransitionInfo.Change change2;
        return change.getMode() == 1 && change.hasFlags(512) && change.getParent() != null && (change2 = transitionInfo.getChange(change.getParent())) != null && change2.getMode() == 6 && change2.getParent() == null;
    }

    private boolean shouldSetScaleForFlexibleActivity(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        if (transitionInfo == null || change == null || change.hasAllFlags(1536)) {
            return false;
        }
        if (transitionInfo.getType() == 1) {
            return change.getMode() == 2 || change.getMode() == 1 || change.getMode() == 4;
        }
        if (transitionInfo.getType() == 2) {
            return change.getMode() == 2 || change.getMode() == 6 || change.getMode() == 3;
        }
        return false;
    }

    private Optional<WindowAnimation> startBoundsChangeAnimation(@NonNull SurfaceControl.Transaction transaction, @NonNull TransitionInfo.Change change, @NonNull Consumer<WindowAnimation> consumer, @NonNull ShellExecutor shellExecutor) {
        SizeChangeAnimation sizeChangeAnimation = new SizeChangeAnimation(change.getStartAbsBounds(), change.getEndAbsBounds(), 1.0f, 1.0f);
        sizeChangeAnimation.initialize(change.getLeash(), change.getSnapshot(), transaction);
        ValueAnimator valueAnimatorBuildAnimator = sizeChangeAnimation.buildAnimator(change.getLeash(), change.getSnapshot(), new DefaultTransitionHandler$$ExternalSyntheticLambda3(1));
        valueAnimatorBuildAnimator.setDuration(400L);
        valueAnimatorBuildAnimator.setInterpolator(Interpolators.EMPHASIZED);
        WindowAnimation windowAnimation = new WindowAnimation(change, 0.0f, sizeChangeAnimation.getAnimation(), valueAnimatorBuildAnimator);
        windowAnimation.addFinishCallback(consumer, shellExecutor);
        return Optional.of(windowAnimation);
    }

    private Optional<WindowAnimation> startDisplayMoveAnimation(@NonNull SurfaceControl.Transaction transaction, @NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo, @NonNull Consumer<WindowAnimation> consumer, @NonNull ShellExecutor shellExecutor) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7334968561887230526L, 0L, null);
        }
        return new DisplayMoveAnimation(this.mTransactionPool, this.mDisplayController).startAnimation(transaction, change, transitionInfo, consumer, shellExecutor);
    }

    private Optional<WindowAnimation> startRotationAnimation(SurfaceControl.Transaction transaction, TransitionInfo.Change change, TransitionInfo transitionInfo, int i, int i2, Consumer<WindowAnimation> consumer, boolean z, SurfaceControl.Transaction transaction2) {
        WindowAnimation windowAnimationStartRotationSpringAnimation = AdaptiveSmoothShellAnimManager.getInstance().startRotationSpringAnimation(this.mTransactionPool, change, transitionInfo, i, i2, consumer, z, transaction, transaction2, this.mMainExecutor);
        if (windowAnimationStartRotationSpringAnimation != null) {
            return Optional.of(windowAnimationStartRotationSpringAnimation);
        }
        AdaptiveSmoothShellAnimManager.getInstance().setHdrCaptureSkipFalse();
        ScreenRotationAnimation screenRotationAnimation = new ScreenRotationAnimation(this.mContext, this.mTransactionPool, transaction, change, transitionInfo.getRoot(TransitionUtil.rootIndexFor(change, transitionInfo)).getLeash(), i, i2, transitionInfo, z);
        if (FlexibleTransitionUtils.getFlexibleScenario(AdaptiveSmoothShellAnimManager.getInstance().getTaskAnimExtraBundle(transitionInfo)) == 3) {
            transaction.setCrop(change.getLeash(), new Rect(0, 0, 0, 0));
        }
        DefaultTransitionHandler$$ExternalSyntheticLambda10 defaultTransitionHandler$$ExternalSyntheticLambda10 = new DefaultTransitionHandler$$ExternalSyntheticLambda10();
        defaultTransitionHandler$$ExternalSyntheticLambda10.f$0 = screenRotationAnimation;
        defaultTransitionHandler$$ExternalSyntheticLambda10.f$1 = transaction2;
        defaultTransitionHandler$$ExternalSyntheticLambda10.f$2 = consumer;
        VarHandle.storeStoreFence();
        WindowAnimation windowAnimationBuildAnimation = screenRotationAnimation.buildAnimation(defaultTransitionHandler$$ExternalSyntheticLambda10, this.mTransitionAnimationScaleSetting, this.mMainExecutor);
        if (windowAnimationBuildAnimation != null) {
            return Optional.of(windowAnimationBuildAnimation);
        }
        AdaptiveSmoothShellAnimManager.getInstance().setHdrCaptureSkipTrue();
        screenRotationAnimation.kill(transaction2);
        return Optional.empty();
    }

    private Optional<WindowAnimation> startThumbnailAnimation(@NonNull Consumer<WindowAnimation> consumer, TransitionInfo.Change change, float f, HardwareBuffer hardwareBuffer, Animation animation) {
        if (hardwareBuffer == null || animation == null) {
            return Optional.empty();
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        WindowThumbnail windowThumbnailCreateAndAttach = WindowThumbnail.createAndAttach(change.getLeash(), hardwareBuffer, transactionAcquire);
        DefaultTransitionHandler$$ExternalSyntheticLambda5 defaultTransitionHandler$$ExternalSyntheticLambda5 = new DefaultTransitionHandler$$ExternalSyntheticLambda5();
        defaultTransitionHandler$$ExternalSyntheticLambda5.f$0 = this;
        defaultTransitionHandler$$ExternalSyntheticLambda5.f$1 = windowThumbnailCreateAndAttach;
        defaultTransitionHandler$$ExternalSyntheticLambda5.f$2 = transactionAcquire;
        defaultTransitionHandler$$ExternalSyntheticLambda5.f$3 = consumer;
        VarHandle.storeStoreFence();
        animation.restrictDuration(1500L);
        animation.scaleCurrentDuration(this.mTransitionAnimationScaleSetting);
        return Optional.of(DefaultSurfaceAnimator.buildWindowAnimation(animation, change, windowThumbnailCreateAndAttach.getSurface(), defaultTransitionHandler$$ExternalSyntheticLambda5, this.mTransactionPool, this.mMainExecutor, change.getEndRelOffset(), f, change.getEndAbsBounds(), getRoundedContentBounds(change)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEnterpriseThumbnailDrawable() {
        DevicePolicyResourcesManager resources = this.mDevicePolicyManager.getResources();
        DefaultTransitionHandler$$ExternalSyntheticLambda1 defaultTransitionHandler$$ExternalSyntheticLambda1 = new DefaultTransitionHandler$$ExternalSyntheticLambda1();
        defaultTransitionHandler$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEnterpriseThumbnailDrawable = resources.getDrawable("WORK_PROFILE_ICON", "OUTLINE", "PROFILE_SWITCH_ANIMATION", defaultTransitionHandler$$ExternalSyntheticLambda1);
    }

    public void clear() {
    }

    @Nullable
    public final TransitionAnimationHelper.RoundedContentPerDisplay getRoundedContentBounds(TransitionInfo.Change change) {
        if (change.getTaskInfo() == null && change.getActivityComponent() == null) {
            return null;
        }
        return this.mRoundedContentBounds.forDisplay(change.getEndDisplayId());
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    @Nullable
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        ArrayList<WindowAnimation> arrayList = this.mTransitionAnimators.get(iBinder2);
        TransitionInfo transitionInfo2 = this.mTransitionInfos.get(iBinder2);
        boolean zMergeContinuousBackTransitionIfNeed = AdaptiveSmoothShellAnimManager.getInstance().mergeContinuousBackTransitionIfNeed(iBinder2, transitionInfo2, arrayList, this.mBackAnimHandler, iBinder, transitionInfo);
        if (OplusPanoramaWorkBranchAnimController.getInstance().isTogglePanoramaSecondaryDefaultAnim(transitionInfo2, transitionInfo) || arrayList == null || AdaptiveSmoothShellAnimManager.getInstance().shouldSkipMergeForEncryption(transitionInfo2, transitionInfo)) {
            return;
        }
        AdaptiveSmoothShellAnimManager.getInstance().hookDefaultMerge(transitionInfo2, transitionInfo);
        endAllAnimations(arrayList, zMergeContinuousBackTransitionIfNeed, iBinder2);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        this.mInteractionJankMonitor.cancel(128);
        if (z) {
            ArrayList<WindowAnimation> arrayList = this.mTransitionAnimators.get(iBinder);
            if (arrayList == null) {
                return;
            }
            for (int i = 0; i < arrayList.size(); i++) {
                if (ShellContinuousTransitionUtils.LOG_DEBUG) {
                    TransitionLog.always("DefaultTransitionHandler onTransitionConsumed, finish animations, caller: " + Debug.getCallers(3));
                }
                WindowAnimation windowAnimation = arrayList.get(i);
                ShellExecutor shellExecutor = this.mAnimExecutor;
                Objects.requireNonNull(windowAnimation);
                DefaultTransitionHandler$$ExternalSyntheticLambda2 defaultTransitionHandler$$ExternalSyntheticLambda2 = new DefaultTransitionHandler$$ExternalSyntheticLambda2(1);
                defaultTransitionHandler$$ExternalSyntheticLambda2.f$0 = windowAnimation;
                VarHandle.storeStoreFence();
                shellExecutor.execute(defaultTransitionHandler$$ExternalSyntheticLambda2);
            }
        }
        this.mFinishCallbacks.remove(iBinder);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void setAnimScaleSetting(float f) {
        this.mTransitionAnimationScaleSetting = f;
    }

    public void setBackAnimTransitionHandler(BackAnimationController.BackTransitionHandler backTransitionHandler) {
        this.mBackAnimHandler = backTransitionHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0288  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startAnimation(@android.annotation.NonNull android.os.IBinder r59, @android.annotation.NonNull android.window.TransitionInfo r60, @android.annotation.NonNull android.view.SurfaceControl.Transaction r61, @android.annotation.NonNull android.view.SurfaceControl.Transaction r62, @android.annotation.NonNull com.android.wm.shell.transition.Transitions.TransitionFinishCallback r63) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 2972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.DefaultTransitionHandler.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    private void finishTransition(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        finishTransition(iBinder, transitionInfo, transitionFinishCallback, null, z);
    }

    @Nullable
    private Animation loadAnimation(int i, @NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, int i2, boolean z) {
        return loadAnimation(i, transitionInfo, change, i2, z, false);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @Nullable TransitionInfo transitionInfo, @NonNull TransitionDispatchState transitionDispatchState, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (transitionInfo == null) {
            return false;
        }
        return startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }
}
