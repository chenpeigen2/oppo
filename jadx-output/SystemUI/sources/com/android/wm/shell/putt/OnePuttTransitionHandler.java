package com.android.wm.shell.putt;

import android.animation.Animator;
import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ClipRectAnimation;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateYAnimation;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.transition.DefaultSurfaceAnimator;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.transition.WindowAnimation;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OnePuttTransitionHandler implements Transitions.TransitionHandler {
    public static final int ANIM_CLIP_OFFSET = 360;
    public static final int ANIM_FIRST_DURATION = 250;
    public static final float ANIM_FROM_SCALE = 0.2f;
    public static final float ANIM_SCALE_CENTER_X_LAND = 0.07f;
    public static final float ANIM_SCALE_CENTER_X_PORT = 0.23f;
    public static final float ANIM_SCALE_CENTER_Y_LAND = 0.07f;
    public static final float ANIM_SCALE_CENTER_Y_PORT = 0.07f;
    public static final int ANIM_SECOND_DURATION = 433;
    public static final float ANIM_TO_SCALE = 1.0f;
    public static final float INIT_ALPHA_VALUE = 0.0f;
    private static final int MAX_ANIMATION_DURATION = 3000;
    public static final String TAG = "OnePuttTransitionHandler";
    public static final int TRANSIT_ONEPUTT_ENTERING = 101;
    private final ShellExecutor mAnimExecutor;
    private final ArrayMap<IBinder, ArrayList<Animator>> mAnimations = new ArrayMap<>();
    private final DisplayController mDisplayController;
    private final ShellExecutor mMainExecutor;
    private final TransactionPool mTransactionPool;

    public OnePuttTransitionHandler(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, TransactionPool transactionPool, @NonNull DisplayController displayController) {
        this.mMainExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
        this.mDisplayController = displayController;
        this.mTransactionPool = transactionPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$0(ArrayList arrayList, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, WindowAnimation windowAnimation) {
        if (arrayList.isEmpty()) {
            this.mAnimations.remove(iBinder);
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((Animator) arrayList.get(i)).start();
        }
    }

    private Animation loadAnimation(TransitionInfo.Change change) {
        float f;
        float f2;
        AnimationSet animationSet = new AnimationSet(false);
        Context displayContext = this.mDisplayController.getDisplayContext(0);
        if (displayContext != null) {
            Rect rect = new Rect(0, 0, displayContext.getResources().getDisplayMetrics().widthPixels, displayContext.getResources().getDisplayMetrics().heightPixels);
            float fWidth = rect.width();
            float fHeight = rect.height();
            boolean z = displayContext.getResources().getConfiguration().orientation == 2;
            Rect rect2 = new Rect(rect);
            if (z) {
                rect2.inset(360, 0);
                f = fHeight * 0.07f;
                f2 = fWidth * 0.07f;
            } else {
                rect2.inset(0, 360);
                f = 0.23f * fWidth;
                f2 = fHeight * 0.07f;
            }
            float f3 = f;
            float f4 = f2;
            PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);
            PathInterpolator pathInterpolator2 = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
            AnimationSet animationSet2 = new AnimationSet(true);
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.2f, 0.2f, 0.2f, 0.2f, f3, f4);
            TranslateYAnimation translateYAnimation = new TranslateYAnimation(fHeight * (-0.27f), 0.0f);
            animationSet2.addAnimation(scaleAnimation);
            animationSet2.addAnimation(translateYAnimation);
            animationSet2.setInterpolator(pathInterpolator);
            animationSet2.setDuration(250L);
            AnimationSet animationSet3 = new AnimationSet(true);
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 5.0f, 1.0f, 5.0f, f3, f4);
            ClipRectAnimation clipRectAnimation = new ClipRectAnimation(rect2, rect);
            animationSet3.addAnimation(scaleAnimation2);
            animationSet3.addAnimation(clipRectAnimation);
            animationSet3.setInterpolator(pathInterpolator2);
            animationSet3.setDuration(433L);
            animationSet3.setStartOffset(250L);
            animationSet.addAnimation(animationSet2);
            animationSet.addAnimation(animationSet3);
            animationSet.setHasRoundedCorners(true);
            animationSet.setZAdjustment(1);
        }
        if (!animationSet.isInitialized()) {
            int iWidth = change.getEndAbsBounds().width();
            int iHeight = change.getEndAbsBounds().height();
            animationSet.initialize(iWidth, iHeight, iWidth, iHeight);
        }
        animationSet.restrictDuration(3000L);
        animationSet.scaleCurrentDuration(1.0f);
        return animationSet;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if (transitionRequestInfo.getType() == 101) {
            return new WindowContainerTransaction();
        }
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Log.d(TAG, "mergeAnimation transition= " + iBinder + " info= " + transitionInfo);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 3112331523280679317L, 0L, String.valueOf(transitionInfo));
        }
        if (transitionInfo.getType() != 101) {
            return false;
        }
        ArrayList<Animator> arrayList = new ArrayList<>();
        this.mAnimations.put(iBinder, arrayList);
        OnePuttTransitionHandler$$ExternalSyntheticLambda0 onePuttTransitionHandler$$ExternalSyntheticLambda0 = new OnePuttTransitionHandler$$ExternalSyntheticLambda0();
        onePuttTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        onePuttTransitionHandler$$ExternalSyntheticLambda0.f$1 = arrayList;
        onePuttTransitionHandler$$ExternalSyntheticLambda0.f$2 = iBinder;
        onePuttTransitionHandler$$ExternalSyntheticLambda0.f$3 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            Log.d(TAG, " startAnimation= " + iBinder + " change= " + change);
            if (change.getMode() == 3) {
                DefaultSurfaceAnimator.buildWindowAnimation(loadAnimation(change), change, change.getLeash(), onePuttTransitionHandler$$ExternalSyntheticLambda0, this.mTransactionPool, this.mMainExecutor, change.getEndRelOffset(), 0.0f, change.getEndAbsBounds(), null);
                transaction.setAlpha(change.getLeash(), 0.0f);
            }
        }
        transaction.apply();
        ShellExecutor shellExecutor = this.mAnimExecutor;
        OnePuttTransitionHandler$$ExternalSyntheticLambda1 onePuttTransitionHandler$$ExternalSyntheticLambda1 = new OnePuttTransitionHandler$$ExternalSyntheticLambda1();
        onePuttTransitionHandler$$ExternalSyntheticLambda1.f$0 = arrayList;
        VarHandle.storeStoreFence();
        shellExecutor.execute(onePuttTransitionHandler$$ExternalSyntheticLambda1);
        onePuttTransitionHandler$$ExternalSyntheticLambda0.accept(null);
        return true;
    }

    public String toString() {
        return TAG;
    }
}
