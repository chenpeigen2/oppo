package com.android.wm.shell.freeform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.animation.MinimizeAnimator;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FreeformTaskTransitionHandler implements Transitions.TransitionHandler, FreeformTaskTransitionStarter {
    private static final int CLOSE_ANIM_DURATION = 400;
    private static final String TAG = "FreeformTaskTransitionHandler";
    private final ShellExecutor mAnimExecutor;
    private final Handler mAnimHandler;
    private final DisplayController mDisplayController;
    private final ShellExecutor mMainExecutor;
    private final Transitions mTransitions;
    private final List<IBinder> mPendingTransitionTokens = new ArrayList();
    private final ArrayMap<IBinder, ArrayList<Animator>> mAnimations = new ArrayMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.freeform.FreeformTaskTransitionHandler$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass1 extends AnimatorListenerAdapter {
        final /* synthetic */ ArrayList val$animations;
        final /* synthetic */ ValueAnimator val$animator;
        final /* synthetic */ Runnable val$onAnimFinish;

        public AnonymousClass1(ArrayList arrayList, ValueAnimator valueAnimator, Runnable runnable) {
            this.val$animations = arrayList;
            this.val$animator = valueAnimator;
            this.val$onAnimFinish = runnable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onAnimationEnd$0(ArrayList arrayList, ValueAnimator valueAnimator, Runnable runnable) {
            arrayList.remove(valueAnimator);
            runnable.run();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ShellExecutor shellExecutor = FreeformTaskTransitionHandler.this.mMainExecutor;
            ArrayList arrayList = this.val$animations;
            ValueAnimator valueAnimator = this.val$animator;
            Runnable runnable = this.val$onAnimFinish;
            FreeformTaskTransitionHandler$$ExternalSyntheticLambda2 freeformTaskTransitionHandler$$ExternalSyntheticLambda2 = new FreeformTaskTransitionHandler$$ExternalSyntheticLambda2(1);
            freeformTaskTransitionHandler$$ExternalSyntheticLambda2.f$0 = arrayList;
            freeformTaskTransitionHandler$$ExternalSyntheticLambda2.f$1 = valueAnimator;
            freeformTaskTransitionHandler$$ExternalSyntheticLambda2.f$2 = runnable;
            VarHandle.storeStoreFence();
            shellExecutor.execute(freeformTaskTransitionHandler$$ExternalSyntheticLambda2);
        }
    }

    public FreeformTaskTransitionHandler(Transitions transitions, DisplayController displayController, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Handler handler) {
        this.mTransitions = transitions;
        this.mDisplayController = displayController;
        this.mMainExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
        this.mAnimHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$mergeAnimation$3(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Animator) obj).end();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$0(ArrayList arrayList, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (arrayList.isEmpty()) {
            this.mAnimations.remove(iBinder);
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$1(ArrayList arrayList, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        FreeformTaskTransitionHandler$$ExternalSyntheticLambda3 freeformTaskTransitionHandler$$ExternalSyntheticLambda3 = new FreeformTaskTransitionHandler$$ExternalSyntheticLambda3(1);
        freeformTaskTransitionHandler$$ExternalSyntheticLambda3.f$0 = this;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda3.f$1 = arrayList;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda3.f$2 = iBinder;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda3.f$3 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        shellExecutor.execute(freeformTaskTransitionHandler$$ExternalSyntheticLambda3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$2(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Animator) obj).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startCloseTransition$6(Rect rect, int i, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, ValueAnimator valueAnimator) {
        float f = i;
        float animatedFraction = (valueAnimator.getAnimatedFraction() * f) + rect.top;
        transaction.setPosition(surfaceControl, rect.left, animatedFraction);
        if (animatedFraction > f) {
            transaction.hide(surfaceControl);
        }
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startMinimizeTransition$4(ArrayList arrayList, Animator animator, Runnable runnable) {
        arrayList.remove(animator);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$startMinimizeTransition$5(ArrayList arrayList, Runnable runnable, Animator animator) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        FreeformTaskTransitionHandler$$ExternalSyntheticLambda2 freeformTaskTransitionHandler$$ExternalSyntheticLambda2 = new FreeformTaskTransitionHandler$$ExternalSyntheticLambda2(0);
        freeformTaskTransitionHandler$$ExternalSyntheticLambda2.f$0 = arrayList;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda2.f$1 = animator;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda2.f$2 = runnable;
        VarHandle.storeStoreFence();
        shellExecutor.execute(freeformTaskTransitionHandler$$ExternalSyntheticLambda2);
        return null;
    }

    private boolean startChangeTransition(IBinder iBinder, int i, TransitionInfo.Change change) {
        boolean zContains = this.mPendingTransitionTokens.contains(iBinder);
        boolean z = false;
        if (!zContains) {
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (i == 1008 && taskInfo.getWindowingMode() == 1) {
            z = true;
        }
        if (i == 1009 && taskInfo.getWindowingMode() == 5) {
            return true;
        }
        return z;
    }

    private boolean startCloseTransition(IBinder iBinder, TransitionInfo.Change change, SurfaceControl.Transaction transaction, ArrayList<Animator> arrayList, Runnable runnable) {
        if (!this.mPendingTransitionTokens.contains(iBinder)) {
            return false;
        }
        int iHeight = this.mDisplayController.getDisplayLayout(change.getTaskInfo().displayId).height();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(400L).setFloatValues(0.0f, 1.0f);
        SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
        SurfaceControl leash = change.getLeash();
        transaction.hide(leash);
        Rect rect = new Rect(change.getStartAbsBounds());
        FreeformTaskTransitionHandler$$ExternalSyntheticLambda0 freeformTaskTransitionHandler$$ExternalSyntheticLambda0 = new FreeformTaskTransitionHandler$$ExternalSyntheticLambda0();
        freeformTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = rect;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda0.f$1 = iHeight;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda0.f$2 = transaction2;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda0.f$3 = leash;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(freeformTaskTransitionHandler$$ExternalSyntheticLambda0);
        valueAnimator.addListener(new AnonymousClass1(arrayList, valueAnimator, runnable));
        arrayList.add(valueAnimator);
        return true;
    }

    private boolean startMinimizeTransition(IBinder iBinder, int i, TransitionInfo.Change change, SurfaceControl.Transaction transaction, ArrayList<Animator> arrayList, Runnable runnable) {
        if (!this.mPendingTransitionTokens.contains(iBinder)) {
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (i != 1020) {
            return false;
        }
        SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
        transaction.hide(change.getLeash());
        Context displayContext = this.mDisplayController.getDisplayContext(taskInfo.displayId);
        if (displayContext == null) {
            Log.w(TAG, "No displayContext for displayId=" + taskInfo.displayId);
            return false;
        }
        FreeformTaskTransitionHandler$$ExternalSyntheticLambda5 freeformTaskTransitionHandler$$ExternalSyntheticLambda5 = new FreeformTaskTransitionHandler$$ExternalSyntheticLambda5();
        freeformTaskTransitionHandler$$ExternalSyntheticLambda5.f$0 = this;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda5.f$1 = arrayList;
        freeformTaskTransitionHandler$$ExternalSyntheticLambda5.f$2 = runnable;
        VarHandle.storeStoreFence();
        arrayList.add(MinimizeAnimator.create(displayContext, change, transaction2, freeformTaskTransitionHandler$$ExternalSyntheticLambda5, InteractionJankMonitor.getInstance(), this.mAnimHandler));
        return true;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ArrayList<Animator> arrayList = this.mAnimations.get(iBinder2);
        if (arrayList == null) {
            return;
        }
        ShellExecutor shellExecutor = this.mAnimExecutor;
        FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 freeformTaskTransitionHandler$$ExternalSyntheticLambda1 = new FreeformTaskTransitionHandler$$ExternalSyntheticLambda1(0);
        freeformTaskTransitionHandler$$ExternalSyntheticLambda1.f$0 = arrayList;
        VarHandle.storeStoreFence();
        shellExecutor.execute(freeformTaskTransitionHandler$$ExternalSyntheticLambda1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startAnimation(android.os.IBinder r10, android.window.TransitionInfo r11, android.view.SurfaceControl.Transaction r12, android.view.SurfaceControl.Transaction r13, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r14) {
        /*
            r9 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.android.wm.shell.freeform.FreeformTaskTransitionHandler$$ExternalSyntheticLambda3 r5 = new com.android.wm.shell.freeform.FreeformTaskTransitionHandler$$ExternalSyntheticLambda3
            r7 = 0
            r5.<init>(r7)
            r5.f$0 = r9
            r5.f$1 = r4
            r5.f$2 = r10
            r5.f$3 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.List r14 = r11.getChanges()
            java.util.Iterator r14 = r14.iterator()
            r8 = r7
        L1f:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r14.next()
            r2 = r0
            android.window.TransitionInfo$Change r2 = (android.window.TransitionInfo.Change) r2
            int r0 = r2.getFlags()
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L35
        L34:
            goto L4d
        L35:
            android.app.ActivityManager$RunningTaskInfo r0 = r2.getTaskInfo()
            if (r0 == 0) goto L4d
            int r0 = r0.taskId
            r3 = -1
            if (r0 != r3) goto L41
            goto L34
        L41:
            int r0 = r2.getMode()
            if (r0 == r1) goto L73
            r1 = 4
            if (r0 == r1) goto L5f
            r1 = 6
            if (r0 == r1) goto L51
        L4d:
            r0 = r9
            r1 = r10
            r3 = r13
            goto L86
        L51:
            int r0 = r11.getType()
            boolean r0 = r9.startChangeTransition(r10, r0, r2)
            r0 = r0 | r8
            r1 = r10
            r3 = r13
            r8 = r0
            r0 = r9
            goto L86
        L5f:
            r3 = r2
            int r2 = r11.getType()
            r0 = r9
            r1 = r10
            r6 = r5
            r5 = r4
            r4 = r13
            boolean r9 = r0.startMinimizeTransition(r1, r2, r3, r4, r5, r6)
            r3 = r4
            r4 = r5
            r5 = r6
        L70:
            r9 = r9 | r8
            r8 = r9
            goto L86
        L73:
            r0 = r9
            r1 = r10
            r3 = r13
            android.app.ActivityManager$RunningTaskInfo r9 = r2.getTaskInfo()
            int r9 = r9.getWindowingMode()
            r10 = 5
            if (r9 != r10) goto L86
            boolean r9 = r0.startCloseTransition(r1, r2, r3, r4, r5)
            goto L70
        L86:
            r9 = r0
            r10 = r1
            r13 = r3
            goto L1f
        L8a:
            r0 = r9
            r1 = r10
            if (r8 != 0) goto L8f
            return r7
        L8f:
            android.util.ArrayMap<android.os.IBinder, java.util.ArrayList<android.animation.Animator>> r9 = r0.mAnimations
            r9.put(r1, r4)
            r12.apply()
            com.android.wm.shell.common.ShellExecutor r9 = r0.mAnimExecutor
            com.android.wm.shell.freeform.FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 r10 = new com.android.wm.shell.freeform.FreeformTaskTransitionHandler$$ExternalSyntheticLambda1
            r11 = 1
            r10.<init>(r11)
            r10.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.execute(r10)
            r5.run()
            java.util.List<android.os.IBinder> r9 = r0.mPendingTransitionTokens
            r9.remove(r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.freeform.FreeformTaskTransitionHandler.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public IBinder startMinimizedModeTransition(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        IBinder iBinderStartTransition = this.mTransitions.startTransition(1020, windowContainerTransaction, this);
        this.mPendingTransitionTokens.add(iBinderStartTransition);
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public IBinder startPipTransition(WindowContainerTransaction windowContainerTransaction) {
        IBinder iBinderStartTransition = this.mTransitions.startTransition(10, windowContainerTransaction, null);
        this.mPendingTransitionTokens.add(iBinderStartTransition);
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public IBinder startRemoveTransition(WindowContainerTransaction windowContainerTransaction) {
        IBinder iBinderStartTransition = this.mTransitions.startTransition(2, windowContainerTransaction, this);
        this.mPendingTransitionTokens.add(iBinderStartTransition);
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public void startWindowingModeTransition(int i, WindowContainerTransaction windowContainerTransaction) {
        int i2;
        if (i == 1) {
            i2 = 1008;
        } else {
            if (i != 5) {
                Regex$$ExternalSyntheticBUOutline0.m(WindowConfiguration.windowingModeToString(i), "Unexpected target windowing mode ");
                return;
            }
            i2 = 1009;
        }
        this.mPendingTransitionTokens.add(this.mTransitions.startTransition(i2, windowContainerTransaction, this));
    }
}
