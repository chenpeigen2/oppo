package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Slog;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationAdapter;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.widget.Toast;
import android.window.RemoteTransition;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.ClientFullscreenRequestController;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.ISplitScreen;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.google.android.msdl.domain.MSDLPlayer;
import com.oplus.transition.OplusAnimationController;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SplitScreenController implements SplitDragPolicy.Starter, RemoteCallable<SplitScreenController>, KeyguardChangeListener {
    public static final int ENTER_REASON_DRAG = 2;
    public static final int ENTER_REASON_LAUNCHER = 3;
    public static final int ENTER_REASON_MULTI_INSTANCE = 1;
    public static final int ENTER_REASON_UNKNOWN = 0;
    public static final int EXIT_REASON_APP_DOES_NOT_SUPPORT_MULTIWINDOW = 1;
    public static final int EXIT_REASON_APP_FINISHED = 2;
    public static final int EXIT_REASON_CHILD_TASK_ENTER_BUBBLE = 14;
    public static final int EXIT_REASON_CHILD_TASK_ENTER_PIP = 9;
    public static final int EXIT_REASON_DESKTOP_MODE = 12;
    public static final int EXIT_REASON_DEVICE_FOLDED = 3;
    public static final int EXIT_REASON_DRAG_DIVIDER = 4;
    public static final int EXIT_REASON_DRAG_TO_FULLSCREEN = 15;
    public static final int EXIT_REASON_FULLSCREEN_REQUEST = 13;
    public static final int EXIT_REASON_FULLSCREEN_SHORTCUT = 11;
    public static final int EXIT_REASON_RECREATE_SPLIT = 10;
    public static final int EXIT_REASON_RETURN_HOME = 5;
    public static final int EXIT_REASON_ROOT_TASK_VANISHED = 6;
    public static final int EXIT_REASON_SCREEN_LOCKED = 7;
    public static final int EXIT_REASON_SCREEN_LOCKED_SHOW_ON_TOP = 8;
    public static final int EXIT_REASON_UNKNOWN = 0;
    private static final String TAG = "SplitScreenController";
    private final IActivityTaskManager mActivityTaskManager;
    private final Optional<BubbleController> mBubbleController;
    private final Optional<ClientFullscreenRequestController> mClientFullscreenRequestController;
    private final Context mContext;
    private final DesktopState mDesktopState;
    private final Optional<DesktopTasksController> mDesktopTasksController;
    private final Optional<DesktopUserRepositories> mDesktopUserRepositories;
    private final DisplayController mDisplayController;
    private final DisplayImeController mDisplayImeController;
    private final DisplayInsetsController mDisplayInsetsController;
    private final DragAndDropController mDragAndDropController;
    private SplitScreenControllerExt mExtImpl;
    private final IconProvider mIconProvider;
    private final SplitScreenImpl mImpl;
    private final LaunchAdjacentController mLaunchAdjacentController;
    private final LauncherApps mLauncherApps;
    private final MSDLPlayer mMSDLPlayer;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private final MultiInstanceHelper mMultiInstanceHelpher;
    private final Optional<PackageUpdateController> mPackageUpdateController;
    private final Optional<RecentTasksController> mRecentTasksOptional;
    private final RootDisplayAreaOrganizer mRootDisplayAreaOrganizer;
    private final RootTaskDisplayAreaOrganizer mRootTDAOrganizer;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private final SplitScreenShellCommandHandler mSplitScreenShellCommandHandler = new SplitScreenShellCommandHandler(this);
    private final SplitState mSplitState;

    @VisibleForTesting
    StageCoordinator mStageCoordinator;
    private final SyncTransactionQueue mSyncQueue;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TransactionPool mTransactionPool;
    private final Transitions mTransitions;
    private final Optional<WindowDecorViewModel> mWindowDecorViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    @interface ExitReason {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class ISplitScreenImpl extends ISplitScreen.Stub implements ExternalInterfaceBinder {
        private SplitScreenController mController;
        private final SingleInstanceRemoteListener<SplitScreenController, ISplitScreenListener> mListener;
        private final SingleInstanceRemoteListener<SplitScreenController, ISplitSelectListener> mSelectListener;
        private final SplitScreen.SplitScreenListener mSplitScreenListener = new AnonymousClass1();
        private final SplitScreen.SplitSelectListener mSplitSelectListener = new AnonymousClass2();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.splitscreen.SplitScreenController$ISplitScreenImpl$1, reason: invalid class name */
        class AnonymousClass1 implements SplitScreen.SplitScreenListener {
            public AnonymousClass1() {
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public void onStagePositionChanged(int i, int i2) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = ISplitScreenImpl.this.mListener;
                SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1 splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1 = new SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1();
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1.f$0 = i;
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1.f$1 = i2;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1);
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public void onTaskStageChanged(int i, int i2, boolean z) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = ISplitScreenImpl.this.mListener;
                SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0 = new SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0();
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0.f$0 = i;
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0.f$1 = i2;
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0.f$2 = z;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.splitscreen.SplitScreenController$ISplitScreenImpl$2, reason: invalid class name */
        class AnonymousClass2 implements SplitScreen.SplitSelectListener {
            public AnonymousClass2() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$onRequestEnterSplitSelect$0(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, WindowContainerTransaction windowContainerTransaction, AtomicBoolean atomicBoolean, ISplitSelectListener iSplitSelectListener) {
                iSplitSelectListener.onRequestSplitSelect(runningTaskInfo, i, rect, z, windowContainerTransaction);
                atomicBoolean.set(true);
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitSelectListener
            public boolean onRequestEnterSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, WindowContainerTransaction windowContainerTransaction) {
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                SingleInstanceRemoteListener singleInstanceRemoteListener = ISplitScreenImpl.this.mSelectListener;
                SplitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0 = new SplitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0();
                splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$0 = runningTaskInfo;
                splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$1 = i;
                splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$2 = rect;
                splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$3 = z;
                splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$4 = windowContainerTransaction;
                splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$5 = atomicBoolean;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0);
                return atomicBoolean.get();
            }
        }

        public ISplitScreenImpl(SplitScreenController splitScreenController) {
            this.mController = splitScreenController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0(2);
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda02 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0(3);
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            this.mListener = new SingleInstanceRemoteListener<>(splitScreenController, splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0, splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda02);
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda03 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0(4);
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda03.f$0 = this;
            VarHandle.storeStoreFence();
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda04 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0(5);
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda04.f$0 = this;
            VarHandle.storeStoreFence();
            this.mSelectListener = new SingleInstanceRemoteListener<>(splitScreenController, splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda03, splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda04);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(SplitScreenController splitScreenController) {
            splitScreenController.registerSplitScreenListener(this.mSplitScreenListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$1(SplitScreenController splitScreenController) {
            splitScreenController.unregisterSplitScreenListener(this.mSplitScreenListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$2(SplitScreenController splitScreenController) {
            splitScreenController.registerSplitSelectListener(this.mSplitSelectListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$3(SplitScreenController splitScreenController) {
            splitScreenController.unregisterSplitSelectListener(this.mSplitSelectListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerSplitScreenListener$4(ISplitScreenListener iSplitScreenListener, SplitScreenController splitScreenController) {
            this.mListener.register(iSplitScreenListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerSplitSelectListener$6(ISplitSelectListener iSplitSelectListener, SplitScreenController splitScreenController) {
            this.mSelectListener.register(iSplitSelectListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$startTasks$11(int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId, SplitScreenController splitScreenController) {
            splitScreenController.mStageCoordinator.startTasks(i, bundle, i2, bundle2, i3, i4, remoteTransition, instanceId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$unregisterSplitScreenListener$5(SplitScreenController splitScreenController) {
            this.mListener.unregister();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$unregisterSplitSelectListener$7(SplitScreenController splitScreenController) {
            this.mSelectListener.unregister();
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void exitSplitScreen(int i) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10();
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10.f$0 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "exitSplitScreen", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void exitSplitScreenOnHide(boolean z) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9();
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9.f$0 = z;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "exitSplitScreenOnHide", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9);
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mController = null;
            this.mListener.unregister();
            this.mSelectListener.unregister();
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void registerSplitScreenListener(ISplitScreenListener iSplitScreenListener) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1(1);
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1.f$0 = this;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1.f$1 = iSplitScreenListener;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "registerSplitScreenListener", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void registerSplitSelectListener(ISplitSelectListener iSplitSelectListener) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1(0);
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1.f$0 = this;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1.f$1 = iSplitSelectListener;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "registerSplitSelectListener", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startIntent(PendingIntent pendingIntent, int i, Intent intent, int i2, Bundle bundle, InstanceId instanceId) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2();
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$0 = pendingIntent;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$1 = i;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$2 = intent;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$3 = i2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$4 = bundle;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$5 = instanceId;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "startIntent", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startIntentAndTask(PendingIntent pendingIntent, int i, Bundle bundle, int i2, Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17();
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$0 = pendingIntent;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$1 = i;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$2 = bundle;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$3 = i2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$4 = bundle2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$5 = i3;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$6 = i4;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$7 = remoteTransition;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$8 = instanceId;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "startIntentAndTask", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startIntents(PendingIntent pendingIntent, int i, ShortcutInfo shortcutInfo, Bundle bundle, PendingIntent pendingIntent2, int i2, ShortcutInfo shortcutInfo2, Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13();
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$0 = pendingIntent;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$1 = i;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$2 = shortcutInfo;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$3 = bundle;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$4 = pendingIntent2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$5 = i2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$6 = shortcutInfo2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$7 = bundle2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$8 = i3;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$9 = i4;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$10 = remoteTransition;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$11 = instanceId;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "startIntents", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startShortcut(String str, String str2, int i, Bundle bundle, UserHandle userHandle, InstanceId instanceId) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16();
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$0 = str;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$1 = str2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$2 = i;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$3 = bundle;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$4 = userHandle;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$5 = instanceId;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "startShortcut", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startShortcutAndTask(ShortcutInfo shortcutInfo, Bundle bundle, int i, Bundle bundle2, @SplitScreenConstants.SplitPosition int i2, @SplitScreenConstants.PersistentSnapPosition int i3, RemoteTransition remoteTransition, InstanceId instanceId) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7();
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$0 = shortcutInfo;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$1 = bundle;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$2 = i;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$3 = bundle2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$4 = i2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$5 = i3;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$6 = remoteTransition;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$7 = instanceId;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "startShortcutAndTask", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startTask(int i, int i2, Bundle bundle) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15();
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15.f$0 = i;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15.f$1 = i2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15.f$2 = bundle;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "startTask", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void startTasks(int i, Bundle bundle, int i2, Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8();
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$0 = i;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$1 = bundle;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$2 = i2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$3 = bundle2;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$4 = i3;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$5 = i4;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$6 = remoteTransition;
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$7 = instanceId;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "startTasks", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void switchSplitPosition() {
            executeRemoteCallWithTaskPermission(this.mController, "switchSplitPosition", new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda11());
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void unregisterSplitScreenListener(ISplitScreenListener iSplitScreenListener) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0(0);
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "unregisterSplitScreenListener", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.splitscreen.ISplitScreen
        public void unregisterSplitSelectListener(ISplitSelectListener iSplitSelectListener) {
            SplitScreenController splitScreenController = this.mController;
            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0(1);
            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(splitScreenController, "unregisterSplitSelectListener", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface SplitEnterReason {
    }

    /* renamed from: -$$Nest$mstartIntentAndTask, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m8307$$Nest$mstartIntentAndTask(PendingIntent pendingIntent, int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId, SplitScreenController splitScreenController) {
        splitScreenController.startIntentAndTask(pendingIntent, i, bundle, i2, bundle2, i3, i4, remoteTransition, instanceId);
    }

    /* renamed from: -$$Nest$mstartIntents, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m8308$$Nest$mstartIntents(PendingIntent pendingIntent, int i, ShortcutInfo shortcutInfo, Bundle bundle, PendingIntent pendingIntent2, int i2, ShortcutInfo shortcutInfo2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId, SplitScreenController splitScreenController) {
        splitScreenController.startIntents(pendingIntent, i, shortcutInfo, bundle, pendingIntent2, i2, shortcutInfo2, bundle2, i3, i4, remoteTransition, instanceId);
    }

    public SplitScreenController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, DragAndDropController dragAndDropController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, Optional<WindowDecorViewModel> optional2, Optional<DesktopTasksController> optional3, Optional<DesktopUserRepositories> optional4, StageCoordinator stageCoordinator, MultiInstanceHelper multiInstanceHelper, SplitState splitState, ShellExecutor shellExecutor, Handler handler, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional<BubbleController> optional5, Optional<ClientFullscreenRequestController> optional6, Optional<PackageUpdateController> optional7) {
        int i = 0;
        this.mImpl = new SplitScreenImpl(i, this);
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mSyncQueue = syncTransactionQueue;
        this.mContext = context;
        this.mLauncherApps = (LauncherApps) context.getSystemService(LauncherApps.class);
        this.mRootTDAOrganizer = rootTaskDisplayAreaOrganizer;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mDisplayController = displayController;
        this.mDisplayImeController = displayImeController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mDragAndDropController = dragAndDropController;
        this.mTransitions = transitions;
        this.mTransactionPool = transactionPool;
        this.mIconProvider = iconProvider;
        this.mRecentTasksOptional = optional;
        this.mLaunchAdjacentController = launchAdjacentController;
        this.mWindowDecorViewModel = optional2;
        this.mDesktopTasksController = optional3;
        this.mDesktopUserRepositories = optional4;
        this.mStageCoordinator = stageCoordinator;
        this.mMultiInstanceHelpher = multiInstanceHelper;
        this.mSplitState = splitState;
        this.mRootDisplayAreaOrganizer = rootDisplayAreaOrganizer;
        this.mActivityTaskManager = iActivityTaskManager;
        this.mDesktopState = desktopState;
        this.mMSDLPlayer = mSDLPlayer;
        this.mBubbleController = optional5;
        this.mClientFullscreenRequestController = optional6;
        this.mPackageUpdateController = optional7;
        if (ActivityTaskManager.supportsSplitScreenMultiWindow(context)) {
            SplitScreenController$$ExternalSyntheticLambda1 splitScreenController$$ExternalSyntheticLambda1 = new SplitScreenController$$ExternalSyntheticLambda1(i);
            splitScreenController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(splitScreenController$$ExternalSyntheticLambda1, this);
        }
        this.mExtImpl = new SplitScreenControllerExt(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new ISplitScreenImpl(this);
    }

    public static String exitReasonToString(int i) {
        switch (i) {
            case 0:
                return "UNKNOWN_EXIT";
            case 1:
                return "APP_DOES_NOT_SUPPORT_MULTIWINDOW";
            case 2:
                return "APP_FINISHED";
            case 3:
                return "DEVICE_FOLDED";
            case 4:
                return "DRAG_DIVIDER";
            case 5:
                return "RETURN_HOME";
            case 6:
                return "ROOT_TASK_VANISHED";
            case 7:
                return "SCREEN_LOCKED";
            case 8:
                return "SCREEN_LOCKED_SHOW_ON_TOP";
            case 9:
                return "CHILD_TASK_ENTER_PIP";
            case 10:
                return "RECREATE_SPLIT";
            case 11:
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "unknown reason, reason int = ");
            case 12:
                return "DESKTOP_MODE";
            case 13:
                return "FULLSCREEN_REQUEST";
            case 14:
                return "CHILD_TASK_ENTER_BUBBLE";
            case 15:
                return "EXIT_REASON_DRAG_TO_FULLSCREEN";
        }
    }

    private String getDestinationPackageName(String str) {
        String destinationPackage;
        try {
            destinationPackage = this.mActivityTaskManager.getDestinationPackage(str);
            if (destinationPackage != null && !destinationPackage.equals(str) && ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8562979063092071054L, 0L, String.valueOf(str), destinationPackage);
            }
        } catch (RemoteException | NullPointerException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8456735621369181517L, 0L, String.valueOf(str), String.valueOf(e.getMessage()));
            }
        }
        return destinationPackage != null ? destinationPackage : str;
    }

    private String getPackageName(@SplitScreenConstants.SplitPosition int i, WindowContainerToken windowContainerToken) {
        TaskInfo taskInfo = getTaskInfo(i, windowContainerToken);
        if (taskInfo != null) {
            return ComponentUtils.getPackageName(taskInfo.baseIntent);
        }
        return null;
    }

    private int getTaskId(TaskInfo taskInfo) {
        if (taskInfo != null) {
            return taskInfo.taskId;
        }
        return -1;
    }

    private TaskInfo getTaskInfo(@SplitScreenConstants.SplitPosition int i, WindowContainerToken windowContainerToken) {
        if (isSplitScreenVisible()) {
            return getTaskInfo(i);
        }
        Optional<RecentTasksController> optional = this.mRecentTasksOptional;
        SplitScreenController$$ExternalSyntheticLambda0 splitScreenController$$ExternalSyntheticLambda0 = new SplitScreenController$$ExternalSyntheticLambda0();
        splitScreenController$$ExternalSyntheticLambda0.f$0 = windowContainerToken;
        VarHandle.storeStoreFence();
        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) optional.map(splitScreenController$$ExternalSyntheticLambda0).orElse(null);
        if (SplitScreenUtils.isValidToSplit(runningTaskInfo)) {
            return runningTaskInfo;
        }
        return null;
    }

    private int getUserId(@SplitScreenConstants.SplitPosition int i, WindowContainerToken windowContainerToken) {
        TaskInfo taskInfo = getTaskInfo(i, windowContainerToken);
        if (taskInfo != null) {
            return taskInfo.userId;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ActivityManager.RunningTaskInfo lambda$getTaskInfo$4(WindowContainerToken windowContainerToken, RecentTasksController recentTasksController) {
        return recentTasksController.getTopRunningTask(windowContainerToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$0(WindowDecorViewModel windowDecorViewModel) {
        windowDecorViewModel.setSplitScreenController(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$1(DesktopTasksController desktopTasksController) {
        desktopTasksController.setSplitScreenController(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$2(ClientFullscreenRequestController clientFullscreenRequestController) {
        new SplitScreenFullscreenRequestHandler(this.mTaskOrganizer, this.mStageCoordinator, clientFullscreenRequestController);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ActivityManager.RecentTaskInfo lambda$startIntent$3(ComponentName componentName, int i, WindowContainerToken windowContainerToken, RecentTasksController recentTasksController) {
        return recentTasksController.findTaskInBackground(componentName, i, windowContainerToken);
    }

    private boolean matchPackageAndUser(String str, int i, String str2, int i2) {
        int i3 = 0;
        if (str == null || str2 == null) {
            return false;
        }
        PackageAndUser packageAndUser = new PackageAndUser(str2, i2, i3);
        if (new PackageAndUser(str, i, i3).equals(packageAndUser)) {
            return true;
        }
        return new PackageAndUser(getDestinationPackageName(str), i, i3).equals(packageAndUser);
    }

    private boolean moveToStage(int i, @SplitScreenConstants.SplitPosition int i2, WindowContainerTransaction windowContainerTransaction) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown taskId"));
            return false;
        }
        if (!isTaskInSplitScreen(i)) {
            return this.mStageCoordinator.moveToStage(runningTaskInfo, i2, windowContainerTransaction);
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "taskId is in split"));
        return false;
    }

    private SurfaceControl reparentSplitTasksForAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, SurfaceControl.Transaction transaction, String str) {
        SurfaceControl.Builder callsite = new SurfaceControl.Builder().setContainerLayer().setName("RecentsAnimationSplitTasks").setHidden(false).setCallsite(str);
        this.mRootTDAOrganizer.attachToDisplayArea(0, callsite);
        SurfaceControl surfaceControlBuild = callsite.build();
        for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
            transaction.reparent(remoteAnimationTarget.leash, surfaceControlBuild);
            SurfaceControl surfaceControl = remoteAnimationTarget.leash;
            Rect rect = remoteAnimationTarget.screenSpaceBounds;
            transaction.setPosition(surfaceControl, rect.left, rect.top);
        }
        return surfaceControlBuild;
    }

    private Intent resolveWidgetFillinIntent(Intent intent, boolean z) {
        if (z && intent != null) {
            intent.addFlags(134217728);
            return intent;
        }
        if (intent != null) {
            return intent;
        }
        if (!z) {
            return null;
        }
        Intent intent2 = new Intent();
        intent2.addFlags(134217728);
        return intent2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startIntentAndTask(PendingIntent pendingIntent, int i, Bundle bundle, int i2, Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
        int i5;
        if (this.mRecentTasksOptional.isEmpty()) {
            Log.w(TAG, SplitScreenUtils.splitFailureMessage("startIntentAndTask", "Recent tasks controller not initialized"));
            return;
        }
        RecentTasksController recentTasksController = this.mRecentTasksOptional.get();
        String packageName = ComponentUtils.getPackageName(pendingIntent);
        boolean z = false;
        if (!matchPackageAndUser(packageName, i, ComponentUtils.getPackageName(i2, recentTasksController), SplitScreenUtils.getUserId(i2, recentTasksController))) {
            i5 = i2;
        } else if (this.mMultiInstanceHelpher.supportsMultiInstanceSplit(MultiInstanceHelper.getComponent(pendingIntent), i)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2564351321352908886L, 0L, null);
            }
            z = true;
            i5 = i2;
        } else {
            this.mRecentTasksOptional.get().removeSplitPair(i2);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2175723388761225132L, 0L, null);
            }
            Log.w(TAG, SplitScreenUtils.splitFailureMessage("startIntentAndTask", "app package " + packageName + " does not support multi-instance"));
            Toast.makeText(this.mContext, R.string.dock_multi_instances_not_supported_text, 0).show();
            i5 = -1;
        }
        this.mStageCoordinator.startIntentAndTask(pendingIntent, bundle2 != null ? resolveWidgetFillinIntent((Intent) bundle2.getParcelable("key_extra_widget_intent", Intent.class), z) : null, bundle, i5, bundle2, i3, i4, remoteTransition, instanceId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startIntents(PendingIntent pendingIntent, int i, ShortcutInfo shortcutInfo, Bundle bundle, PendingIntent pendingIntent2, int i2, ShortcutInfo shortcutInfo2, Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
        PendingIntent pendingIntent3;
        Intent intent;
        String packageName = ComponentUtils.getPackageName(pendingIntent);
        String destinationPackageName = getDestinationPackageName(ComponentUtils.getPackageName(pendingIntent2));
        ActivityOptions activityOptionsFromBundle = bundle != null ? ActivityOptions.fromBundle(bundle) : ActivityOptions.makeBasic();
        ActivityOptions activityOptionsFromBundle2 = bundle2 != null ? ActivityOptions.fromBundle(bundle2) : ActivityOptions.makeBasic();
        boolean z = false;
        if (!matchPackageAndUser(packageName, i, destinationPackageName, i2)) {
            pendingIntent3 = pendingIntent2;
            intent = null;
        } else if (this.mMultiInstanceHelpher.supportsMultiInstanceSplit(MultiInstanceHelper.getComponent(pendingIntent), i)) {
            Intent intent2 = new Intent();
            intent2.addFlags(134217728);
            if (shortcutInfo != null) {
                activityOptionsFromBundle.setApplyMultipleTaskFlagForShortcut(true);
            }
            if (shortcutInfo2 != null) {
                activityOptionsFromBundle2.setApplyMultipleTaskFlagForShortcut(true);
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2564351321352908886L, 0L, null);
            }
            pendingIntent3 = pendingIntent2;
            intent = intent2;
            z = true;
        } else {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2175723388761225132L, 0L, null);
            }
            Log.w(TAG, SplitScreenUtils.splitFailureMessage("startIntents", "app package " + packageName + " does not support multi-instance"));
            Toast.makeText(this.mContext, R.string.dock_multi_instances_not_supported_text, 0).show();
            intent = null;
            pendingIntent3 = null;
        }
        this.mStageCoordinator.startIntents(pendingIntent, intent, shortcutInfo, activityOptionsFromBundle.toBundle(), pendingIntent3, bundle2 != null ? resolveWidgetFillinIntent((Intent) bundle2.getParcelable("key_extra_widget_intent", Intent.class), z) : null, shortcutInfo2, activityOptionsFromBundle2.toBundle(), i3, i4, remoteTransition, instanceId);
    }

    public void adjustChangeForFlexibleMinimizeIfNeed(Transitions.ActiveTransition activeTransition, SurfaceControl.Transaction transaction) {
        this.mTaskOrganizer.adjustChangeForFlexibleMinimizeIfNeed(activeTransition, transaction);
    }

    public SplitScreen asSplitScreen() {
        return this.mImpl;
    }

    public void attachToDisplayArea(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        this.mRootTDAOrganizer.attachToDisplayArea(i, surfaceControl, transaction);
    }

    public void closeTask(int i) {
        this.mStageCoordinator.closeTask(i);
    }

    public StageCoordinator createStageCoordinator() {
        return StageCoordinatorAbstract.createStageCoordinator(this.mContext, 0, this.mSyncQueue, this.mTaskOrganizer, this.mDisplayController, this.mDisplayImeController, this.mDisplayInsetsController, this.mTransitions, this.mTransactionPool, this.mIconProvider, this.mMainExecutor, this.mMainHandler, this.mRecentTasksOptional, this.mLaunchAdjacentController, this.mWindowDecorViewModel, this.mSplitState, this.mDesktopTasksController, this.mDesktopUserRepositories, this.mRootTDAOrganizer, this.mRootDisplayAreaOrganizer, this.mDesktopState, this.mActivityTaskManager, this.mMSDLPlayer, this.mBubbleController, this.mPackageUpdateController);
    }

    @SplitScreenConstants.SplitIndex
    public int determineNewInstanceIndex(ActivityManager.RunningTaskInfo runningTaskInfo) {
        throw new IllegalStateException("Use determineNewInstancePosition");
    }

    public int determineNewInstancePosition(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return (runningTaskInfo.getWindowingMode() == 1 || getSplitPosition(runningTaskInfo.taskId) == 0) ? 1 : 0;
    }

    public void dump(PrintWriter printWriter, String str) {
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        if (stageCoordinator != null) {
            stageCoordinator.dump(printWriter, str);
        }
    }

    @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
    public void enterSplitScreen(int i, boolean z) {
        enterSplitScreen(i, z, new WindowContainerTransaction());
    }

    @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
    public void exitSplitScreen(int i, int i2) {
        this.mStageCoordinator.dismissSplitScreen(i, i2);
    }

    public void exitSplitScreenOnHide(boolean z) {
        this.mStageCoordinator.exitSplitScreenOnHide(z);
    }

    public void finishEnterSplitScreen(SurfaceControl.Transaction transaction) {
        this.mStageCoordinator.finishEnterSplitScreen(transaction);
    }

    public int getActivateSplitPosition(TaskInfo taskInfo) {
        return this.mStageCoordinator.getActivateSplitPosition(taskInfo);
    }

    public ActivityManager.RunningTaskInfo[] getAllTaskInfos() {
        ActivityManager.RunningTaskInfo taskInfo = getTaskInfo(0);
        ActivityManager.RunningTaskInfo taskInfo2 = getTaskInfo(1);
        return (taskInfo == null || taskInfo2 == null) ? new ActivityManager.RunningTaskInfo[0] : new ActivityManager.RunningTaskInfo[]{taskInfo, taskInfo2};
    }

    public ActivityManager.RunningTaskInfo getBracketModeTaskInfo() {
        return this.mTaskOrganizer.getBracketModeTaskInfo();
    }

    public ActivityManager.RunningTaskInfo getCompactModeTaskInfo() {
        return this.mTaskOrganizer.getCompactModeTaskInfo();
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    public DesktopState getDesktopState() {
        return this.mDesktopState;
    }

    public SplitScreenControllerExt getExtImpl() {
        return this.mExtImpl;
    }

    public ActivityManager.RunningTaskInfo getHomeOrRecentsTaskInfo() {
        return this.mTaskOrganizer.getHomeOrRecentsTaskInfo();
    }

    public Rect getMainRect() {
        return new Rect();
    }

    public SplitMultiDisplayProvider getMultiDisplayProvider() {
        return this.mStageCoordinator;
    }

    public void getRefStageBounds(Rect rect, Rect rect2) {
        this.mStageCoordinator.getRefStageBounds(rect, rect2);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public Rect getSideRect() {
        return new Rect();
    }

    @SplitScreenConstants.SplitPosition
    public int getSplitPosition(int i) {
        return this.mStageCoordinator.getSplitPosition(i);
    }

    public void getStageBounds(Rect rect, Rect rect2) {
        this.mStageCoordinator.getStageBounds(rect, rect2);
    }

    @SplitScreen.StageType
    public int getStageOfTask(int i) {
        return this.mStageCoordinator.getCurrentStageTypeOfTask(i);
    }

    public int getTaskInSplitAt(int i, int i2) {
        return this.mStageCoordinator.getTaskIdAt(i, i2);
    }

    public StageCoordinator getTransitionHandler() {
        return this.mStageCoordinator;
    }

    public ActivityManager.RunningTaskInfo getVisibleStandardFullscreenTaskInfo() {
        return this.mTaskOrganizer.getVisibleStandardFullscreenTaskInfo();
    }

    public void goToFullscreenFromSplit() {
        if (this.mStageCoordinator.isSplitActive()) {
            this.mStageCoordinator.goToFullscreenFromSplit();
        }
    }

    public boolean isDividerFlinging() {
        return this.mStageCoordinator.isDividerFlinging();
    }

    public boolean isInSplitScreenMode() {
        return false;
    }

    public boolean isLaunchToSplit(TaskInfo taskInfo) {
        return this.mStageCoordinator.isLaunchToSplit(taskInfo);
    }

    public boolean isLeftRightSplit() {
        return this.mStageCoordinator.isLeftRightSplit();
    }

    public boolean isSplitScreenFocused() {
        return this.mStageCoordinator.isSplitScreenFocused();
    }

    public boolean isSplitScreenReady() {
        return this.mStageCoordinator != null;
    }

    public boolean isSplitScreenVisible() {
        return this.mStageCoordinator.isSplitScreenVisible();
    }

    public boolean isStatusBarImmersive() {
        return this.mStageCoordinator.isStatusBarImmersive();
    }

    public boolean isTaskInSplitScreen(int i) {
        return this.mStageCoordinator.getCurrentStageTypeOfTask(i) != -1;
    }

    public boolean isTaskInSplitScreenForeground(int i) {
        return isTaskInSplitScreen(i) && isSplitScreenVisible();
    }

    public boolean isTaskRootOrStageRoot(int i) {
        return this.mStageCoordinator.isRootOrStageRoot(i);
    }

    public void moveTaskToFullscreen(int i, int i2) {
        this.mStageCoordinator.moveTaskToFullscreen(i, i2);
    }

    public boolean moveToSideStage(int i, @SplitScreenConstants.SplitPosition int i2) {
        return moveToStage(i, i2, new WindowContainerTransaction());
    }

    public void onDroppedToSplit(@SplitScreenConstants.SplitPosition int i, InstanceId instanceId) {
        this.mStageCoordinator.onDroppedToSplit(i, instanceId);
    }

    @VisibleForTesting
    public void onInit() {
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        SplitScreenController$$ExternalSyntheticLambda2 splitScreenController$$ExternalSyntheticLambda2 = new SplitScreenController$$ExternalSyntheticLambda2();
        splitScreenController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(splitScreenController$$ExternalSyntheticLambda2, this);
        this.mShellCommandHandler.addCommandCallback("splitscreen", this.mSplitScreenShellCommandHandler, this);
        this.mShellController.addKeyguardChangeListener(this);
        ShellController shellController = this.mShellController;
        SplitScreenController$$ExternalSyntheticLambda3 splitScreenController$$ExternalSyntheticLambda3 = new SplitScreenController$$ExternalSyntheticLambda3();
        splitScreenController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(ISplitScreen.DESCRIPTOR, splitScreenController$$ExternalSyntheticLambda3, this);
        if (this.mStageCoordinator == null) {
            this.mStageCoordinator = createStageCoordinator();
        }
        DragAndDropController dragAndDropController = this.mDragAndDropController;
        if (dragAndDropController != null) {
            dragAndDropController.setSplitScreenController(this);
        }
        Optional<WindowDecorViewModel> optional = this.mWindowDecorViewModel;
        SplitScreenController$$ExternalSyntheticLambda4 splitScreenController$$ExternalSyntheticLambda4 = new SplitScreenController$$ExternalSyntheticLambda4(0);
        splitScreenController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(splitScreenController$$ExternalSyntheticLambda4);
        Optional<DesktopTasksController> optional2 = this.mDesktopTasksController;
        SplitScreenController$$ExternalSyntheticLambda4 splitScreenController$$ExternalSyntheticLambda42 = new SplitScreenController$$ExternalSyntheticLambda4(1);
        splitScreenController$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        optional2.ifPresent(splitScreenController$$ExternalSyntheticLambda42);
        Optional<ClientFullscreenRequestController> optional3 = this.mClientFullscreenRequestController;
        SplitScreenController$$ExternalSyntheticLambda4 splitScreenController$$ExternalSyntheticLambda43 = new SplitScreenController$$ExternalSyntheticLambda4(2);
        splitScreenController$$ExternalSyntheticLambda43.f$0 = this;
        VarHandle.storeStoreFence();
        optional3.ifPresent(splitScreenController$$ExternalSyntheticLambda43);
        this.mExtImpl.onOrganizerRegistered(this.mContext, this, this.mStageCoordinator, this.mTaskOrganizer, this.mSyncQueue, this.mTransactionPool, this.mMainExecutor, this.mMainHandler);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        this.mStageCoordinator.onKeyguardStateChanged(z, z2);
    }

    public void onPipExpandToSplit(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mStageCoordinator.onPipExpandToSplit(windowContainerTransaction, runningTaskInfo);
    }

    public void onStartedGoingToSleep() {
        this.mStageCoordinator.onStartedGoingToSleep();
    }

    public void onStartedWakingUp() {
        this.mStageCoordinator.onStartedWakingUp();
    }

    public void prepareEnterSplitScreen(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        this.mStageCoordinator.prepareEnterSplitScreen(windowContainerTransaction, runningTaskInfo, i, false, -1);
    }

    public void prepareExitSplitScreen(WindowContainerTransaction windowContainerTransaction, @SplitScreen.StageType int i, int i2) {
        this.mStageCoordinator.prepareExitSplitScreen(i, windowContainerTransaction, i2);
        this.mStageCoordinator.setDividerVisibility(false, null);
        this.mStageCoordinator.clearSplitPairedInRecents(i2);
        this.mStageCoordinator.onExitingSplit();
    }

    public void registerSplitScreenListener(SplitScreen.SplitScreenListener splitScreenListener) {
        this.mStageCoordinator.registerSplitScreenListener(splitScreenListener);
    }

    public void registerSplitSelectListener(SplitScreen.SplitSelectListener splitSelectListener) {
        this.mStageCoordinator.registerSplitSelectListener(splitSelectListener);
    }

    public boolean requestEnterSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, WindowContainerTransaction windowContainerTransaction) {
        if (z || windowContainerTransaction == null) {
            return this.mStageCoordinator.requestEnterSplitSelect(runningTaskInfo, i, rect, z, windowContainerTransaction);
        }
        Path$$ExternalSyntheticBUOutline0.m("Must be starting recents to include a wct");
        return false;
    }

    public void setSideStagePosition(@SplitScreenConstants.SplitPosition int i) {
        this.mStageCoordinator.setSideStagePosition(i, null);
    }

    public void setSplitscreenFocus(boolean z) {
        if (this.mStageCoordinator.isSplitActive()) {
            this.mStageCoordinator.grantFocusToPosition(z);
        }
    }

    public void startIntent(PendingIntent pendingIntent, int i, Intent intent, @SplitScreenConstants.SplitPosition int i2, Bundle bundle, WindowContainerToken windowContainerToken, WindowContainerTransaction windowContainerTransaction, boolean z, @SplitScreenConstants.SplitIndex int i3, int i4) {
        int i5;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
            i5 = i2;
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7397366169021201346L, 68L, String.valueOf(pendingIntent), Long.valueOf(i), String.valueOf(intent), Long.valueOf(i5));
        } else {
            i5 = i2;
        }
        Intent intent2 = intent == null ? new Intent() : intent;
        intent2.addFlags(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION);
        String packageName = getPackageName(SplitScreenUtils.reverseSplitPosition(i5), windowContainerToken);
        int userId = getUserId(SplitScreenUtils.reverseSplitPosition(i5), windowContainerToken);
        ComponentName component = pendingIntent.getIntent().getComponent();
        ActivityManager.RecentTaskInfo recentTaskInfo = null;
        if (!z) {
            Optional<RecentTasksController> optional = this.mRecentTasksOptional;
            SplitScreenController$$ExternalSyntheticLambda7 splitScreenController$$ExternalSyntheticLambda7 = new SplitScreenController$$ExternalSyntheticLambda7();
            splitScreenController$$ExternalSyntheticLambda7.f$0 = component;
            splitScreenController$$ExternalSyntheticLambda7.f$1 = i;
            splitScreenController$$ExternalSyntheticLambda7.f$2 = windowContainerToken;
            VarHandle.storeStoreFence();
            recentTaskInfo = (ActivityManager.RecentTaskInfo) optional.map(splitScreenController$$ExternalSyntheticLambda7).orElse(null);
        }
        if (recentTaskInfo != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 499723348482210341L, 0L, String.valueOf(recentTaskInfo));
            }
            this.mStageCoordinator.startTask(recentTaskInfo.taskId, i5, bundle, windowContainerToken, i3);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4518717401423163906L, 0L, null);
                return;
            }
            return;
        }
        String packageName2 = ComponentUtils.getPackageName(pendingIntent);
        if (matchPackageAndUser(packageName2, i, packageName, userId)) {
            if (!this.mMultiInstanceHelpher.supportsMultiInstanceSplit(MultiInstanceHelper.getComponent(pendingIntent), i)) {
                if (isSplitScreenVisible()) {
                    this.mStageCoordinator.switchSplitPosition("startIntent");
                    return;
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2175723388761225132L, 0L, null);
                }
                Log.w(TAG, SplitScreenUtils.splitFailureMessage("startIntent", "app package " + packageName2 + " does not support multi-instance"));
                Toast.makeText(this.mContext, R.string.dock_multi_instances_not_supported_text, 0).show();
                return;
            }
            intent2.addFlags(134217728);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2564351321352908886L, 0L, null);
            }
        }
        this.mStageCoordinator.startIntent(pendingIntent, intent2, i2, bundle, windowContainerToken, windowContainerTransaction, i3, i4);
    }

    public void startIntentWithInstanceId(PendingIntent pendingIntent, int i, Intent intent, @SplitScreenConstants.SplitPosition int i2, Bundle bundle, InstanceId instanceId) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1752260962322402115L, 1L, 3L);
        }
        this.mStageCoordinator.getLogger().enterRequested(instanceId, 3);
        startIntent(pendingIntent, i, intent, i2, bundle, null, -1);
    }

    @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
    public void startShortcut(String str, String str2, @SplitScreenConstants.SplitPosition int i, Bundle bundle, UserHandle userHandle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundle);
        int identifier = userHandle.getIdentifier();
        if (matchPackageAndUser(str, identifier, getPackageName(SplitScreenUtils.reverseSplitPosition(i), null), getUserId(SplitScreenUtils.reverseSplitPosition(i), null))) {
            if (!this.mMultiInstanceHelpher.supportsMultiInstanceSplit(MultiInstanceHelper.getShortcutComponent(str, str2, userHandle, this.mLauncherApps), identifier)) {
                if (isSplitScreenVisible()) {
                    this.mStageCoordinator.switchSplitPosition("startShortcut");
                    return;
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2175723388761225132L, 0L, null);
                }
                Log.w(TAG, SplitScreenUtils.splitFailureMessage("startShortcut", "app package " + str + " does not support multi-instance"));
                Toast.makeText(this.mContext, R.string.dock_multi_instances_not_supported_text, 0).show();
                return;
            }
            activityOptionsFromBundle.setApplyMultipleTaskFlagForShortcut(true);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2564351321352908886L, 0L, null);
            }
        }
        this.mStageCoordinator.startShortcut(str, str2, i, activityOptionsFromBundle.toBundle(), userHandle);
    }

    public void startShortcutAndTask(ShortcutInfo shortcutInfo, Bundle bundle, int i, Bundle bundle2, @SplitScreenConstants.SplitPosition int i2, @SplitScreenConstants.PersistentSnapPosition int i3, RemoteTransition remoteTransition, InstanceId instanceId) {
        int i4;
        if (bundle == null) {
            bundle = new Bundle();
        }
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundle);
        String str = shortcutInfo.getPackage();
        int userId = shortcutInfo.getUserId();
        if (this.mRecentTasksOptional.isEmpty()) {
            Log.w(TAG, SplitScreenUtils.splitFailureMessage("startShortcutAndTask", "Recent tasks controller not initialized"));
            return;
        }
        RecentTasksController recentTasksController = this.mRecentTasksOptional.get();
        if (!matchPackageAndUser(str, userId, ComponentUtils.getPackageName(i, recentTasksController), SplitScreenUtils.getUserId(i, recentTasksController))) {
            i4 = i;
        } else if (this.mMultiInstanceHelpher.supportsMultiInstanceSplit(shortcutInfo.getActivity(), userId)) {
            activityOptionsFromBundle.setApplyMultipleTaskFlagForShortcut(true);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2564351321352908886L, 0L, null);
            }
            i4 = i;
        } else {
            this.mRecentTasksOptional.get().removeSplitPair(i);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2175723388761225132L, 0L, null);
            }
            Log.w(TAG, SplitScreenUtils.splitFailureMessage("startShortcutAndTask", "app package " + str + " does not support multi-instance"));
            Toast.makeText(this.mContext, R.string.dock_multi_instances_not_supported_text, 0).show();
            i4 = -1;
        }
        this.mStageCoordinator.startShortcutAndTask(shortcutInfo, activityOptionsFromBundle.toBundle(), i4, bundle2, i2, i3, remoteTransition, instanceId);
    }

    @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
    public void startTask(int i, @SplitScreenConstants.SplitPosition final int i2, Bundle bundle, WindowContainerToken windowContainerToken) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 3393513473091973382L, 0L, null);
        }
        if (isTaskInSplitScreenForeground(i)) {
            return;
        }
        final int[] iArr = new int[1];
        IRemoteAnimationRunner.Stub stub = new IRemoteAnimationRunner.Stub() { // from class: com.android.wm.shell.splitscreen.SplitScreenController.1
            public void onAnimationCancelled() {
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                SplitScreenController.this.mStageCoordinator.prepareEvictInvisibleChildTasks(windowContainerTransaction);
                SplitScreenController.this.mSyncQueue.queue(windowContainerTransaction);
            }

            public void onAnimationStart(int i3, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                try {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                } catch (RemoteException e) {
                    Slog.e(SplitScreenController.TAG, "Failed to invoke onAnimationFinished", e);
                }
                int i4 = iArr[0];
                if (i4 == 0 || i4 == 2) {
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    SplitScreenController.this.mStageCoordinator.prepareEvictNonOpeningChildTasks(i2, remoteAnimationTargetArr, windowContainerTransaction);
                    SplitScreenController.this.mSyncQueue.queue(windowContainerTransaction);
                }
            }
        };
        Bundle bundleResolveStartStage = this.mStageCoordinator.resolveStartStage(-1, i2, bundle, null);
        RemoteAnimationAdapter remoteAnimationAdapter = new RemoteAnimationAdapter(stub, 0L, 0L);
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundleResolveStartStage);
        activityOptionsFromBundle.update(ActivityOptions.makeRemoteAnimation(remoteAnimationAdapter));
        try {
            iArr[0] = ActivityTaskManager.getService().startActivityFromRecents(i, activityOptionsFromBundle.toBundle());
        } catch (RemoteException e) {
            Slog.e(TAG, "Failed to launch task", e);
        }
    }

    public void startTasks(int i, Bundle bundle, int i2, Bundle bundle2, @SplitScreenConstants.SplitPosition int i3, @SplitScreenConstants.PersistentSnapPosition int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
        this.mStageCoordinator.startTasks(i, bundle, i2, bundle2, i3, i4, remoteTransition, instanceId);
    }

    public void switchSplitPosition(String str) {
        if (isSplitScreenVisible()) {
            this.mStageCoordinator.switchSplitPosition(str);
        }
    }

    public void unregisterSplitScreenListener(SplitScreen.SplitScreenListener splitScreenListener) {
        this.mStageCoordinator.unregisterSplitScreenListener(splitScreenListener);
    }

    public void unregisterSplitSelectListener(SplitScreen.SplitSelectListener splitSelectListener) {
        this.mStageCoordinator.unregisterSplitSelectListener(splitSelectListener);
    }

    public void updateSplitScreenSurfaces(SurfaceControl.Transaction transaction) {
        this.mStageCoordinator.updateSurfaces(transaction);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class PackageAndUser extends Record {
        private final String packageName;
        private final int userId;

        private PackageAndUser(String str, int i) {
            this.packageName = str;
            this.userId = i;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof PackageAndUser)) {
                return false;
            }
            PackageAndUser packageAndUser = (PackageAndUser) obj;
            return this.userId == packageAndUser.userId && Objects.equals(this.packageName, packageAndUser.packageName);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i = this.userId;
            return Objects.hashCode(this.packageName) + (i * 31);
        }

        public String packageName() {
            return this.packageName;
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {this.packageName, Integer.valueOf(this.userId)};
            String[] strArrSplit = "packageName;userId".length() == 0 ? new String[0] : "packageName;userId".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(PackageAndUser.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }

        public int userId() {
            return this.userId;
        }

        public /* synthetic */ PackageAndUser(String str, int i, int i2) {
            this(str, i);
        }
    }

    public void enterSplitScreen(int i, boolean z, WindowContainerTransaction windowContainerTransaction) {
        moveToStage(i, !z ? 1 : 0, windowContainerTransaction);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExternalThread
    class SplitScreenImpl implements SplitScreen {
        private final ArrayMap<SplitScreen.SplitScreenListener, Executor> mExecutors;
        private final SplitScreen.SplitScreenListener mListener;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.splitscreen.SplitScreenController$SplitScreenImpl$1, reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements SplitScreen.SplitScreenListener {
            public AnonymousClass1() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onSplitBoundsChanged$2(int i, Rect rect, Rect rect2, Rect rect3) {
                ((SplitScreen.SplitScreenListener) SplitScreenImpl.this.mExecutors.keyAt(i)).onSplitBoundsChanged(rect, rect2, rect3);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onSplitVisibilityChanged$3(int i, boolean z) {
                ((SplitScreen.SplitScreenListener) SplitScreenImpl.this.mExecutors.keyAt(i)).onSplitVisibilityChanged(z);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onStagePositionChanged$0(int i, int i2, int i3) {
                ((SplitScreen.SplitScreenListener) SplitScreenImpl.this.mExecutors.keyAt(i)).onStagePositionChanged(i2, i3);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onTaskStageChanged$1(int i, int i2, int i3, boolean z) {
                ((SplitScreen.SplitScreenListener) SplitScreenImpl.this.mExecutors.keyAt(i)).onTaskStageChanged(i2, i3, z);
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public void onSplitBoundsChanged(Rect rect, Rect rect2, Rect rect3) {
                for (int i = 0; i < SplitScreenImpl.this.mExecutors.size(); i++) {
                    Executor executor = (Executor) SplitScreenImpl.this.mExecutors.valueAt(i);
                    SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2 splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2 = new SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2();
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2.f$0 = this;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2.f$1 = i;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2.f$2 = rect;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2.f$3 = rect2;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2.f$4 = rect3;
                    VarHandle.storeStoreFence();
                    executor.execute(splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2);
                }
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public void onSplitVisibilityChanged(boolean z) {
                for (int i = 0; i < SplitScreenImpl.this.mExecutors.size(); i++) {
                    Executor executor = (Executor) SplitScreenImpl.this.mExecutors.valueAt(i);
                    SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1 splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1 = new SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1();
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1.f$0 = this;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1.f$1 = i;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1.f$2 = z;
                    VarHandle.storeStoreFence();
                    executor.execute(splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1);
                }
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public void onStagePositionChanged(int i, int i2) {
                for (int i3 = 0; i3 < SplitScreenImpl.this.mExecutors.size(); i3++) {
                    Executor executor = (Executor) SplitScreenImpl.this.mExecutors.valueAt(i3);
                    SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3 splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3 = new SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3();
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3.f$0 = this;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3.f$1 = i3;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3.f$2 = i;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3.f$3 = i2;
                    VarHandle.storeStoreFence();
                    executor.execute(splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3);
                }
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public void onTaskStageChanged(int i, int i2, boolean z) {
                for (int i3 = 0; i3 < SplitScreenImpl.this.mExecutors.size(); i3++) {
                    Executor executor = (Executor) SplitScreenImpl.this.mExecutors.valueAt(i3);
                    SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0 splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0 = new SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0();
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0.f$0 = this;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0.f$1 = i3;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0.f$2 = i;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0.f$3 = i2;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0.f$4 = z;
                    VarHandle.storeStoreFence();
                    executor.execute(splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0);
                }
            }
        }

        private SplitScreenImpl() {
            this.mExecutors = new ArrayMap<>();
            this.mListener = new AnonymousClass1();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerSplitAnimationListener$4(SplitScreen.SplitInvocationListener splitInvocationListener, Executor executor) {
            SplitScreenController.this.mStageCoordinator.registerSplitAnimationListener(splitInvocationListener, executor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerSplitScreenListener$1(SplitScreen.SplitScreenListener splitScreenListener, Executor executor) {
            if (this.mExecutors.size() == 0) {
                SplitScreenController.this.registerSplitScreenListener(this.mListener);
            }
            this.mExecutors.put(splitScreenListener, executor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerSplitScreenListener$2(SplitScreen.SplitScreenListener splitScreenListener) {
            SplitScreenController.this.mStageCoordinator.sendStatusToListener(splitScreenListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setSplitscreenFocus$5(boolean z) {
            SplitScreenController.this.setSplitscreenFocus(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startTasks$0(int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
            SplitScreenController.this.startTasks(i, bundle, i2, bundle2, i3, i4, remoteTransition, instanceId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$unregisterSplitScreenListener$3(SplitScreen.SplitScreenListener splitScreenListener) {
            this.mExecutors.remove(splitScreenListener);
            if (this.mExecutors.size() == 0) {
                SplitScreenController.this.unregisterSplitScreenListener(this.mListener);
            }
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreen
        public void goToFullscreenFromSplit() {
            ShellExecutor shellExecutor = SplitScreenController.this.mMainExecutor;
            SplitScreenController splitScreenController = SplitScreenController.this;
            SplitScreenController$$ExternalSyntheticLambda1 splitScreenController$$ExternalSyntheticLambda1 = new SplitScreenController$$ExternalSyntheticLambda1(3);
            splitScreenController$$ExternalSyntheticLambda1.f$0 = splitScreenController;
            VarHandle.storeStoreFence();
            shellExecutor.execute(splitScreenController$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreen
        public void onStartedGoingToSleep() {
            ShellExecutor shellExecutor = SplitScreenController.this.mMainExecutor;
            SplitScreenController splitScreenController = SplitScreenController.this;
            SplitScreenController$$ExternalSyntheticLambda1 splitScreenController$$ExternalSyntheticLambda1 = new SplitScreenController$$ExternalSyntheticLambda1(2);
            splitScreenController$$ExternalSyntheticLambda1.f$0 = splitScreenController;
            VarHandle.storeStoreFence();
            shellExecutor.execute(splitScreenController$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreen
        public void onStartedWakingUp() {
            ShellExecutor shellExecutor = SplitScreenController.this.mMainExecutor;
            SplitScreenController splitScreenController = SplitScreenController.this;
            SplitScreenController$$ExternalSyntheticLambda1 splitScreenController$$ExternalSyntheticLambda1 = new SplitScreenController$$ExternalSyntheticLambda1(1);
            splitScreenController$$ExternalSyntheticLambda1.f$0 = splitScreenController;
            VarHandle.storeStoreFence();
            shellExecutor.execute(splitScreenController$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreen
        public void registerSplitAnimationListener(SplitScreen.SplitInvocationListener splitInvocationListener, Executor executor) {
            ShellExecutor shellExecutor = SplitScreenController.this.mMainExecutor;
            SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4(0);
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4.f$0 = this;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4.f$1 = splitInvocationListener;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4.f$2 = executor;
            VarHandle.storeStoreFence();
            shellExecutor.execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4);
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreen
        public void registerSplitScreenListener(SplitScreen.SplitScreenListener splitScreenListener, Executor executor) {
            if (this.mExecutors.containsKey(splitScreenListener)) {
                return;
            }
            ShellExecutor shellExecutor = SplitScreenController.this.mMainExecutor;
            int i = 1;
            SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4(i);
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4.f$0 = this;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4.f$1 = splitScreenListener;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4.f$2 = executor;
            VarHandle.storeStoreFence();
            shellExecutor.execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4);
            SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0(i);
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0.f$0 = this;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0.f$1 = splitScreenListener;
            VarHandle.storeStoreFence();
            executor.execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreen
        public void setSplitscreenFocus(boolean z) {
            ShellExecutor shellExecutor = SplitScreenController.this.mMainExecutor;
            SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6();
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6.f$0 = this;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6);
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreen
        public void startTasks(int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
            ShellExecutor shellExecutor = SplitScreenController.this.mMainExecutor;
            SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2();
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2.f$0 = this;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2.f$1 = i;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2.f$2 = bundle;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2.f$3 = i2;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2.f$4 = bundle2;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2.f$5 = i3;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2.f$6 = i4;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2.f$7 = remoteTransition;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2.f$8 = instanceId;
            VarHandle.storeStoreFence();
            shellExecutor.execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreen
        public void unregisterSplitScreenListener(SplitScreen.SplitScreenListener splitScreenListener) {
            ShellExecutor shellExecutor = SplitScreenController.this.mMainExecutor;
            SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0(0);
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0.f$0 = this;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0.f$1 = splitScreenListener;
            VarHandle.storeStoreFence();
            shellExecutor.execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ SplitScreenImpl(int i, SplitScreenController splitScreenController) {
            this();
        }
    }

    public ActivityManager.RunningTaskInfo getTaskInfo(@SplitScreenConstants.SplitPosition int i) {
        if (!isSplitScreenVisible() || i == -1) {
            return null;
        }
        return this.mTaskOrganizer.getRunningTaskInfo(this.mStageCoordinator.getTaskId(i));
    }

    public void startTask(int i, @SplitScreenConstants.SplitPosition int i2, Bundle bundle, WindowContainerToken windowContainerToken, @SplitScreenConstants.SplitIndex int i3) {
        this.mStageCoordinator.startTask(i, i2, bundle, windowContainerToken, i3);
    }

    public void startShortcut(String str, String str2, @SplitScreenConstants.SplitPosition int i, Bundle bundle, UserHandle userHandle, InstanceId instanceId) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7987057462806301533L, 1L, 3L);
        }
        this.mStageCoordinator.getLogger().enterRequested(instanceId, 3);
        startShortcut(str, str2, i, bundle, userHandle);
    }

    @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
    public void startIntent(PendingIntent pendingIntent, int i, Intent intent, @SplitScreenConstants.SplitPosition int i2, Bundle bundle, WindowContainerToken windowContainerToken, @SplitScreenConstants.SplitIndex int i3) {
        startIntent(pendingIntent, i, intent, i2, bundle, windowContainerToken, null, false, i3, 0);
    }
}
