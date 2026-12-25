package com.android.systemui.mediaprojection.appselector.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.animation.DecelerateInterpolator;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransitionStub;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.app.viewcapture.LooperExecutor;
import com.android.app.viewcapture.ViewCapture;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteRecentSplitTaskTransitionRunner extends RemoteTransitionStub {
    public static final int $stable = 8;
    private final int firstTaskId;
    private final Function0 handleResult;
    private final Rect screenBounds;
    private final int secondTaskId;
    private final int[] viewPosition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.appselector.view.RemoteRecentSplitTaskTransitionRunner$startAnimation$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ int $endX;
        public /* synthetic */ int $endY;
        public /* synthetic */ IRemoteTransitionFinishedCallback $finishedCallback;
        public /* synthetic */ AnimatorSet $launchAnimation;
        public /* synthetic */ Ref$ObjectRef $rootCandidate;
        public /* synthetic */ int $startX;
        public /* synthetic */ int $startY;
        public /* synthetic */ SurfaceControl.Transaction $t;
        public /* synthetic */ RemoteRecentSplitTaskTransitionRunner this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            int i = this.$startX;
            int i2 = this.$endX;
            int i3 = this.$startY;
            int i4 = this.$endY;
            SurfaceControl.Transaction transaction = this.$t;
            Ref$ObjectRef ref$ObjectRef = this.$rootCandidate;
            final RemoteRecentSplitTaskTransitionRunner remoteRecentSplitTaskTransitionRunner = this.this$0;
            final IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = this.$finishedCallback;
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
            valueAnimatorOfFloat.setDuration(336L);
            RemoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1 remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1 = new RemoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1();
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$startX = i;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$endX = i2;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$startY = i3;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$endY = i4;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$t = transaction;
            remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1.$rootCandidate = ref$ObjectRef;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(remoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.mediaprojection.appselector.view.RemoteRecentSplitTaskTransitionRunner$startAnimation$3$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    try {
                        remoteRecentSplitTaskTransitionRunner.onTransitionFinished();
                        iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, (SurfaceControl.Transaction) null);
                    } catch (RemoteException e) {
                        Log.e(MediaProjectionAppSelectorActivity.TAG, "Failed to call transition finished callback", e);
                    }
                }
            });
            this.$launchAnimation.play(valueAnimatorOfFloat);
            this.$launchAnimation.start();
        }
    }

    public RemoteRecentSplitTaskTransitionRunner(int i, int i2, int[] iArr, Rect rect, Function0 function0) {
        this.firstTaskId = i;
        this.secondTaskId = i2;
        this.viewPosition = iArr;
        this.screenBounds = rect;
        this.handleResult = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTransitionFinished() {
        this.handleResult.invoke();
    }

    public void onTransitionConsumed(IBinder iBinder, boolean z) {
        Log.w(MediaProjectionAppSelectorActivity.TAG, "unexpected consumption of app selector transition: aborted=" + z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, android.window.TransitionInfo$Change] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    public void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        T next;
        ActivityManager.RunningTaskInfo taskInfo;
        AnimatorSet animatorSet = new AnimatorSet();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        transitionInfo.getClass();
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
            if ((taskInfo2 != null && taskInfo2.taskId == this.firstTaskId) || ((taskInfo = change.getTaskInfo()) != null && taskInfo.taskId == this.secondTaskId)) {
                break;
            }
        }
        ref$ObjectRef.element = next;
        if (next == 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("Could not find a split root candidate");
            return;
        }
        WindowContainerToken parent = ((TransitionInfo.Change) next).getParent();
        while (parent != null) {
            ?? change2 = transitionInfo.getChange(parent);
            if (change2 == 0) {
                break;
            }
            ref$ObjectRef.element = change2;
            parent = change2.getParent();
        }
        if (ref$ObjectRef.element == 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("Failed to find a root leash");
            return;
        }
        int[] iArr = this.viewPosition;
        int i = iArr[0];
        int i2 = iArr[1];
        Rect rect = this.screenBounds;
        int i3 = rect.left;
        int i4 = rect.top;
        LooperExecutor looperExecutor = ViewCapture.MAIN_EXECUTOR;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$launchAnimation = animatorSet;
        anonymousClass3.$startX = i;
        anonymousClass3.$endX = i3;
        anonymousClass3.$startY = i2;
        anonymousClass3.$endY = i4;
        anonymousClass3.$t = transaction;
        anonymousClass3.$rootCandidate = ref$ObjectRef;
        anonymousClass3.this$0 = this;
        anonymousClass3.$finishedCallback = iRemoteTransitionFinishedCallback;
        VarHandle.storeStoreFence();
        looperExecutor.execute(anonymousClass3);
    }
}
