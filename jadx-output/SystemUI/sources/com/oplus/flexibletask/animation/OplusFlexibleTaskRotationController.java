package com.oplus.flexibletask.animation;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.SparseArray;
import android.view.Display;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.qs.external.TileLifecycleManager$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.fullscreen.OplusFlexibleWindowAnimationUtils;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.RemoteTransitionHandler;
import com.android.wm.shell.transition.TransitionLog;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.flexibletask.utils.OplusFlexibleRotationHelper;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusFlexibleTaskRotationController implements DisplayController.OnDisplaysChangedListener, Transitions.TransitionObserver, OplusFlexibleRotationSpringAnimation.IFlexibleRotationAnimLifeCycle, DisplayChangeController.OnDisplayChangingListener {
    public static final int ANIM_SPEED_ENHANCE = 0;
    public static final int ANIM_SPEED_MODERATE = 1;
    private static final int DEBUG_CALLER_DEPTH = 5;
    public static final String KEY_FLEXIBLE_ROTATION_FINISH_SWITCH_MINI_STATE_TOKEN = "flexible_rotation_finish_switch_mini_state_token";
    public static final String LAUNCHER_DEBUG_NAME = "QuickstepLaunch";
    public static final String METHOD_WCT_ADD_EXTRA_BUNDLE = "addExtraBundle";
    public static final String METHOD_WCT_IS_FLEXIBLE_ROTATION_ANIM_FINISH = "isFlexibleRotationAnimFinish";
    public static final String METHOD_WCT_SET_FLEXIBLE_ROTATION_ANIM_FINISH = "setFlexibleRotationAnimFinish";
    public static final String REASON_CANCEL_FIX_ROTATION = "cancelFixedRotation";
    public static final String REASON_CANCEL_RESTORE_FLEXIBLE_4_FINISH_FIX_ROTATION = "cancelRestoreFlexible4FinishFixRotation";
    public static final int REASON_CREATE_MIXEDTRANSITION_REMOTE_MERGE_RECENT = 1;
    public static final int REASON_CREATE_MIXEDTRANSITION_START_BY_HOST = 0;
    public static final int REASON_FINISH_ANIMS_CANCEL_FIX_ROTATION = 7;
    public static final int REASON_FINISH_ANIMS_DISPLAY_CHANGE_ABORT = 5;
    public static final int REASON_FINISH_ANIMS_DISPLAY_CHANGE_APPLY = 1;
    public static final int REASON_FINISH_ANIMS_DISPLAY_CHANGE_TO_TILING = 6;
    public static final int REASON_FINISH_ANIMS_FIXROTATION_END = 0;
    public static final int REASON_FINISH_ANIMS_TIME_OUT = 3;
    public static final int REASON_FORCE_FINISH_ANIMS_KEYGUARD_APPEAR = 4;
    public static final int REASON_FORCE_FINISH_ANIMS_SLEEP = 2;
    public static final String REASON_HANDLE_DEFAULT_TRANSITION_FOR_FLEXIBLE = "handleDefaultTransitionForFlexible";
    public static final String REASON_HANDLE_MERGE_RECENTS_FOR_FLEXIBLE = "handleMergeRecentsForFlexible";
    public static final String REASON_HANDLE_RECENT_TO_LAST_TASK = "handleRecentToLastTask";
    public static final int REASON_UNBIND_MIXED_TRANSITION_BY_CLEAN_UP = 2;
    public static final int REASON_UNBIND_MIXED_TRANSITION_BY_SWITCH_NEW = 0;
    public static final int REASON_UNBIND_MIXED_TRANSITION_BY_TIME_OUT = 1;
    private static final int SCENE_AR_REQUEST_OPEN_IN_CONTINUOUS = 1;
    private static final int SCENE_NONE = 0;
    public static final String SETTINGS_APP_LAUNCH_ANIM_SPEED = "setting_app_startup_anim_speed";
    private static final String TAG = "OplusFlexibleTaskRotationController";
    private Transitions.TransitionFinishCallback mActiveFinishCallback;
    private OplusFlexibleRotationBaseMixedTransition mActiveMixedTransition;
    private ShellExecutor mAnimExecutor;
    private int mAnimSpeed;
    private Context mContext;
    private int mCreateMixedTransitionReason;
    private DisplayController mDisplayController;
    private int mFixRotationDisplayId;
    private int mFixRotationStartRotation;
    private boolean mFixRotationStarting;
    private int mFixRotationWillEndRotation;
    private final ArrayList<OplusFlexibleRotationSpringAnimation> mFlexibleRotationAnimations;
    private OplusFlexibleRotationBaseMixedTransition mLastFinishActiveMixedTransition;
    private ShellExecutor mMainExecutor;
    private final ArrayMap<TransitionInfo, ArrayList<TransitionInfo.Change>> mNoUsedByFlexibleRotationAnimChangeMap;
    private int mPlayToFixedRotation;
    private int mSpecialSceneInTransition;
    private ShellTaskOrganizer mTaskOrganizer;
    private TransactionPool mTransactionPool;
    private Transitions mTransitions;
    private boolean mWillDisplayChangeOnFinishFixedRotation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class AnimSpeedSettingsChangeObserver extends ContentObserver {
        public AnimSpeedSettingsChangeObserver() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onChange$0() {
            OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController = OplusFlexibleTaskRotationController.this;
            oplusFlexibleTaskRotationController.mAnimSpeed = oplusFlexibleTaskRotationController.getAppStartUpAnimSpeed();
            LogUtils.i(OplusFlexibleTaskRotationController.TAG, "AnimSpeedSettingsChangeObserver mAnimSpeed=" + OplusFlexibleTaskRotationController.this.mAnimSpeed);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            ShellExecutor shellExecutor = OplusFlexibleTaskRotationController.this.mMainExecutor;
            OplusFlexibleTaskRotationController$$ExternalSyntheticLambda7 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda7 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda7(1);
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oplusFlexibleTaskRotationController$$ExternalSyntheticLambda7);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InstanceHolder {
        private static final OplusFlexibleTaskRotationController INSTANCE = new OplusFlexibleTaskRotationController(0);

        private InstanceHolder() {
        }
    }

    private OplusFlexibleTaskRotationController() {
        this.mNoUsedByFlexibleRotationAnimChangeMap = new ArrayMap<>();
        this.mFlexibleRotationAnimations = new ArrayList<>();
        this.mActiveMixedTransition = null;
        this.mFixRotationStartRotation = -1;
        this.mFixRotationWillEndRotation = -1;
        this.mPlayToFixedRotation = -1;
        this.mFixRotationDisplayId = 0;
        this.mCreateMixedTransitionReason = 0;
        this.mAnimSpeed = 1;
        this.mFixRotationStarting = false;
        this.mWillDisplayChangeOnFinishFixedRotation = false;
        this.mSpecialSceneInTransition = 0;
        this.mLastFinishActiveMixedTransition = null;
    }

    private boolean buildAnimation(@NonNull IBinder iBinder, @NonNull SurfaceControl.Transaction transaction, ArrayList<TransitionInfo.Change> arrayList, @NonNull TransitionInfo transitionInfo, ArraySet<OplusFlexibleRotationSpringAnimation> arraySet, @NonNull SurfaceControl.Transaction transaction2) {
        TransitionInfo transitionInfo2 = transitionInfo;
        int i = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda7 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda7 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda7(i);
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, "buildAnimation=", ",caller=");
        sbM.append(Debug.getCallers(10));
        LogUtils.d(TAG, sbM.toString());
        int size = arrayList.size();
        boolean z = false;
        while (i < size) {
            int i2 = i + 1;
            TransitionInfo.Change change = arrayList.get(i);
            if (change.getTaskInfo() == null) {
                TransitionLog.debug("OplusFlexibleTaskRotationController not flexible task");
            } else {
                OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = new OplusFlexibleRotationSpringAnimation(this.mTransactionPool, change, transitionInfo2.getRoot(TransitionUtil.rootIndexFor(change, transitionInfo2)).getLeash(), transitionInfo2, this.mTransitions, FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change), this.mAnimSpeed, transaction2);
                arraySet.add(oplusFlexibleRotationSpringAnimation);
                if (oplusFlexibleRotationSpringAnimation.buildAnimation(oplusFlexibleTaskRotationController$$ExternalSyntheticLambda7, transaction, transaction2)) {
                    oplusFlexibleRotationSpringAnimation.registerAnimLifeCycle(this);
                    this.mFlexibleRotationAnimations.add(oplusFlexibleRotationSpringAnimation);
                    z = true;
                } else {
                    LogUtils.d(TAG, " buildAnimation failed：" + iBinder);
                }
                transitionInfo2 = transitionInfo;
            }
            i = i2;
        }
        return z;
    }

    private void checkCancelAnimIfNeed(int i) {
        if (this.mWillDisplayChangeOnFinishFixedRotation) {
            this.mWillDisplayChangeOnFinishFixedRotation = false;
            return;
        }
        if (this.mSpecialSceneInTransition == 1) {
            Display display = this.mDisplayController.getDisplay(i);
            if (display == null) {
                LogUtils.e(TAG, "checkCancelAnimIfNeed not valid display for id=" + i);
                return;
            }
            int rotation = display.getRotation();
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(rotation, "checkCancelAnimIfNeed current rotation=", " ,playToRotation=");
            sbM.append(this.mPlayToFixedRotation);
            LogUtils.e(TAG, sbM.toString());
            if (this.mPlayToFixedRotation == rotation || this.mLastFinishActiveMixedTransition == null) {
                return;
            }
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            cancelAndEndAnimationImmediate(REASON_CANCEL_RESTORE_FLEXIBLE_4_FINISH_FIX_ROTATION, transaction, null);
            transaction.apply();
        }
    }

    @ShellMainThread
    private OplusFlexibleRotationBaseMixedTransition createFlexibleRotationMixedTransition(IBinder iBinder, Transitions.TransitionHandler transitionHandler) {
        if (transitionHandler instanceof RecentsTransitionHandler) {
            return new OplusFlexibleRotationRecentsMixedTransition(this.mMainExecutor, iBinder, transitionHandler, this.mCreateMixedTransitionReason);
        }
        if (transitionHandler instanceof RemoteTransitionHandler) {
            return new OplusFlexibleRotationRemoteMixedTransition(this.mMainExecutor, iBinder, transitionHandler);
        }
        return null;
    }

    private void findArOpenRequestInContinuousTransitions(Transitions.ActiveTransition activeTransition, String str) {
        boolean z;
        if (activeTransition.mInfo.getType() == 1) {
            List changes = activeTransition.mInfo.getChanges();
            int size = changes.size() - 1;
            TransitionInfo.Change change = null;
            while (true) {
                if (size < 0) {
                    z = true;
                    break;
                }
                TransitionInfo.Change change2 = (TransitionInfo.Change) changes.get(size);
                if (!isFlexibleFixRotationScene(change2) && (change2.getTaskInfo() == null || !TransitionUtil.isClosingMode(change2.getMode()))) {
                    if (change2.getActivityTransitionInfo() == null) {
                        z = false;
                        break;
                    } else if (change2.getStartRotation() != change2.getEndRotation() && change2.getEndRotation() != -1) {
                        change = change2;
                    }
                }
                size--;
            }
            LogUtils.d(TAG, "findArOpenRequestInContinuousTransitions onlyActivityTargetExcludeFlexibleTask=" + z + " ,diffRotationChange=" + change + " ,reason=" + str);
            if (!z || change == null) {
                return;
            }
            this.mSpecialSceneInTransition = 1;
        }
    }

    private void finishAnimationsInner(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i) {
        LogUtils.d(TAG, " finishAnimationsInner startT=" + transaction + " ,reason=" + i);
        int i2 = 1;
        if (i == 1) {
            OplusFlexibleTaskRotationController$$ExternalSyntheticLambda13 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda13 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda13();
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda13.f$0 = transaction;
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda13.f$1 = transaction2;
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda13.f$2 = i;
            VarHandle.storeStoreFence();
            forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda13);
            return;
        }
        if (i == 2) {
            forAllRotationAnimations(true, new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda14(), true);
            return;
        }
        if (i == 4) {
            OplusFlexibleTaskRotationController$$ExternalSyntheticLambda3 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda3 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda3(i2);
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda3.f$0 = transaction;
            VarHandle.storeStoreFence();
            forAllRotationAnimations(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda3, true);
            return;
        }
        if (i == 5 || i == 6) {
            forAllRotationAnimations(true, new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda14(), true);
        } else {
            if (i != 7) {
                return;
            }
            cancelAndEndAnimationImmediate(REASON_CANCEL_FIX_ROTATION, transaction2, transaction);
        }
    }

    @ShellMainThread
    private void finishFlexibleFixRotationInDisplayChange(TransitionInfo transitionInfo, boolean z, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && !this.mFlexibleRotationAnimations.isEmpty()) {
            if (z && FlexibleTaskTransitionUtils.isDisplayRotationToTiling(transitionInfo)) {
                LogUtils.d(TAG, "finishFlexibleFixRotationInDisplayChange real finishAnimation is rotation to tiling.");
                finishAnimationsInner(transaction, transaction2, 6);
            } else {
                LogUtils.d(TAG, "finishFlexibleFixRotationInDisplayChange real finishAnimation when display change.");
                finishAnimationsInner(transaction, transaction2, 1);
            }
        }
    }

    private boolean forAllRotationAnimations(boolean z, Predicate<OplusFlexibleRotationSpringAnimation> predicate, boolean z2) {
        synchronized (this.mFlexibleRotationAnimations) {
            try {
                int size = this.mFlexibleRotationAnimations.size();
                if (z) {
                    for (int i = size - 1; i >= 0; i--) {
                        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = this.mFlexibleRotationAnimations.get(i);
                        if (oplusFlexibleRotationSpringAnimation != null && ((z2 || !oplusFlexibleRotationSpringAnimation.isFinishingAnim()) && predicate.test(oplusFlexibleRotationSpringAnimation))) {
                            return true;
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < size; i2++) {
                        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation2 = this.mFlexibleRotationAnimations.get(i2);
                        if (oplusFlexibleRotationSpringAnimation2 != null && ((z2 || !oplusFlexibleRotationSpringAnimation2.isFinishingAnim()) && predicate.test(oplusFlexibleRotationSpringAnimation2))) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean forAllRotationAnimationsNonFinishing(boolean z, Predicate<OplusFlexibleRotationSpringAnimation> predicate) {
        return forAllRotationAnimations(z, predicate, false);
    }

    private int getActivityTransitionEndRotation(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        int size = changes.size() - 1;
        TransitionInfo.Change change = null;
        while (true) {
            if (size >= 0) {
                TransitionInfo.Change change2 = (TransitionInfo.Change) changes.get(size);
                if (!isFlexibleFixRotationScene(change2)) {
                    if (change2.getActivityTransitionInfo() == null) {
                        break;
                    }
                    if (change2.getStartRotation() != change2.getEndRotation() && change2.getEndRotation() != -1) {
                        change = change2;
                    }
                }
                size--;
            } else if (change != null) {
                return getToRotationForDefaultTransition(transitionInfo, change);
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAppStartUpAnimSpeed() {
        String string = Settings.Secure.getString(this.mContext.getContentResolver(), "setting_app_startup_anim_speed");
        if (TextUtils.isEmpty(string)) {
            return 1;
        }
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException e) {
            LogUtils.w(TAG, "getAppStartUpAnimSpeed error:" + e);
            return 1;
        }
    }

    public static OplusFlexibleTaskRotationController getInstance() {
        return InstanceHolder.INSTANCE;
    }

    private int getToRotationForDefaultTransition(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        int type = transitionInfo.getType();
        if (type == 2 || type == 4) {
            if (TransitionUtil.isClosingMode(change.getMode())) {
                return change.getEndRotation();
            }
            if (TransitionUtil.isOpeningMode(change.getMode())) {
                return change.getStartRotation();
            }
            return -1;
        }
        if (type != 1 && type != 3) {
            if (type == 6) {
                return change.getEndRotation();
            }
            return -1;
        }
        if (TransitionUtil.isOpeningMode(change.getMode())) {
            return change.getEndRotation();
        }
        if (TransitionUtil.isClosingMode(change.getMode())) {
            return change.getStartRotation();
        }
        return -1;
    }

    @ShellMainThread
    private void handleRemoteOpenMergeRemoteToHome(TransitionInfo transitionInfo, IBinder iBinder, Transitions.ActiveTransition activeTransition, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (TransitionUtil.isOpeningType(transitionInfo.getType()) && TransitionUtil.isOpeningType(activeTransition.mInfo.getType())) {
            boolean zIsRemoteToHomeNotFromLauncher = ShellContinuousTransitionUtils.isRemoteToHomeNotFromLauncher(activeTransition.mInfo, activeTransition.mToken);
            LogUtils.d(TAG, "handleRemoteOpenMergeRemoteToHome playingIsRemoteNotFromLauncher=" + zIsRemoteToHomeNotFromLauncher);
            if (zIsRemoteToHomeNotFromLauncher && this.mActiveMixedTransition == null) {
                requestMixedTransitionForRemoteMerge(null, iBinder, transitionInfo, transaction, transaction2);
            }
        }
    }

    @ShellMainThread
    private void handleRemoteToHomeMergeRemoteOpen(TransitionInfo transitionInfo, IBinder iBinder, Transitions.ActiveTransition activeTransition) {
        boolean zIsRemoteOpenFromLauncher = ShellContinuousTransitionUtils.isRemoteOpenFromLauncher(activeTransition.mInfo, activeTransition.mToken);
        LogUtils.d(TAG, "handleRemoteToHomeMergeRemoteOpen playingIsRemoteOpenFromLauncher=" + zIsRemoteOpenFromLauncher);
        if (zIsRemoteOpenFromLauncher) {
            skipToEndFirstStageAnim(activeTransition.mToken);
        }
    }

    private boolean hasAnyVisibleFlexibleTask(int i) {
        ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
        return shellTaskOrganizer != null && shellTaskOrganizer.hasVisibleFlexibleTasks();
    }

    private boolean hasDisplayRotationChange(TransitionInfo transitionInfo) {
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) it.next();
            if (change.getMode() == 6 && change.hasFlags(32)) {
                int startRotation = change.getStartRotation();
                int endRotation = change.getEndRotation();
                TransitionLog.always("isRotationChange and startRotation: " + startRotation + " endRotation: " + endRotation);
                if (startRotation != endRotation) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean hasNoFinishingFlexibleRotationAnim() {
        return forAllRotationAnimationsNonFinishing(true, (Predicate<OplusFlexibleRotationSpringAnimation>) new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda6(0));
    }

    private boolean isAnimatingInFlexibleFixRotation() {
        return !this.mFlexibleRotationAnimations.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildAnimation$9() {
        LogUtils.d(TAG, "buildAnimation onAnimFinish flexibleRotationAnimations=" + this.mFlexibleRotationAnimations);
        if (isPlayingRotationAnim()) {
            LogUtils.d(TAG, "buildAnimation onAnimFinish has playing rotation anim return.");
        } else {
            if (this.mActiveFinishCallback == null) {
                LogUtils.e(TAG, " buildAnimation onAnimFinish not valid finishCallback!");
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            OplusTransitionReflectionHelper.methodInvokeOnExt(windowContainerTransaction, METHOD_WCT_SET_FLEXIBLE_ROTATION_ANIM_FINISH, new Class[]{Boolean.TYPE}, Boolean.TRUE);
            this.mActiveFinishCallback.onTransitionFinished(windowContainerTransaction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$collectSkipSetPositionTaskIds$17(ArraySet arraySet, OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        arraySet.add(Integer.valueOf(oplusFlexibleRotationSpringAnimation.getTaskId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$handleBindDiedWithRelatedMixedTransition$1(OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition, OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        return oplusFlexibleRotationSpringAnimation.binderDied(oplusFlexibleRotationBaseMixedTransition.mTransition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasNoFinishingFlexibleRotationAnim$5(OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onTransitionBeforeFinishCallback$11(IBinder iBinder, WindowContainerTransaction[] windowContainerTransactionArr, boolean z, SurfaceControl.Transaction transaction, OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        WindowContainerTransaction windowContainerTransactionOnTransitionBeforeFinishCallback = oplusFlexibleRotationSpringAnimation.onTransitionBeforeFinishCallback(iBinder, windowContainerTransactionArr[0], z, transaction);
        if (windowContainerTransactionOnTransitionBeforeFinishCallback == null || windowContainerTransactionOnTransitionBeforeFinishCallback == windowContainerTransactionArr[0]) {
            return;
        }
        windowContainerTransactionArr[0] = windowContainerTransactionOnTransitionBeforeFinishCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTransitionStartResult$0(boolean z, IBinder iBinder) {
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("onTransitionStartResult success=", " ,activeMixed=", z);
        sbM.append(this.mActiveMixedTransition);
        sbM.append(" ,host=");
        sbM.append(iBinder);
        LogUtils.i(TAG, sbM.toString());
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
        if (oplusFlexibleRotationBaseMixedTransition == null || oplusFlexibleRotationBaseMixedTransition.mTransition != iBinder) {
            return;
        }
        if (z) {
            oplusFlexibleRotationBaseMixedTransition.addFlightSubAnimations();
        } else {
            oplusFlexibleRotationBaseMixedTransition.cleanup();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$releaseUnUsedByFlexibleRotationAnims$7(TransitionInfo transitionInfo, OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        return oplusFlexibleRotationSpringAnimation != null && oplusFlexibleRotationSpringAnimation.getInfo() == transitionInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetActiveMixedTransitionIfNeed$10(IBinder iBinder, OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        if (oplusFlexibleRotationSpringAnimation != null && oplusFlexibleRotationSpringAnimation.onHostTransitionFinish(iBinder)) {
            removeFromAnimList(oplusFlexibleRotationSpringAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$skipRotationChangeSetAlphaIfNeed$16(TransitionInfo.Change change, OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        if (oplusFlexibleRotationSpringAnimation.getTaskId() != change.getTaskInfo().getTaskId() || !oplusFlexibleRotationSpringAnimation.hasSnapshotLayer()) {
            return false;
        }
        LogUtils.d(TAG, "skipSetAlphaIfNeed for rotationAnimation hasSnapshotLayer, change: " + change);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimationOrReverseIfNeed$12(boolean[] zArr, int i, SurfaceControl.Transaction transaction, boolean z, SurfaceControl.Transaction transaction2, ArraySet arraySet, OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        zArr[0] = oplusFlexibleRotationSpringAnimation.startOrReverseAnimationIfNeed(i, transaction, z, transaction2, arraySet) | zArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$switchNewActiveTransition$8(OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition, OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        oplusFlexibleRotationSpringAnimation.bindTransition(oplusFlexibleRotationBaseMixedTransition.mTransition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$traverseInfoChanges$6(int i, boolean[] zArr, TransitionInfo.Change change, ArrayList arrayList, OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        if (oplusFlexibleRotationSpringAnimation != null && oplusFlexibleRotationSpringAnimation.getTaskId() == i) {
            if (!oplusFlexibleRotationSpringAnimation.inValidAnimationAndReleaseIfNeed()) {
                zArr[0] = false;
                if (oplusFlexibleRotationSpringAnimation.getChange() != change) {
                    arrayList.add(change);
                    return;
                }
                return;
            }
            this.mFlexibleRotationAnimations.remove(oplusFlexibleRotationSpringAnimation);
            LogUtils.i(TAG, "traverseInfoChanges rotationSpringAnimation=" + oplusFlexibleRotationSpringAnimation + " is invalid will be remove from list");
        }
    }

    private void markActiveTransitionFlags(IBinder iBinder) {
        Transitions.ActiveTransition activeTransition;
        if (isAnimatingInFlexibleFixRotation() && (activeTransition = this.mTransitions.getActiveTransition(iBinder)) != null) {
            activeTransition.mIsFlexibleFixRotationAnimatingOnReadyStage = true;
        }
    }

    private void releaseChangeInfo(TransitionInfo.Change change) {
        change.getLeash().release();
        SurfaceControl snapshot = change.getSnapshot();
        if (snapshot != null) {
            snapshot.release();
        }
    }

    private void removeFromAnimList(OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        synchronized (this.mFlexibleRotationAnimations) {
            try {
                this.mFlexibleRotationAnimations.remove(oplusFlexibleRotationSpringAnimation);
                if (this.mFlexibleRotationAnimations.isEmpty()) {
                    reset();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void reset() {
        LogUtils.d(TAG, "reset.");
        this.mPlayToFixedRotation = -1;
        this.mFixRotationStarting = false;
        this.mLastFinishActiveMixedTransition = null;
        this.mSpecialSceneInTransition = 0;
    }

    @ShellMainThread
    private boolean switchActiveMixedTransitionIfNeed(OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (oplusFlexibleRotationBaseMixedTransition == null) {
            LogUtils.d(TAG, " switchActiveMixedTransitionIfNeed not active mixed transition.");
            return false;
        }
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition2 = this.mActiveMixedTransition;
        if (oplusFlexibleRotationBaseMixedTransition2 != null && ((oplusFlexibleRotationBaseMixedTransition2 == oplusFlexibleRotationBaseMixedTransition || oplusFlexibleRotationBaseMixedTransition2.mTransition == oplusFlexibleRotationBaseMixedTransition.mTransition) && oplusFlexibleRotationBaseMixedTransition2.mWrapFinishCallback == oplusFlexibleRotationBaseMixedTransition.mWrapFinishCallback)) {
            LogUtils.d(TAG, " switchActiveMixedTransitionIfNeed active mixed transition same as new" + oplusFlexibleRotationBaseMixedTransition + " ,callers=" + Debug.getCallers(5));
            return false;
        }
        LogUtils.d(TAG, " switchActiveMixedTransitionIfNeed newMixTransition=" + oplusFlexibleRotationBaseMixedTransition + " ,activeMixedTransition=" + this.mActiveMixedTransition + " ,finishCallback=" + transitionFinishCallback + " ,callers=" + Debug.getCallers(5));
        switchNewActiveTransition(transitionFinishCallback, oplusFlexibleRotationBaseMixedTransition);
        StringBuilder sb = new StringBuilder(" switchActiveMixedTransitionIfNeed final activeMixedTransition=");
        sb.append(this.mActiveMixedTransition);
        LogUtils.d(TAG, sb.toString());
        return true;
    }

    private void switchNewActiveTransition(Transitions.TransitionFinishCallback transitionFinishCallback, OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition) {
        LogUtils.i(TAG, "switchNewActiveTransition newTransition=" + oplusFlexibleRotationBaseMixedTransition + " ,activeMixedTransition=" + this.mActiveMixedTransition + " ,caller=" + Debug.getCaller());
        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda3 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda3 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda3(0);
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda3.f$0 = oplusFlexibleRotationBaseMixedTransition;
        VarHandle.storeStoreFence();
        forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda3);
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition2 = this.mActiveMixedTransition;
        if (oplusFlexibleRotationBaseMixedTransition2 != null && oplusFlexibleRotationBaseMixedTransition2 != oplusFlexibleRotationBaseMixedTransition) {
            oplusFlexibleRotationBaseMixedTransition2.unBindFromHostTransition(oplusFlexibleRotationBaseMixedTransition2.mWrapFinishCallback, 0);
        }
        this.mActiveFinishCallback = transitionFinishCallback;
        this.mActiveMixedTransition = oplusFlexibleRotationBaseMixedTransition;
    }

    @ShellMainThread
    public boolean buildFlexibleTaskRotationAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition, ArraySet<OplusFlexibleRotationSpringAnimation> arraySet, @NonNull SurfaceControl.Transaction transaction2) {
        boolean zSwitchActiveMixedTransitionIfNeed = false;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            return false;
        }
        if (iBinder == null || transitionInfo == null) {
            TransitionLog.always("OplusFlexibleTaskRotationController buildFlexibleTaskRotationAnimation error params=" + iBinder + " ,info=" + transitionInfo);
            return false;
        }
        if (OplusFlexibleRotationHelper.getEndFixedRotationForInfo(transitionInfo) == -1) {
            TransitionLog.debug("OplusFlexibleTaskRotationController buildFlexibleTaskRotationAnimation not fixRotationInfo ,callers=" + Debug.getCallers(5));
            return false;
        }
        ArrayList<TransitionInfo.Change> arrayList = new ArrayList<>();
        ArrayList<TransitionInfo.Change> arrayList2 = new ArrayList<>();
        traverseInfoChanges(transitionInfo, arrayList2, arrayList);
        if (!arrayList.isEmpty()) {
            zSwitchActiveMixedTransitionIfNeed = buildAnimation(iBinder, transaction, arrayList, transitionInfo, arraySet, transaction2);
            if (zSwitchActiveMixedTransitionIfNeed) {
                switchNewActiveTransition(transitionFinishCallback, oplusFlexibleRotationBaseMixedTransition);
            }
        } else if (hasNoFinishingFlexibleRotationAnim()) {
            zSwitchActiveMixedTransitionIfNeed = switchActiveMixedTransitionIfNeed(oplusFlexibleRotationBaseMixedTransition, transitionFinishCallback);
            LogUtils.i(TAG, " buildFlexibleTaskRotationAnimation flexibleRotationAnimations=" + this.mFlexibleRotationAnimations + " ,switched=" + zSwitchActiveMixedTransitionIfNeed);
        }
        if (zSwitchActiveMixedTransitionIfNeed) {
            OplusFlexibleTaskRotationController$$ExternalSyntheticLambda1 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda1 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda1(1);
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda1.f$0 = iBinder;
            VarHandle.storeStoreFence();
            forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda1);
        }
        removeFlexibleFixRotationChangeFromInfo(transitionInfo, arrayList2);
        return zSwitchActiveMixedTransitionIfNeed;
    }

    public void cancelAndEndAnimationImmediate(String str, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("cancelAndEndAnimationImmediate reason=", str, " ,mFlexibleRotationAnimations=");
        sbM.append(this.mFlexibleRotationAnimations);
        LogUtils.d(TAG, sbM.toString());
        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda4 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda4 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda4();
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda4.f$0 = str;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda4.f$1 = transaction;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda4.f$2 = transaction2;
        VarHandle.storeStoreFence();
        forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda4);
        synchronized (this.mFlexibleRotationAnimations) {
            this.mFlexibleRotationAnimations.clear();
        }
    }

    public ArraySet<Integer> collectSkipSetPositionTaskIds() {
        if (this.mFlexibleRotationAnimations.isEmpty()) {
            return null;
        }
        ArraySet<Integer> arraySet = new ArraySet<>();
        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda3 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda3 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda3(2);
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda3.f$0 = arraySet;
        VarHandle.storeStoreFence();
        forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda3);
        return arraySet;
    }

    public boolean enableFlexibleSeamlessTransition(TransitionInfo transitionInfo, IBinder iBinder) {
        if (!FlexibleTaskTransitionUtils.isSupportFlexibleSeamlessTransition(transitionInfo)) {
            return false;
        }
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            return true;
        }
        if (isAnimatingInFlexibleFixRotation()) {
            LogUtils.d(TAG, "enableFlexibleSeamlessTransition current=" + iBinder + "  has flexible fix rotation");
            return false;
        }
        Transitions.ActiveTransition activeTransition = this.mTransitions.getActiveTransition(iBinder);
        if (activeTransition == null || !activeTransition.mIsFlexibleFixRotationAnimatingOnReadyStage) {
            return FlexibleTaskTransitionUtils.getFlexibleSeamlessRotationAnim(transitionInfo) == 1;
        }
        LogUtils.d(TAG, "enableFlexibleSeamlessTransition current=" + iBinder + "  has flexible fix rotation when ready stage.");
        return false;
    }

    public WindowContainerTransaction fillupFinishWctForActiveMerged(WindowContainerTransaction windowContainerTransaction, WindowContainerTransaction windowContainerTransaction2) {
        Integer num;
        if (windowContainerTransaction != null && (num = (Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(windowContainerTransaction, FlexibleTaskTransitionUtils.METHOD_GET_FINISH_TRANSITION_HANDLER_TYPE, null, new Object[0])) != null && num.intValue() > 0) {
            if (windowContainerTransaction2 == null) {
                windowContainerTransaction2 = new WindowContainerTransaction();
            }
            OplusTransitionReflectionHelper.methodInvokeOnExt(windowContainerTransaction2, FlexibleTaskTransitionUtils.METHOD_SET_FINISH_TRANSITION_HANDLER_TYPE, new Class[]{Integer.TYPE}, num);
        }
        return windowContainerTransaction2;
    }

    @ShellMainThread
    public int getAnimSpeed() {
        return this.mAnimSpeed;
    }

    public int getBackgroundColor() {
        return OplusFlexibleWindowAnimationUtils.getBackColor(this.mContext.getResources().getConfiguration().uiMode);
    }

    public int getCurrentDisplayRotation() {
        Display display;
        DisplayController displayController = this.mDisplayController;
        if (displayController == null || (display = displayController.getDisplay(this.mFixRotationDisplayId)) == null) {
            return -1;
        }
        int rotation = display.getRotation();
        LogUtils.d(TAG, "getCurrentDisplayRotation current display rotation=" + rotation);
        return rotation;
    }

    @ShellMainThread
    public int getFixRotationFlexibleTaskCount(TransitionInfo transitionInfo, Transitions.ActiveTransition activeTransition) {
        int i = 0;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || !this.mFixRotationStarting) {
            return 0;
        }
        if (transitionInfo != null && activeTransition != null && transitionInfo.getChanges() != null) {
            if (activeTransition.mHandler instanceof RecentsTransitionHandler) {
                return 0;
            }
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if (change != null && change.getTaskInfo() != null && change.getMode() == 6) {
                    Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
                    if (FlexibleTaskTransitionUtils.isFlexibleFixRotationScene(flexibleTaskBundleFromChange) && FlexibleTaskTransitionUtils.isFlexibleTask(flexibleTaskBundleFromChange)) {
                        i++;
                    }
                }
            }
            LogUtils.d(TAG, "getFixRotationFlexibleTaskCount fixRotationFlexibleTaskCount=" + i);
        }
        return i;
    }

    @ShellMainThread
    public int getRecentStartRotation() {
        if (isPlayingRotationAnim()) {
            LogUtils.d(TAG, " getRecentStartRotation isPlayingRotationAnim playToFixedRotation=" + this.mPlayToFixedRotation);
            int i = this.mPlayToFixedRotation;
            if (i != -1) {
                return i;
            }
        }
        int currentDisplayRotation = getCurrentDisplayRotation();
        return currentDisplayRotation != -1 ? currentDisplayRotation : this.mFixRotationStartRotation;
    }

    public Transitions getTransitions() {
        return this.mTransitions;
    }

    public boolean handleBindDiedWithRelatedMixedTransition(OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition) {
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || oplusFlexibleRotationBaseMixedTransition == null) {
            return false;
        }
        LogUtils.d(TAG, " unBindAndRemoveFlexibleRotationAnimIfNeed mixedTransition=" + oplusFlexibleRotationBaseMixedTransition + " ,active=" + this.mActiveMixedTransition);
        if (oplusFlexibleRotationBaseMixedTransition.mWrapFinishCallback == this.mActiveFinishCallback) {
            this.mActiveFinishCallback = null;
        }
        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda2 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda2 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda2(1);
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda2.f$0 = oplusFlexibleRotationBaseMixedTransition;
        VarHandle.storeStoreFence();
        return forAllRotationAnimationsNonFinishing(true, (Predicate<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda2);
    }

    @ShellMainThread
    public void handleBinderDied(IBinder iBinder) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, " handleBinderDied transition=", " ,active=");
            sbM.append(this.mActiveMixedTransition);
            LogUtils.d(TAG, sbM.toString());
            OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
            if (oplusFlexibleRotationBaseMixedTransition != null && oplusFlexibleRotationBaseMixedTransition.mTransition == iBinder) {
                oplusFlexibleRotationBaseMixedTransition.handleBinderDied(iBinder);
                this.mActiveMixedTransition = null;
            }
        }
    }

    @ShellMainThread
    public void handleDefaultTransitionForFlexibleFixRotation(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        SurfaceControl.Transaction transaction2;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || transitionInfo == null || this.mFlexibleRotationAnimations.isEmpty()) {
            return;
        }
        int activityTransitionEndRotation = getActivityTransitionEndRotation(transitionInfo);
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(activityTransitionEndRotation, "forceEndFlexibleFixRotationIfNeed cancelToFixRotation=", " ,playingRotation=");
        sbM.append(this.mPlayToFixedRotation);
        sbM.append(" ,active=");
        sbM.append(this.mActiveMixedTransition);
        LogUtils.d(TAG, sbM.toString());
        if (activityTransitionEndRotation == -1 || activityTransitionEndRotation == this.mPlayToFixedRotation) {
            return;
        }
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
        if (oplusFlexibleRotationBaseMixedTransition != null && (transaction2 = oplusFlexibleRotationBaseMixedTransition.mFinishT) != null) {
            transaction = transaction2;
        }
        cancelAndEndAnimationImmediate(REASON_HANDLE_DEFAULT_TRANSITION_FOR_FLEXIBLE, transaction, null);
    }

    @ShellMainThread
    public void handleFlexibleRotationOnAbortIfNeed(@NonNull Transitions.ActiveTransition activeTransition) {
        TransitionInfo transitionInfo;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || (transitionInfo = activeTransition.mInfo) == null || transitionInfo.getChanges().isEmpty()) {
            return;
        }
        findArOpenRequestInContinuousTransitions(activeTransition, "handleFlexibleRotationOnAbortIfNeed");
    }

    @ShellMainThread
    public Transitions.TransitionFinishCallback handleMergeRecentsForFlexible(IBinder iBinder, TransitionInfo transitionInfo, IBinder iBinder2, int i, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, SurfaceControl.Transaction transaction3, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Transitions.TransitionFinishCallback transitionFinishCallbackRequestMixedTransitionForRecentMerge;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            return null;
        }
        LogUtils.i(TAG, "handleMergeRecentsForFlexible active=" + this.mActiveMixedTransition);
        if (this.mActiveMixedTransition == null) {
            transitionFinishCallbackRequestMixedTransitionForRecentMerge = requestMixedTransitionForRecentMerge(null, iBinder, transitionInfo, transaction, transaction3, transitionFinishCallback);
            if (transitionFinishCallbackRequestMixedTransitionForRecentMerge == null) {
                LogUtils.d(TAG, "handleMergeRecentsForFlexible mergeInfo not flexible rotation scene info=" + transitionInfo);
                return null;
            }
        } else {
            transitionFinishCallbackRequestMixedTransitionForRecentMerge = null;
        }
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
        if (oplusFlexibleRotationBaseMixedTransition != null && oplusFlexibleRotationBaseMixedTransition.mMixedType == 1) {
            Transitions.TransitionFinishCallback transitionFinishCallbackHandleMergeRecentsForFlexible = oplusFlexibleRotationBaseMixedTransition.handleMergeRecentsForFlexible(iBinder, transitionInfo, iBinder2, i, transaction, transaction2, transaction3, transitionFinishCallback);
            return transitionFinishCallbackHandleMergeRecentsForFlexible != null ? transitionFinishCallbackHandleMergeRecentsForFlexible : transitionFinishCallbackRequestMixedTransitionForRecentMerge;
        }
        LogUtils.d(TAG, "handleMergeRecentsForFlexible active not recent, cur=" + this.mActiveMixedTransition);
        return null;
    }

    @ShellMainThread
    public void handleMergeRemoteForFlexible(IBinder iBinder, TransitionInfo transitionInfo, IBinder iBinder2, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && transitionInfo != null) {
            LogUtils.d(TAG, "handleMergeRemoteForFlexible mergeTarget=" + iBinder + " ,mergeInfo=" + transitionInfo + " ,mergedBinder:" + iBinder2);
            Transitions.ActiveTransition activeTransition = this.mTransitions.getActiveTransition(transitionInfo.getTrack());
            if (activeTransition == null || activeTransition.mInfo == null || activeTransition.mToken != iBinder2 || !TransitionUtil.isOpenOrCloseMode(transitionInfo.getType())) {
                return;
            }
            if (ShellContinuousTransitionUtils.isRemoteOpenFromLauncher(transitionInfo, iBinder)) {
                handleRemoteOpenMergeRemoteToHome(transitionInfo, iBinder, activeTransition, transaction, transaction2);
            } else if (ShellContinuousTransitionUtils.isRemoteToHomeNotFromLauncher(transitionInfo, iBinder)) {
                handleRemoteToHomeMergeRemoteOpen(transitionInfo, iBinder, activeTransition);
            }
        }
    }

    @ShellMainThread
    public void handleRecentCancel(IBinder iBinder, boolean z, boolean z2, String str) {
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || iBinder == null || this.mActiveMixedTransition == null) {
            return;
        }
        LogUtils.d(TAG, "handleRecentCancel host=" + iBinder + " ,toHome=" + z + " ,reason=" + str + " ,active=" + this.mActiveMixedTransition);
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
        if (oplusFlexibleRotationBaseMixedTransition.mMixedType == 1 && oplusFlexibleRotationBaseMixedTransition.mTransition == iBinder) {
            oplusFlexibleRotationBaseMixedTransition.handleRecentCancel(iBinder, z, z2, str);
        }
    }

    @ShellMainThread
    public void handleTransitionFinish(IBinder iBinder, boolean z, boolean z2, @NonNull WindowContainerTransaction windowContainerTransaction, @NonNull SurfaceControl.Transaction transaction) {
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition;
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && (oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition) != null) {
            if (oplusFlexibleRotationBaseMixedTransition.mTransition == iBinder) {
                oplusFlexibleRotationBaseMixedTransition.handleTransitionFinish(z, z2, windowContainerTransaction, transaction);
                return;
            }
            LogUtils.d(TAG, " handleTransitionFinish active not same as host, cur=" + this.mActiveMixedTransition + " ,host=" + iBinder);
        }
    }

    @ShellMainThread
    public boolean hasActiveRecentsFlexibleFixRotation(IBinder iBinder) {
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
        return oplusFlexibleRotationBaseMixedTransition != null && oplusFlexibleRotationBaseMixedTransition.mMixedType == 1 && oplusFlexibleRotationBaseMixedTransition.mTransition == iBinder;
    }

    public void initOnce(Context context, DisplayController displayController, TransactionPool transactionPool, Transitions transitions) {
        this.mContext = context;
        this.mDisplayController = displayController;
        this.mTransitions = transitions;
        this.mMainExecutor = transitions.getMainExecutor();
        this.mAnimExecutor = transitions.getAnimExecutor();
        this.mTransactionPool = transactionPool;
        this.mTaskOrganizer = transitions.getShellTaskOrganizer();
        this.mDisplayController.addDisplayWindowListener(this);
        this.mDisplayController.addDisplayChangingController(this);
        transitions.registerObserver(this);
        this.mAnimSpeed = getAppStartUpAnimSpeed();
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("setting_app_startup_anim_speed"), false, new AnimSpeedSettingsChangeObserver());
    }

    public boolean isFlexibleFixRotationScene(TransitionInfo.Change change) {
        return OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && change != null && FlexibleTaskTransitionUtils.isFlexibleFixRotationScene(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
    }

    public boolean isFlexibleRotationAnimRequestFinish(WindowContainerTransaction windowContainerTransaction) {
        Boolean bool;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || windowContainerTransaction == null || (bool = (Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(windowContainerTransaction, METHOD_WCT_IS_FLEXIBLE_ROTATION_ANIM_FINISH, null, new Object[0])) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isPlayingRotationAnim() {
        return forAllRotationAnimationsNonFinishing(true, (Predicate<OplusFlexibleRotationSpringAnimation>) new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda6(1));
    }

    @ShellMainThread
    public void notifyRecentsTransitionScene(int i, IBinder iBinder, SurfaceControl.Transaction transaction) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
            if (oplusFlexibleRotationBaseMixedTransition != null && oplusFlexibleRotationBaseMixedTransition.mMixedType == 1 && oplusFlexibleRotationBaseMixedTransition.mTransition == iBinder) {
                oplusFlexibleRotationBaseMixedTransition.notifyRecentsTransitionScene(i, iBinder, transaction);
                return;
            }
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, " notifyRecentsTransitionScene has not active recent scene:", " ,activeMixedTransition=");
            sbM.append(this.mActiveMixedTransition);
            sbM.append(" ,transition=");
            sbM.append(iBinder);
            LogUtils.d(TAG, sbM.toString());
        }
    }

    @ShellMainThread
    public void onActiveTransitionEnd(IBinder iBinder) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            resetActiveMixedTransitionIfNeed(iBinder, true);
        }
    }

    @Override // com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation.IFlexibleRotationAnimLifeCycle
    public void onAnimVanish(OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation) {
        LogUtils.i(TAG, "onAnimVanish anim=" + oplusFlexibleRotationSpringAnimation);
        if (oplusFlexibleRotationSpringAnimation == null) {
            return;
        }
        oplusFlexibleRotationSpringAnimation.unRegisterAnimLifeCycle();
        removeFromAnimList(oplusFlexibleRotationSpringAnimation);
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    @ShellMainThread
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onDisplayChange fromRotation=", i2, i3, " ,toRotation=", " ,mFixRotationStarting=");
            sbM.append(this.mFixRotationStarting);
            LogUtils.d(TAG, sbM.toString());
            if (this.mFixRotationStarting && this.mFixRotationDisplayId == i && i2 != i3) {
                this.mWillDisplayChangeOnFinishFixedRotation = true;
            }
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            LogUtils.i(TAG, "onDisplayConfigurationChanged newConfig=" + configuration);
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    @ShellMainThread
    public void onFixedRotationFinished(int i) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onFixedRotationFinished displayId=", " ,LastFinishActiveMixedTransition=");
            sbM.append(this.mLastFinishActiveMixedTransition);
            sbM.append(" ,specialSceneInTransition=");
            sbM.append(this.mSpecialSceneInTransition);
            sbM.append(" ,playToFixedRotation=");
            sbM.append(this.mPlayToFixedRotation);
            sbM.append(" ,willDisplayChangeOnFinishFixedRotation=");
            sbM.append(this.mWillDisplayChangeOnFinishFixedRotation);
            LogUtils.i(TAG, sbM.toString());
            this.mFixRotationDisplayId = i;
            this.mFixRotationStartRotation = -1;
            this.mFixRotationWillEndRotation = -1;
            finishAnimationsInner(null, null, 0);
            checkCancelAnimIfNeed(i);
            this.mSpecialSceneInTransition = 0;
            this.mLastFinishActiveMixedTransition = null;
            this.mFixRotationStarting = false;
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    @ShellMainThread
    public void onFixedRotationStarted(int i, int i2) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            this.mFixRotationStarting = true;
            this.mSpecialSceneInTransition = 0;
            this.mWillDisplayChangeOnFinishFixedRotation = false;
            this.mFixRotationDisplayId = i;
            Display display = this.mDisplayController.getDisplay(i);
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onFixedRotationStarted displayId=", i, i2, ", newRotation=", " ,display=");
            sbM.append(display);
            LogUtils.i(TAG, sbM.toString());
            if (display != null) {
                this.mFixRotationStartRotation = display.getRotation();
                this.mFixRotationWillEndRotation = i2;
            }
            this.mPlayToFixedRotation = -1;
        }
    }

    public void onTransitionAbort(TransitionInfo transitionInfo) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && transitionInfo != null && transitionInfo.getType() == 6) {
            LogUtils.d(TAG, "onTransitionAbort has display rotation change, info=" + transitionInfo);
            finishAnimationsInner(null, null, 5);
        }
    }

    public WindowContainerTransaction onTransitionBeforeFinishCallback(IBinder iBinder, WindowContainerTransaction windowContainerTransaction, boolean z, SurfaceControl.Transaction transaction) {
        LogUtils.d(TAG, "onTransitionBeforeFinishCallback transition=" + iBinder + " ,toHome=" + z);
        WindowContainerTransaction[] windowContainerTransactionArr = {windowContainerTransaction};
        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda0 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda0 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda0();
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda0.f$0 = iBinder;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda0.f$1 = windowContainerTransactionArr;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda0.f$2 = z;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda0.f$3 = transaction;
        VarHandle.storeStoreFence();
        forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda0);
        return windowContainerTransactionArr[0];
    }

    @ShellMainThread
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            LogUtils.d(TAG, "onTransitionConsumed transition=" + iBinder + " ,aborted=" + z + " ,active=" + this.mActiveMixedTransition);
            OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
            if (oplusFlexibleRotationBaseMixedTransition != null && oplusFlexibleRotationBaseMixedTransition.mTransition == iBinder) {
                oplusFlexibleRotationBaseMixedTransition.onTransitionConsumed(iBinder, z, transaction);
            }
        }
    }

    @ShellMainThread
    public void onTransitionMergedBeforeConsumed(@NonNull Transitions.ActiveTransition activeTransition, @NonNull Transitions.ActiveTransition activeTransition2) {
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition;
        TransitionInfo transitionInfo;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || (oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition) == null || oplusFlexibleRotationBaseMixedTransition.mTransition != activeTransition.mToken || activeTransition2.mAborted || (transitionInfo = activeTransition2.mInfo) == null || transitionInfo.getChanges().isEmpty()) {
            return;
        }
        findArOpenRequestInContinuousTransitions(activeTransition2, "onTransitionMergedBeforeConsumed");
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            LogUtils.d(TAG, "onTransitionReady info=" + transitionInfo);
            if (transitionInfo == null) {
                return;
            }
            if (hasDisplayRotationChange(transitionInfo)) {
                markActiveTransitionFlags(iBinder);
                LogUtils.i(TAG, "onTransitionReady has display rotation change.");
                if (FlexibleTaskTransitionUtils.isDisplayRotationToTiling(transitionInfo)) {
                    finishAnimationsInner(transaction, transaction2, 6);
                    return;
                } else {
                    finishFlexibleFixRotationInDisplayChange(transitionInfo, false, transaction, transaction2);
                    return;
                }
            }
            if (FlexibleTaskTransitionUtils.isCancelFixedRotationTransition(transitionInfo) && isAnimatingInFlexibleFixRotation()) {
                LogUtils.i(TAG, "onTransitionReady cancel fixed rotation, finish flexible seamless v2.");
                finishAnimationsInner(transaction, transaction2, 7);
            } else if (transitionInfo.getType() == 12) {
                finishAnimationsInner(null, null, 2);
            }
        }
    }

    @ShellMainThread
    public void onTransitionStartResult(IBinder iBinder, boolean z) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            ShellExecutor shellExecutor = this.mMainExecutor;
            OplusFlexibleTaskRotationController$$ExternalSyntheticLambda19 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda19 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda19();
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda19.f$0 = this;
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda19.f$1 = z;
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda19.f$2 = iBinder;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oplusFlexibleTaskRotationController$$ExternalSyntheticLambda19);
        }
    }

    public void releaseUnUsedByFlexibleRotationAnims(TransitionInfo transitionInfo) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && transitionInfo != null) {
            OplusFlexibleTaskRotationController$$ExternalSyntheticLambda2 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda2 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda2(2);
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda2.f$0 = transitionInfo;
            VarHandle.storeStoreFence();
            int i = 0;
            if (!forAllRotationAnimationsNonFinishing(true, (Predicate<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda2)) {
                Object objMethodInvokeOnExt = OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_GET_ROOT_LEASH_PARENT, null, new Object[0]);
                LogUtils.d(TAG, "releaseUnUsedByFlexibleRotationAnims leash=" + objMethodInvokeOnExt);
                if (objMethodInvokeOnExt instanceof SurfaceControl) {
                    ((SurfaceControl) objMethodInvokeOnExt).release();
                }
            }
            ArrayList<TransitionInfo.Change> arrayList = this.mNoUsedByFlexibleRotationAnimChangeMap.get(transitionInfo);
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            while (i < size) {
                TransitionInfo.Change change = arrayList.get(i);
                i++;
                TransitionInfo.Change change2 = change;
                if (change2 != null) {
                    LogUtils.d(TAG, "releaseUnUsedByFlexibleRotationAnims change=" + change2);
                    releaseChangeInfo(change2);
                }
            }
        }
    }

    @ShellMainThread
    public void removeFlexibleFixRotationChangeFromInfo(TransitionInfo transitionInfo, ArrayList<TransitionInfo.Change> arrayList) {
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || transitionInfo == null || arrayList == null || arrayList.isEmpty()) {
            return;
        }
        LogUtils.i(TAG, "removeFlexibleFixRotationChangeFromInfo will remove flexibleChanges=" + arrayList + " ,caller=" + Debug.getCaller());
        transitionInfo.getChanges().removeAll(arrayList);
    }

    @ShellMainThread
    public Transitions.TransitionFinishCallback requestMixedTransitionForRecentMerge(OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        RecentsTransitionHandler recentsTransitionHandler;
        OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController;
        Transitions.TransitionFinishCallback transitionFinishCallbackReorganizeAnimation;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || (recentsTransitionHandler = this.mTransitions.getRecentsTransitionHandler()) == null) {
            return null;
        }
        this.mCreateMixedTransitionReason = 1;
        if (oplusFlexibleRotationBaseMixedTransition == null) {
            oplusFlexibleTaskRotationController = this;
            transitionFinishCallbackReorganizeAnimation = oplusFlexibleTaskRotationController.startAnimationWithFlexibleRotation(recentsTransitionHandler, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        } else {
            oplusFlexibleTaskRotationController = this;
            oplusFlexibleRotationBaseMixedTransition.mCreateMixedTransitionReason = 1;
            transitionFinishCallbackReorganizeAnimation = oplusFlexibleRotationBaseMixedTransition.reorganizeAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        oplusFlexibleTaskRotationController.mCreateMixedTransitionReason = 0;
        return transitionFinishCallbackReorganizeAnimation;
    }

    public Transitions.TransitionFinishCallback requestMixedTransitionForRemoteMerge(OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        RemoteTransitionHandler remoteTransitionHandler;
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && (remoteTransitionHandler = this.mTransitions.getRemoteTransitionHandler()) != null && oplusFlexibleRotationBaseMixedTransition == null) {
            return startAnimationWithFlexibleRotation(remoteTransitionHandler, iBinder, transitionInfo, transaction, transaction2, null);
        }
        return null;
    }

    public void resetActiveMixedTransitionIfNeed(IBinder iBinder, boolean z) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && iBinder != null) {
            StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, "resetActiveMixedTransitionIfNeed transition=", " ,activeMixedTransition=");
            sbM.append(this.mActiveMixedTransition);
            sbM.append(" ,callers=");
            sbM.append(Debug.getCallers(5));
            LogUtils.d(TAG, sbM.toString());
            OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
            if (oplusFlexibleRotationBaseMixedTransition == null || oplusFlexibleRotationBaseMixedTransition.mTransition != iBinder) {
                return;
            }
            this.mLastFinishActiveMixedTransition = oplusFlexibleRotationBaseMixedTransition;
            this.mActiveMixedTransition = null;
            if (z) {
                OplusFlexibleTaskRotationController$$ExternalSyntheticLambda9 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda9 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda9(1);
                oplusFlexibleTaskRotationController$$ExternalSyntheticLambda9.f$0 = this;
                oplusFlexibleTaskRotationController$$ExternalSyntheticLambda9.f$1 = iBinder;
                VarHandle.storeStoreFence();
                forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda9);
            }
        }
    }

    @ShellMainThread
    public void restoreFlexibleRotationChangesForInfo(TransitionInfo transitionInfo, SparseArray<TransitionInfo.Change> sparseArray) {
        int size;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || transitionInfo == null || sparseArray == null || (size = sparseArray.size()) == 0) {
            return;
        }
        List changes = transitionInfo.getChanges();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            TransitionInfo.Change changeValueAt = sparseArray.valueAt(i);
            if (iKeyAt > changes.size()) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iKeyAt, " restoreFlexibleRotationChangesForInfo clamp order=", " to size=");
                sbM.append(changes.size());
                LogUtils.w(TAG, sbM.toString());
                iKeyAt = changes.size();
            }
            changes.add(iKeyAt, changeValueAt);
        }
        LogUtils.d(TAG, " restoreFlexibleRotationChangesForInfo infoChanges=" + changes);
    }

    public boolean skipFlexibleRotationChangeIfNeed(TransitionInfo.Change change) {
        if (change == null) {
            return false;
        }
        return isFlexibleFixRotationScene(change);
    }

    public boolean skipRotationChangeSetAlphaIfNeed(TransitionInfo.Change change, float f) {
        int i = 0;
        if (change == null || change.getTaskInfo() == null || f == 1.0f) {
            return false;
        }
        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda2 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda2 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda2(i);
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda2.f$0 = change;
        VarHandle.storeStoreFence();
        return forAllRotationAnimations(true, (Predicate<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda2, true);
    }

    @ShellMainThread
    public boolean skipSetMatrix4Change(boolean z, TransitionInfo.Change change) {
        if (z && change != null && change.getMode() == 6) {
            return FlexibleTaskTransitionUtils.isFlexibleFixRotationScene(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
        }
        return false;
    }

    @ShellMainThread
    public boolean skipSetupStartState4FixRotationFlexibleChange(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, Transitions.ActiveTransition activeTransition) {
        boolean z = false;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            return false;
        }
        if (activeTransition != null && activeTransition.mIsFlexibleFixRotationAnimatingOnReadyStage) {
            if (!Transitions.SHELL_TRANSITIONS_ROTATION && TransitionUtil.hasStationaryOnlyDisplayChange(transitionInfo)) {
                z = true;
            }
            LogUtils.d(TAG, "may skip setupStartState for flexible ignoreTransition=" + z);
        }
        return z;
    }

    @ShellMainThread
    public boolean skipSetupStartStateForFlexibleIfNeed(boolean z, TransitionInfo transitionInfo, TransitionInfo.Change change) {
        if (z && change != null && change.getMode() == 6) {
            return FlexibleTaskTransitionUtils.isFlexibleTask(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
        }
        return false;
    }

    public void skipToEndFirstStageAnim(IBinder iBinder) {
        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda1 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda1 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda1(0);
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda1.f$0 = iBinder;
        VarHandle.storeStoreFence();
        forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda1);
    }

    @ShellMainThread
    public boolean startAnimationOrReverseIfNeed(IBinder iBinder, int i, SurfaceControl.Transaction transaction, boolean z, SurfaceControl.Transaction transaction2, ArraySet<SurfaceControl.Transaction> arraySet) {
        int i2 = 0;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            return false;
        }
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = this.mActiveMixedTransition;
        if (oplusFlexibleRotationBaseMixedTransition == null || oplusFlexibleRotationBaseMixedTransition.mTransition != iBinder) {
            LogUtils.d(TAG, "startAnimationOrReverseIfNeed wrong active transition=" + this.mActiveMixedTransition + " ,callers=" + Debug.getCallers(5));
            return false;
        }
        if (i == -1) {
            LogUtils.w(TAG, "startAnimationOrReverseIfNeed not valid to rotation.");
            return false;
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "startAnimationOrReverseIfNeed animToR=", " ,playToFixedRotation=");
        sbM.append(this.mPlayToFixedRotation);
        sbM.append(" ,fixRotationStartRotation=");
        sbM.append(this.mFixRotationStartRotation);
        sbM.append(" ,fixRotationWillEndRotation=");
        sbM.append(this.mFixRotationWillEndRotation);
        LogUtils.d(TAG, sbM.toString());
        if (this.mPlayToFixedRotation == i) {
            OplusFlexibleTaskRotationController$$ExternalSyntheticLambda9 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda9 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda9(i2);
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda9.f$0 = transaction2;
            oplusFlexibleTaskRotationController$$ExternalSyntheticLambda9.f$1 = arraySet;
            VarHandle.storeStoreFence();
            forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda9);
            return false;
        }
        boolean[] zArr = {false};
        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda8 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda8 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda8();
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda8.f$0 = zArr;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda8.f$1 = i;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda8.f$2 = transaction;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda8.f$3 = z;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda8.f$4 = transaction2;
        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda8.f$5 = arraySet;
        VarHandle.storeStoreFence();
        forAllRotationAnimationsNonFinishing(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda8);
        if (zArr[0]) {
            this.mPlayToFixedRotation = i;
        } else {
            LogUtils.w(TAG, " startAnimationOrReverseIfNeed not reverse.");
        }
        return zArr[0];
    }

    public Transitions.TransitionFinishCallback startAnimationWithFlexibleRotation(Transitions.TransitionHandler transitionHandler, IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            return null;
        }
        if (!hasAnyVisibleFlexibleTask(this.mFixRotationDisplayId)) {
            LogUtils.d(TAG, " startAnimationWithFlexibleRotation not visible flexible tasks.");
            return null;
        }
        if (ShellContinuousTransitionUtils.isRemoteOpenFromSystemUI(transitionInfo, iBinder)) {
            LogUtils.d(TAG, " startAnimationWithFlexibleRotation is remote open from SysUILaunch.");
            return null;
        }
        OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransitionCreateFlexibleRotationMixedTransition = createFlexibleRotationMixedTransition(iBinder, transitionHandler);
        if (oplusFlexibleRotationBaseMixedTransitionCreateFlexibleRotationMixedTransition == null) {
            return null;
        }
        return oplusFlexibleRotationBaseMixedTransitionCreateFlexibleRotationMixedTransition.reorganizeAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }

    public void startKeyguardAnimation(TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && transitionInfo != null && transaction != null && KeyguardTransitionHandler.isKeyguardAppearing(transitionInfo) && transitionInfo.getType() == 3) {
            finishAnimationsInner(transaction, null, 4);
        }
    }

    @ShellMainThread
    public SparseArray<TransitionInfo.Change> tempRemoveFlexibleRotationChangesIfNeed(TransitionInfo transitionInfo) {
        SparseArray<TransitionInfo.Change> sparseArray = null;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || transitionInfo == null) {
            return null;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change != null && change.getTaskInfo() != null && change.getMode() == 6) {
                Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
                if (FlexibleTaskTransitionUtils.isFlexibleFixRotationScene(flexibleTaskBundleFromChange) && FlexibleTaskTransitionUtils.isFlexibleTask(flexibleTaskBundleFromChange)) {
                    if (sparseArray == null) {
                        sparseArray = new SparseArray<>();
                    }
                    sparseArray.put(iM, change);
                    transitionInfo.getChanges().remove(change);
                    LogUtils.d(TAG, " tempRemoveFlexibleRotationChangesIfNeed change=" + change);
                }
            }
        }
        return sparseArray;
    }

    @ShellMainThread
    public void traverseInfoChanges(TransitionInfo transitionInfo, ArrayList<TransitionInfo.Change> arrayList, ArrayList<TransitionInfo.Change> arrayList2) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            if (transitionInfo == null) {
                LogUtils.d(TAG, " traverseInfoChanges info is null.");
                return;
            }
            ArrayList<TransitionInfo.Change> arrayList3 = new ArrayList<>();
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change != null && change.getTaskInfo() != null && change.getMode() == 6) {
                    Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
                    if (FlexibleTaskTransitionUtils.isFlexibleFixRotationScene(flexibleTaskBundleFromChange) && FlexibleTaskTransitionUtils.isFlexibleTask(flexibleTaskBundleFromChange)) {
                        if (arrayList != null) {
                            arrayList.add(change);
                        }
                        int i = change.getTaskInfo().taskId;
                        boolean[] zArr = {true};
                        OplusFlexibleTaskRotationController$$ExternalSyntheticLambda12 oplusFlexibleTaskRotationController$$ExternalSyntheticLambda12 = new OplusFlexibleTaskRotationController$$ExternalSyntheticLambda12();
                        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda12.f$0 = this;
                        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda12.f$1 = i;
                        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda12.f$2 = zArr;
                        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda12.f$3 = change;
                        oplusFlexibleTaskRotationController$$ExternalSyntheticLambda12.f$4 = arrayList3;
                        VarHandle.storeStoreFence();
                        forAllRotationAnimations(true, (Consumer<OplusFlexibleRotationSpringAnimation>) oplusFlexibleTaskRotationController$$ExternalSyntheticLambda12, true);
                        if (!zArr[0]) {
                            LogUtils.d(TAG, "traverseInfoChanges has same taskId=" + i + " in flexibleRotationAnims.");
                        } else if (arrayList2 != null) {
                            arrayList2.add(change);
                        }
                    }
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            this.mNoUsedByFlexibleRotationAnimChangeMap.put(transitionInfo, arrayList3);
        }
    }

    private void forAllRotationAnimationsNonFinishing(boolean z, Consumer<OplusFlexibleRotationSpringAnimation> consumer) {
        forAllRotationAnimations(z, consumer, false);
    }

    public /* synthetic */ OplusFlexibleTaskRotationController(int i) {
        this();
    }

    @ShellMainThread
    public void finishFlexibleFixRotationInDisplayChange(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        finishFlexibleFixRotationInDisplayChange(transitionInfo, true, transaction, transaction2);
    }

    private void forAllRotationAnimations(boolean z, Consumer<OplusFlexibleRotationSpringAnimation> consumer, boolean z2) {
        synchronized (this.mFlexibleRotationAnimations) {
            try {
                int size = this.mFlexibleRotationAnimations.size();
                if (z) {
                    for (int i = size - 1; i >= 0; i--) {
                        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = this.mFlexibleRotationAnimations.get(i);
                        if (oplusFlexibleRotationSpringAnimation != null && (z2 || !oplusFlexibleRotationSpringAnimation.isFinishingAnim())) {
                            consumer.accept(oplusFlexibleRotationSpringAnimation);
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < size; i2++) {
                        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation2 = this.mFlexibleRotationAnimations.get(i2);
                        if (oplusFlexibleRotationSpringAnimation2 != null && (z2 || !oplusFlexibleRotationSpringAnimation2.isFinishingAnim())) {
                            consumer.accept(oplusFlexibleRotationSpringAnimation2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
