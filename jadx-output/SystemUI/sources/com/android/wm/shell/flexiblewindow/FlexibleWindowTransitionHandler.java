package com.android.wm.shell.flexiblewindow;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.transition.WindowAnimation;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FlexibleWindowTransitionHandler implements Transitions.TransitionHandler {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int MAX_ANIMATION_DURATION = 3000;
    private static final String NEED_CANVAS_EXIT_ANIM = "getNeedCanvasExitAnim";
    private static final String TAG = "FWShellTransitionHandler";
    private final ShellExecutor mAnimExecutor;
    private Context mContext;
    private final ShellExecutor mMainExecutor;
    private final TransactionPool mTransactionPool;

    @Nullable
    private IBinder mTransition;
    private int OPLUS_FLAG_POCKET_STUDIO_CANVAS = FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR;
    private float mTransitionAnimationScaleSetting = 1.0f;
    private final ArrayMap<IBinder, ArrayList<WindowAnimation>> mAnimations = new ArrayMap<>();

    public FlexibleWindowTransitionHandler(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, TransactionPool transactionPool, Context context, Transitions transitions) {
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
        this.mTransactionPool = transactionPool;
        transitions.addHandler(this);
    }

    private boolean inTaskEmbedded(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo != null && TransitionAnimationUtil.getScenario(runningTaskInfo.getConfiguration()) == 2;
    }

    private boolean isCanvasTask(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo != null) {
            return (this.OPLUS_FLAG_POCKET_STUDIO_CANVAS & TransitionAnimationUtil.getOplusFlags(runningTaskInfo.baseIntent)) != 0;
        }
        return false;
    }

    private boolean isSkipAnimationIfNeed(TransitionInfo transitionInfo) {
        if (transitionInfo.getType() != 2 || !FlexibleTaskTransitionUtils.isForceFlexibleSeamlessTransition(transitionInfo) || !OplusFlexibleTaskRotationController.getInstance().enableFlexibleSeamlessTransition(transitionInfo, this.mTransition)) {
            return false;
        }
        List changes = transitionInfo.getChanges();
        for (int size = changes.size() - 1; size >= 0; size--) {
            TransitionInfo.Change change = (TransitionInfo.Change) changes.get(size);
            if (change.getMode() == 6 && change.getTaskInfo() != null) {
                Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
                if (change.getStartRotation() != change.getEndRotation() && FlexibleTaskTransitionUtils.isFlexibleTask(flexibleTaskBundleFromChange)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$0(ArrayList arrayList, Transitions.TransitionFinishCallback transitionFinishCallback, WindowAnimation windowAnimation) {
        arrayList.remove(windowAnimation);
        if (arrayList.isEmpty()) {
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$1(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, TransitionInfo.Change change, Float f) {
        FlexibleTaskTransitionHandler.modifyLeashScale(transitionInfo, transaction, change, f.floatValue());
        if (DEBUG) {
            Log.d(TAG, "Modify flexible task leash scale while exit canvas " + f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$2(ArrayList arrayList) {
        arrayList.forEach(new FlexibleWindowTransitionHandler$$ExternalSyntheticLambda3());
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if (DEBUG) {
            Log.d(TAG, "handleRequest() called with: transitionRequestInfo = [" + transitionRequestInfo + "]");
        }
        if (!isCanvasTask(transitionRequestInfo.getTriggerTask()) || transitionRequestInfo.getType() == 3 || transitionRequestInfo.getType() == 1) {
            return null;
        }
        this.mTransition = iBinder;
        return new WindowContainerTransaction();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void setAnimScaleSetting(float f) {
        this.mTransitionAnimationScaleSetting = f;
    }

    public boolean skipDefaultTransition(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        if (change.getMode() == 6 && change.getTaskInfo() != null && TransitionAnimationUtil.getScenario(change.getTaskInfo().getConfiguration()) == 2) {
            Log.d(TAG, "skipDefaultTransition for LAUNCH_SCENARIO_CANVAS " + change.getTaskInfo());
            return true;
        }
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        TransitionInfo.AnimationOptions animationOptions = change.getAnimationOptions();
        if (transitionInfo.getType() != 1 || change.getMode() != 2 || animationOptions == null || animationOptions.getType() != 14 || flexibleTaskBundleFromChange == null || !flexibleTaskBundleFromChange.getBoolean(FlexibleTaskTransitionUtils.KEY_FLEXIBLE_ACTIVITY_TRANSITION, false)) {
            return false;
        }
        Log.d(TAG, "skipDefaultTransition for float window ");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0160  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startAnimation(android.os.IBinder r21, android.window.TransitionInfo r22, android.view.SurfaceControl.Transaction r23, android.view.SurfaceControl.Transaction r24, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r25) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.flexiblewindow.FlexibleWindowTransitionHandler.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }
}
