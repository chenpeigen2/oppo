package com.android.wm.shell.keyguard;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.KeyguardState;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;
import com.oplus.transition.WCTExtInfoReflectionHelper;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardTransitionHandler implements Transitions.TransitionHandler, KeyguardChangeListener, TaskStackListenerCallback {
    private static final boolean ENABLE_NEW_KEYGUARD_SHELL_TRANSITIONS = false;
    private static final String TAG = "KeyguardTransition";
    private final DisplayController mDisplayController;

    @Nullable
    private WindowContainerToken mDreamToken;
    private final FocusTransitionObserver mFocusTransitionObserver;
    private boolean mIsLaunchingActivityOverLockscreen;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private final ShellController mShellController;
    private final ShellTaskOrganizer mShellTaskOrganizer;
    private final TaskStackListenerImpl mTaskStackListener;
    private final Transitions.TransitionObserver mTransitionObserver;
    private final Transitions mTransitions;
    private final ArrayMap<IBinder, StartedTransition> mStartedTransitions = new ArrayMap<>();
    private IRemoteTransition mExitTransition = null;
    private IRemoteTransition mAppearTransition = null;
    private IRemoteTransition mOccludeTransition = null;
    private IRemoteTransition mOccludeByDreamTransition = null;
    private IRemoteTransition mUnoccludeTransition = null;
    private boolean mKeyguardShowing = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.keyguard.KeyguardTransitionHandler$2, reason: invalid class name */
    class AnonymousClass2 extends IRemoteTransitionFinishedCallback.Stub {
        final /* synthetic */ SurfaceControl.Transaction val$finishTransaction;
        final /* synthetic */ TransitionInfo val$info;
        final /* synthetic */ IBinder val$transition;
        final /* synthetic */ Transitions.TransitionFinishCallback val$wrappedCallback;

        public AnonymousClass2(SurfaceControl.Transaction transaction, TransitionInfo transitionInfo, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
            this.val$finishTransaction = transaction;
            this.val$info = transitionInfo;
            this.val$transition = iBinder;
            this.val$wrappedCallback = transitionFinishCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTransitionFinished$0(IBinder iBinder, WindowContainerTransaction windowContainerTransaction, TransitionInfo transitionInfo, Transitions.TransitionFinishCallback transitionFinishCallback) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            KeyguardTransitionHandler.this.mStartedTransitions.remove(iBinder);
            WCTExtInfoReflectionHelper.addFlagsForKeyguardHandler(windowContainerTransaction, transitionInfo);
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        }

        public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            if (transaction != null) {
                this.val$finishTransaction.merge(transaction);
            }
            WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
            if (windowContainerTransaction != null) {
                windowContainerTransaction2.merge(windowContainerTransaction, true);
            }
            KeyguardTransitionHandler.this.maybeDismissFreeformOccludingKeyguard(windowContainerTransaction2, this.val$info);
            ShellExecutor shellExecutor = KeyguardTransitionHandler.this.mMainExecutor;
            IBinder iBinder = this.val$transition;
            TransitionInfo transitionInfo = this.val$info;
            Transitions.TransitionFinishCallback transitionFinishCallback = this.val$wrappedCallback;
            KeyguardTransitionHandler$2$$ExternalSyntheticLambda0 keyguardTransitionHandler$2$$ExternalSyntheticLambda0 = new KeyguardTransitionHandler$2$$ExternalSyntheticLambda0();
            keyguardTransitionHandler$2$$ExternalSyntheticLambda0.f$0 = this;
            keyguardTransitionHandler$2$$ExternalSyntheticLambda0.f$1 = iBinder;
            keyguardTransitionHandler$2$$ExternalSyntheticLambda0.f$2 = windowContainerTransaction2;
            keyguardTransitionHandler$2$$ExternalSyntheticLambda0.f$3 = transitionInfo;
            keyguardTransitionHandler$2$$ExternalSyntheticLambda0.f$4 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(keyguardTransitionHandler$2$$ExternalSyntheticLambda0, 0L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class StartedTransition {
        final SurfaceControl.Transaction mFinishT;
        final TransitionInfo mInfo;
        final IRemoteTransition mPlayer;

        public StartedTransition(KeyguardTransitionHandler keyguardTransitionHandler, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransition iRemoteTransition) {
            this.mInfo = transitionInfo;
            this.mFinishT = transaction;
            this.mPlayer = iRemoteTransition;
        }
    }

    public KeyguardTransitionHandler(@NonNull ShellInit shellInit, @NonNull ShellController shellController, @NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull DisplayController displayController, @NonNull Transitions transitions, @NonNull TaskStackListenerImpl taskStackListenerImpl, @NonNull Handler handler, @NonNull ShellExecutor shellExecutor, @NonNull FocusTransitionObserver focusTransitionObserver) {
        Transitions.TransitionObserver transitionObserver = new Transitions.TransitionObserver() { // from class: com.android.wm.shell.keyguard.KeyguardTransitionHandler.1
            @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
            public void onTransitionFinished(@NonNull IBinder iBinder, boolean z) {
                if (KeyguardTransitionHandler.this.mAppearTransition == null || iBinder == null || !AdaptiveSmoothShellAnimManager.getInstance().isDisplayChangeTransition(iBinder)) {
                    return;
                }
                try {
                    KeyguardTransitionHandler.this.mAppearTransition.onTransitionConsumed(iBinder, true);
                    Log.d(KeyguardTransitionHandler.TAG, "transitoin: " + iBinder + " onTransitionFinished notify keyguard");
                } catch (RemoteException e) {
                    Log.e(KeyguardTransitionHandler.TAG, "Error delegating onTransitionConsumed()", e);
                }
            }

            @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
            public void onTransitionStarting(IBinder iBinder) {
                if (KeyguardTransitionHandler.this.mAppearTransition == null || iBinder == null || !AdaptiveSmoothShellAnimManager.getInstance().isDisplayChangeTransition(iBinder)) {
                    return;
                }
                try {
                    KeyguardTransitionHandler.this.mAppearTransition.onTransitionConsumed(iBinder, false);
                    Log.d(KeyguardTransitionHandler.TAG, "transitoin: " + iBinder + " onTransitionStarting notify keyguard");
                } catch (RemoteException e) {
                    Log.e(KeyguardTransitionHandler.TAG, "Error delegating onTransitionConsumed()", e);
                }
            }
        };
        this.mTransitionObserver = transitionObserver;
        this.mTransitions = transitions;
        this.mShellController = shellController;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mDisplayController = displayController;
        this.mMainHandler = handler;
        this.mMainExecutor = shellExecutor;
        this.mTaskStackListener = taskStackListenerImpl;
        KeyguardTransitionHandler$$ExternalSyntheticLambda0 keyguardTransitionHandler$$ExternalSyntheticLambda0 = new KeyguardTransitionHandler$$ExternalSyntheticLambda0();
        keyguardTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(keyguardTransitionHandler$$ExternalSyntheticLambda0, this);
        this.mFocusTransitionObserver = focusTransitionObserver;
        transitions.registerObserver(transitionObserver);
    }

    private void finishAnimationImmediately(IBinder iBinder, StartedTransition startedTransition) {
        try {
            startedTransition.mPlayer.mergeAnimation(new Binder(), new TransitionInfo(12, 0), new SurfaceControl.Transaction(), iBinder, new FakeFinishCallback(0));
        } catch (RemoteException e) {
            Log.wtf(TAG, "RemoteException thrown from KeyguardService transition", e);
        }
    }

    public static boolean handles(TransitionInfo transitionInfo) {
        return (transitionInfo.getType() != 11 || transitionInfo.isKeyguardGoingAway()) && (transitionInfo.getFlags() & 47360) != 0;
    }

    private static boolean hasOpeningDream(@NonNull TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (TransitionUtil.isOpeningType(change.getMode()) && change.getTaskInfo() != null && change.getTaskInfo().getActivityType() == 5) {
                return true;
            }
        }
        return false;
    }

    public static boolean isKeyguardAppearing(@NonNull TransitionInfo transitionInfo) {
        return ((transitionInfo.getFlags() & 2048) == 0 && (transitionInfo.getFlags() & 32768) == 0) ? false : true;
    }

    public static boolean isKeyguardGoingAway(@NonNull TransitionInfo transitionInfo) {
        return (transitionInfo.getFlags() & 256) != 0;
    }

    private static boolean isKeyguardOccluding(@NonNull TransitionInfo transitionInfo) {
        if (!ENABLE_NEW_KEYGUARD_SHELL_TRANSITIONS) {
            return (transitionInfo.getFlags() & 4096) != 0;
        }
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change.hasFlags(8388608) && change.getMode() == 3) {
                return true;
            }
        }
        return false;
    }

    private static boolean isKeyguardUnoccluding(@NonNull TransitionInfo transitionInfo) {
        if (!ENABLE_NEW_KEYGUARD_SHELL_TRANSITIONS) {
            return (transitionInfo.getFlags() & 8192) != 0;
        }
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change.hasFlags(8388608) && change.getMode() == 4) {
                return true;
            }
        }
        return false;
    }

    private /* synthetic */ void lambda$startAnimation$0(Transitions.TransitionFinishCallback transitionFinishCallback, IBinder iBinder, WindowContainerTransaction windowContainerTransaction) {
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        this.mTransitions.getLeashManager().cleanUp(iBinder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeDismissFreeformOccludingKeyguard(WindowContainerTransaction windowContainerTransaction, TransitionInfo transitionInfo) {
        if ((transitionInfo.getFlags() & 4096) == 0) {
            return;
        }
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.taskId != -1 && taskInfo.getWindowingMode() == 5 && this.mFocusTransitionObserver.hasGlobalFocus(taskInfo) && change.getContainer() != null) {
                windowContainerTransaction.setWindowingMode(change.getContainer(), 1);
                windowContainerTransaction.setBounds(change.getContainer(), (Rect) null);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mTransitions.addHandler(this);
        this.mShellController.addKeyguardChangeListener(this);
        this.mTaskStackListener.addListener(this);
    }

    @ExternalThread
    public KeyguardTransitions asKeyguardTransitions() {
        return new KeyguardTransitionsImpl(this, 0);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    @Nullable
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
        if ((transitionRequestInfo.getFlags() & 256) == 0 || this.mDreamToken == null) {
            return null;
        }
        return new WindowContainerTransaction().removeTask(this.mDreamToken);
    }

    public boolean isKeyguardAnimating() {
        return !this.mStartedTransitions.isEmpty();
    }

    public boolean isKeyguardShowing() {
        return this.mKeyguardShowing;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        StartedTransition startedTransition = this.mStartedTransitions.get(iBinder2);
        if (startedTransition == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 9140305169458870456L, 0L, String.valueOf(iBinder2));
                return;
            }
            return;
        }
        if (((transitionInfo.getFlags() & 2048) == 0 || (startedTransition.mInfo.getFlags() & 256) == 0) && !AdaptiveSmoothShellAnimManager.getInstance().ifMergeIntoKeyguard(startedTransition.mInfo, transitionInfo, transitionFinishCallback)) {
            finishAnimationImmediately(iBinder2, startedTransition);
            return;
        }
        int i = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8862483729354210657L, 0L, String.valueOf(iBinder2));
        }
        if (AdaptiveSmoothShellAnimManager.getInstance().shouldApplyStartTInAdvance(startedTransition.mInfo, transitionInfo, transaction)) {
            transaction.apply();
            transaction.clear();
        } else {
            startedTransition.mFinishT.merge(transaction);
        }
        try {
            startedTransition.mPlayer.mergeAnimation(iBinder, transitionInfo, transaction, iBinder2, new FakeFinishCallback(i));
        } catch (RemoteException e) {
            Log.wtf(TAG, "RemoteException thrown from KeyguardService transition", e);
        }
        transitionFinishCallback.onTransitionFinished(null);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        this.mKeyguardShowing = z;
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mDreamToken = runningTaskInfo.getActivityType() == 5 ? runningTaskInfo.token : null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        StartedTransition startedTransitionRemove = this.mStartedTransitions.remove(iBinder);
        if (startedTransitionRemove != null) {
            finishAnimationImmediately(iBinder, startedTransitionRemove);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (!handles(transitionInfo)) {
            return false;
        }
        if (isKeyguardGoingAway(transitionInfo)) {
            return startAnimation(this.mExitTransition, "going-away", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (isKeyguardAppearing(transitionInfo)) {
            return startAnimation(this.mAppearTransition, "appearing", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (this.mIsLaunchingActivityOverLockscreen) {
            return false;
        }
        if ((transitionInfo.getFlags() & 64) != 0) {
            if (isKeyguardOccluding(transitionInfo)) {
                return hasOpeningDream(transitionInfo) ? startAnimation(this.mOccludeByDreamTransition, "occlude-by-dream", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback) : startAnimation(this.mOccludeTransition, "occlude", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
            }
            if (isKeyguardUnoccluding(transitionInfo)) {
                return startAnimation(this.mUnoccludeTransition, "unocclude", iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
            }
        }
        Log.i(TAG, "Refused to play keyguard transition: " + transitionInfo);
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class FakeFinishCallback extends IRemoteTransitionFinishedCallback.Stub {
        public /* synthetic */ FakeFinishCallback(int i) {
            this();
        }

        public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        }

        private FakeFinishCallback() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExternalThread
    /* loaded from: classes4.dex */
    final class KeyguardTransitionsImpl implements KeyguardTransitions {
        private KeyguardTransitionsImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$register$0(IRemoteTransition iRemoteTransition, IRemoteTransition iRemoteTransition2, IRemoteTransition iRemoteTransition3, IRemoteTransition iRemoteTransition4, IRemoteTransition iRemoteTransition5) {
            KeyguardTransitionHandler.this.mExitTransition = iRemoteTransition;
            KeyguardTransitionHandler.this.mAppearTransition = iRemoteTransition2;
            KeyguardTransitionHandler.this.mOccludeTransition = iRemoteTransition3;
            KeyguardTransitionHandler.this.mOccludeByDreamTransition = iRemoteTransition4;
            KeyguardTransitionHandler.this.mUnoccludeTransition = iRemoteTransition5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setLaunchingActivityOverLockscreen$1(boolean z) {
            KeyguardTransitionHandler.this.mIsLaunchingActivityOverLockscreen = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startKeyguardTransition$2(boolean z, WindowContainerTransaction windowContainerTransaction) {
            KeyguardTransitionHandler.this.mTransitions.startTransition(z ? 3 : 4, windowContainerTransaction, KeyguardTransitionHandler.this);
        }

        @Override // com.android.wm.shell.keyguard.KeyguardTransitions
        public void register(IRemoteTransition iRemoteTransition, IRemoteTransition iRemoteTransition2, IRemoteTransition iRemoteTransition3, IRemoteTransition iRemoteTransition4, IRemoteTransition iRemoteTransition5) {
            ShellExecutor shellExecutor = KeyguardTransitionHandler.this.mMainExecutor;
            KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2 keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2 = new KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2();
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2.f$0 = this;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2.f$1 = iRemoteTransition;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2.f$2 = iRemoteTransition2;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2.f$3 = iRemoteTransition3;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2.f$4 = iRemoteTransition4;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2.f$5 = iRemoteTransition5;
            VarHandle.storeStoreFence();
            shellExecutor.execute(keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.keyguard.KeyguardTransitions
        public void registerOccludingTaskListener(@NonNull ShellTaskOrganizer.KeyguardOccludingTaskListener keyguardOccludingTaskListener) {
            KeyguardTransitionHandler.this.mShellTaskOrganizer.addKeyguardOccludingTaskListener(keyguardOccludingTaskListener);
        }

        @Override // com.android.wm.shell.keyguard.KeyguardTransitions
        public void setLaunchingActivityOverLockscreen(boolean z) {
            ShellExecutor shellExecutor = KeyguardTransitionHandler.this.mMainExecutor;
            KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0 keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0 = new KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0();
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0.f$0 = this;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.keyguard.KeyguardTransitions
        public void startKeyguardTransition(boolean z, boolean z2) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.addKeyguardState(new KeyguardState.Builder().setKeyguardShowing(z).setAodShowing(z2).build());
            if (KeyguardTransitionHandler.ENABLE_NEW_KEYGUARD_SHELL_TRANSITIONS && !z && KeyguardTransitionHandler.this.mDreamToken != null) {
                windowContainerTransaction.removeTask(KeyguardTransitionHandler.this.mDreamToken);
            }
            ShellExecutor shellExecutor = KeyguardTransitionHandler.this.mMainExecutor;
            KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1 keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1 = new KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1();
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1.f$0 = this;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1.f$1 = z;
            keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1.f$2 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            shellExecutor.execute(keyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.keyguard.KeyguardTransitions
        public void unregisterOccludingTaskListener(@NonNull ShellTaskOrganizer.KeyguardOccludingTaskListener keyguardOccludingTaskListener) {
            KeyguardTransitionHandler.this.mShellTaskOrganizer.removeKeyguardOccludingTaskListener(keyguardOccludingTaskListener);
        }

        public /* synthetic */ KeyguardTransitionsImpl(KeyguardTransitionHandler keyguardTransitionHandler, int i) {
            this();
        }
    }

    private boolean startAnimation(IRemoteTransition iRemoteTransition, String str, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (iRemoteTransition == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -4569412050464721290L, 0L, String.valueOf(str));
            }
            return false;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8206143507108738884L, 0L, String.valueOf(str), String.valueOf(transitionInfo));
        }
        OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController = OplusFlexibleTaskRotationController.getInstance();
        if (oplusFlexibleTaskRotationController != null) {
            oplusFlexibleTaskRotationController.startKeyguardAnimation(transitionInfo, transaction);
        }
        try {
            this.mStartedTransitions.put(iBinder, new StartedTransition(this, transitionInfo, transaction2, iRemoteTransition));
            iRemoteTransition.startAnimation(iBinder, transitionInfo, transaction, new AnonymousClass2(transaction2, transitionInfo, iBinder, transitionFinishCallback));
            transaction.clear();
            return true;
        } catch (RemoteException e) {
            Log.wtf(TAG, "RemoteException thrown from local IRemoteTransition", e);
            return false;
        }
    }
}
