package com.android.wm.shell.compatui;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.compactwindow.IOplusCompactWindowObserver;
import com.oplus.compactwindow.OplusCompactWindowInfo;
import com.oplus.compatmode.OplusCompatModeManager;
import com.oplus.compatui.LogUtil;
import com.oplus.compatui.OplusCompatUIWindowManager;
import com.oplus.compatui.OplusFullscreenSwitchController;
import com.oplus.compatui.ReflectionHelper;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CompatUIControllerExt {
    private static final String FROM_OPLUS_COMPACT = "oplusCompat";
    private static final String POLICY_COMPACT_FOCUSED_APP = "focusedApp";
    private static final String POLICY_COMPACT_RECETNS_ANIMATION_FINISHED = "recentsAnimationFinished";
    private static final String POLICY_COMPACT_RECETNS_START = "recentsStart";
    private static final String REFRESH_COMPACT_INFO = "refreshCompactInfo";
    private static final String ROTATION = "rotation";
    private static final String ROTATION_CHANGE = "rotatioChange";
    private static final int ROTATION_CHANGE_TIMEOUT_DURATION = 2000;
    private static final String TAG = "CompatUIControllerExt";
    private static final String TOP_IS_FULLSCREEN = "topIsFullscreen";
    private final SparseArray<OplusCompatUIWindowManager> mActiveOplusCompatLayouts = new SparseArray<>(0);
    private CompatUIController mCompatUIController;
    private final Context mContext;
    private final DisplayController mDisplayController;
    private OplusFullscreenSwitchController mFullScreenSwitchController;
    private Handler mHandler;
    private boolean mInFixedRotation;
    private boolean mInRotationChange;
    private ShellExecutor mMainExecutor;
    private Runnable mOnRotationChangeTimeout;
    private IOplusCompactWindowObserver mOplusCompactWindowObserver;
    private final SyncTransactionQueue mSyncQueue;
    private boolean mTopInFullScreen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.compatui.CompatUIControllerExt$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends IOplusCompactWindowObserver.Stub {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:11:0x003d A[PHI: r1
  0x003d: PHI (r1v3 boolean) = (r1v2 boolean), (r1v6 boolean) binds: [B:7:0x0023, B:9:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ void lambda$onCompactWindowStart$0(com.oplus.compactwindow.OplusCompactWindowInfo r11) {
            /*
                r10 = this;
                android.os.Bundle r0 = r11.extension
                java.lang.String r1 = "oplusCompat"
                boolean r0 = r0.containsKey(r1)
                r2 = 0
                if (r0 == 0) goto L13
                android.os.Bundle r0 = r11.extension
                boolean r0 = r0.getBoolean(r1)
                goto L14
            L13:
                r0 = r2
            L14:
                com.android.wm.shell.compatui.CompatUIControllerExt r1 = com.android.wm.shell.compatui.CompatUIControllerExt.this
                boolean r1 = com.android.wm.shell.compatui.CompatUIControllerExt.m7490$$Nest$fgetmInRotationChange(r1)
                android.os.Bundle r3 = r11.extension
                java.lang.String r4 = "rotatioChange"
                boolean r3 = r3.containsKey(r4)
                if (r3 == 0) goto L3d
                android.os.Bundle r1 = r11.extension
                boolean r1 = r1.getBoolean(r4)
                android.os.Bundle r3 = r11.extension
                java.lang.String r4 = "rotation"
                boolean r3 = r3.containsKey(r4)
                if (r3 == 0) goto L3d
                android.os.Bundle r3 = r11.extension
                int r3 = r3.getInt(r4)
                goto L3e
            L3d:
                r3 = r2
            L3e:
                com.android.wm.shell.compatui.CompatUIControllerExt r4 = com.android.wm.shell.compatui.CompatUIControllerExt.this
                boolean r4 = com.android.wm.shell.compatui.CompatUIControllerExt.m7492$$Nest$fgetmTopInFullScreen(r4)
                android.os.Bundle r5 = r11.extension
                java.lang.String r6 = "topIsFullscreen"
                boolean r5 = r5.containsKey(r6)
                if (r5 == 0) goto L55
                android.os.Bundle r4 = r11.extension
                boolean r4 = r4.getBoolean(r6)
            L55:
                android.os.Bundle r5 = r11.extension
                java.lang.String r6 = "refreshCompactInfo"
                boolean r5 = r5.containsKey(r6)
                if (r5 == 0) goto L67
                android.os.Bundle r5 = r11.extension
                boolean r5 = r5.getBoolean(r6)
                goto L68
            L67:
                r5 = r2
            L68:
                android.os.Bundle r6 = r11.extension
                java.lang.String r7 = "recentsStart"
                boolean r6 = r6.containsKey(r7)
                if (r6 == 0) goto L79
                android.os.Bundle r2 = r11.extension
                boolean r2 = r2.getBoolean(r7)
            L79:
                android.os.Bundle r6 = r11.extension
                java.lang.String r7 = "recentsAnimationFinished"
                boolean r6 = r6.containsKey(r7)
                java.lang.String r8 = "onCompactWindowStart "
                if (r6 == 0) goto Lbd
                android.os.Bundle r6 = r11.extension
                boolean r6 = r6.getBoolean(r7)
                android.os.Bundle r7 = r11.extension
                java.lang.String r9 = "focusedApp"
                boolean r7 = r7.containsKey(r9)
                if (r7 == 0) goto L9d
                android.os.Bundle r11 = r11.extension
                java.lang.String r11 = r11.getString(r9)
                goto L9f
            L9d:
                java.lang.String r11 = ""
            L9f:
                com.android.wm.shell.compatui.CompatUIControllerExt r7 = com.android.wm.shell.compatui.CompatUIControllerExt.this
                com.android.wm.shell.compatui.CompatUIControllerExt.m7493$$Nest$mdealFinishRecents(r7, r6, r11)
                com.android.wm.shell.compatui.CompatUIControllerExt r7 = com.android.wm.shell.compatui.CompatUIControllerExt.this
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>(r8)
                r9.append(r6)
                java.lang.String r6 = " focusedApp "
                r9.append(r6)
                r9.append(r11)
                java.lang.String r11 = r9.toString()
                com.android.wm.shell.compatui.CompatUIControllerExt.m7498$$Nest$mlogD(r7, r11)
            Lbd:
                com.android.wm.shell.compatui.CompatUIControllerExt r11 = com.android.wm.shell.compatui.CompatUIControllerExt.this
                java.lang.String r6 = " topFullScreen "
                java.lang.String r7 = " refresh "
                java.lang.StringBuilder r6 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r8, r6, r7, r1, r4)
                java.lang.String r7 = " fromCompatMode "
                java.lang.String r8 = " recentsStart "
                com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r7, r8, r6, r5, r0)
                r6.append(r2)
                java.lang.String r0 = r6.toString()
                com.android.wm.shell.compatui.CompatUIControllerExt.m7498$$Nest$mlogD(r11, r0)
                com.android.wm.shell.compatui.CompatUIControllerExt r11 = com.android.wm.shell.compatui.CompatUIControllerExt.this
                com.android.wm.shell.compatui.CompatUIControllerExt.m7495$$Nest$mdealRotationChange(r11, r1, r3)
                com.android.wm.shell.compatui.CompatUIControllerExt r11 = com.android.wm.shell.compatui.CompatUIControllerExt.this
                com.android.wm.shell.compatui.CompatUIControllerExt.m7497$$Nest$mdealTopFullScreen(r11, r4)
                com.android.wm.shell.compatui.CompatUIControllerExt r11 = com.android.wm.shell.compatui.CompatUIControllerExt.this
                com.android.wm.shell.compatui.CompatUIControllerExt.m7494$$Nest$mdealRefreshCompactInfo(r11, r5)
                com.android.wm.shell.compatui.CompatUIControllerExt r10 = com.android.wm.shell.compatui.CompatUIControllerExt.this
                com.android.wm.shell.compatui.CompatUIControllerExt.m7496$$Nest$mdealStartRecents(r10, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.compatui.CompatUIControllerExt.AnonymousClass1.lambda$onCompactWindowStart$0(com.oplus.compactwindow.OplusCompactWindowInfo):void");
        }

        public void onCompactWindowDied(String str) {
            CompatUIControllerExt.this.logD("onCompactWindowDied " + str);
        }

        public void onCompactWindowExit(OplusCompactWindowInfo oplusCompactWindowInfo) {
            CompatUIControllerExt.this.logD("onCompactWindowExit " + oplusCompactWindowInfo);
        }

        public void onCompactWindowInfoChanged(OplusCompactWindowInfo oplusCompactWindowInfo) {
            CompatUIControllerExt.this.logD("onCompactWindowInfoChanged " + oplusCompactWindowInfo);
        }

        public void onCompactWindowStart(OplusCompactWindowInfo oplusCompactWindowInfo) {
            CompatUIControllerExt.this.logD("onCompactWindowStart " + oplusCompactWindowInfo);
            ShellExecutor shellExecutor = CompatUIControllerExt.this.mMainExecutor;
            CompatUIControllerExt$1$$ExternalSyntheticLambda0 compatUIControllerExt$1$$ExternalSyntheticLambda0 = new CompatUIControllerExt$1$$ExternalSyntheticLambda0();
            compatUIControllerExt$1$$ExternalSyntheticLambda0.f$0 = this;
            compatUIControllerExt$1$$ExternalSyntheticLambda0.f$1 = oplusCompactWindowInfo;
            VarHandle.storeStoreFence();
            shellExecutor.execute(compatUIControllerExt$1$$ExternalSyntheticLambda0);
        }
    }

    public CompatUIControllerExt(Context context, CompatUIController compatUIController, ShellExecutor shellExecutor, DisplayController displayController, SyncTransactionQueue syncTransactionQueue) {
        CompatUIControllerExt$$ExternalSyntheticLambda0 compatUIControllerExt$$ExternalSyntheticLambda0 = new CompatUIControllerExt$$ExternalSyntheticLambda0(1);
        compatUIControllerExt$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnRotationChangeTimeout = compatUIControllerExt$$ExternalSyntheticLambda0;
        this.mOplusCompactWindowObserver = new AnonymousClass1();
        this.mContext = context;
        this.mCompatUIController = compatUIController;
        this.mDisplayController = displayController;
        this.mSyncQueue = syncTransactionQueue;
        this.mMainExecutor = shellExecutor;
        this.mFullScreenSwitchController = new OplusFullscreenSwitchController(context);
        registerCompactWindowObserver();
        notifyCompatUIInit();
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    private OplusCompatUIWindowManager createOplusCompatUiWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        return new OplusCompatUIWindowManager(context, taskInfo, this.mSyncQueue, taskListener, this.mDisplayController.getDisplayLayout(taskInfo.displayId), this);
    }

    private void createOrUpdateOplusCompatLayout(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        OplusCompatUIWindowManager oplusCompatUIWindowManager = this.mActiveOplusCompatLayouts.get(taskInfo.taskId);
        if (oplusCompatUIWindowManager != null) {
            if (oplusCompatUIWindowManager.updateCompatInfo(taskInfo, taskListener, showOnDisplay(oplusCompatUIWindowManager.getDisplayId(), taskInfo))) {
                return;
            }
            this.mActiveOplusCompatLayouts.remove(taskInfo.taskId);
            logV("createOrUpdateOplusCompatLayout: remove taskID " + taskInfo.taskId);
            return;
        }
        if (showOnDisplay(taskInfo.displayId, taskInfo)) {
            OplusCompatUIWindowManager oplusCompatUIWindowManagerCreateOplusCompatUiWindowManager = createOplusCompatUiWindowManager(this.mContext, taskInfo, taskListener);
            try {
                if (oplusCompatUIWindowManagerCreateOplusCompatUiWindowManager.createLayout(showOnDisplay(taskInfo.displayId, taskInfo))) {
                    this.mActiveOplusCompatLayouts.put(taskInfo.taskId, oplusCompatUIWindowManagerCreateOplusCompatUiWindowManager);
                    oplusCompatUIWindowManagerCreateOplusCompatUiWindowManager.showLayout(shouldShowLayout(0));
                    oplusCompatUIWindowManagerCreateOplusCompatUiWindowManager.topInFullScreen(this.mTopInFullScreen);
                    logV("createOrUpdateOplusCompatLayout: add taskId " + taskInfo.taskId);
                }
            } catch (IllegalStateException unused) {
                Log.w(TAG, "createLayout failed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealFinishRecents(boolean z, String str) {
        if (z) {
            this.mFullScreenSwitchController.onFinishRecents(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealRefreshCompactInfo(boolean z) {
        if (z) {
            for (int i = 0; i < this.mActiveOplusCompatLayouts.size(); i++) {
                OplusCompatUIWindowManager oplusCompatUIWindowManager = this.mActiveOplusCompatLayouts.get(this.mActiveOplusCompatLayouts.keyAt(i));
                if (oplusCompatUIWindowManager != null) {
                    oplusCompatUIWindowManager.refreshCompactInfo();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealRotationChange(boolean z, int i) {
        if (z != this.mInRotationChange) {
            this.mInRotationChange = z;
            removeTimeout();
            if (z) {
                scheduleTimeout(2000L);
            }
            logV("dealRotationChange mInRotationChange=" + this.mInRotationChange + " rotation=" + i);
            for (int i2 = 0; i2 < this.mActiveOplusCompatLayouts.size(); i2++) {
                OplusCompatUIWindowManager oplusCompatUIWindowManager = this.mActiveOplusCompatLayouts.get(this.mActiveOplusCompatLayouts.keyAt(i2));
                if (oplusCompatUIWindowManager != null) {
                    oplusCompatUIWindowManager.showLayout(shouldShowLayout(0));
                    if (z) {
                        oplusCompatUIWindowManager.updateToFullBtnLayout(i);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealStartRecents(boolean z) {
        if (z) {
            this.mFullScreenSwitchController.onStartRecents();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealTopFullScreen(boolean z) {
        if (z != this.mTopInFullScreen) {
            this.mTopInFullScreen = z;
            for (int i = 0; i < this.mActiveOplusCompatLayouts.size(); i++) {
                OplusCompatUIWindowManager oplusCompatUIWindowManager = this.mActiveOplusCompatLayouts.get(this.mActiveOplusCompatLayouts.keyAt(i));
                if (oplusCompatUIWindowManager != null) {
                    oplusCompatUIWindowManager.topInFullScreen(this.mTopInFullScreen);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        logD("mOnRotationChangeTimeout");
        dealRotationChange(false, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        CompatUIControllerExt$$ExternalSyntheticLambda0 compatUIControllerExt$$ExternalSyntheticLambda0 = new CompatUIControllerExt$$ExternalSyntheticLambda0(0);
        compatUIControllerExt$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(compatUIControllerExt$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logD(String str) {
        if (LogUtil.getTagWithClassName()) {
            LogUtil.logD(TAG, str);
        } else {
            LogUtil.logD(str);
        }
    }

    private void logV(String str) {
        if (LogUtil.getTagWithClassName()) {
            LogUtil.logV(TAG, str);
        } else {
            LogUtil.logV(str);
        }
    }

    private void notifyCompatUIInit() {
        try {
            OplusCompatModeManager.getInstance().compatUIInit();
        } catch (Throwable th) {
            Log.d(TAG, "compatUIInit error ", th);
        }
    }

    private void registerCompactWindowObserver() {
        try {
            OplusCompatModeManager.getInstance().registerCompactWindowObserver(this.mOplusCompactWindowObserver);
        } catch (Throwable th) {
            Log.d(TAG, "registerCompactWindowObserver ", th);
        }
    }

    private void removeOplusLayouts(int i) {
        OplusCompatUIWindowManager oplusCompatUIWindowManager = this.mActiveOplusCompatLayouts.get(i);
        if (oplusCompatUIWindowManager != null) {
            oplusCompatUIWindowManager.lambda$onDialogEnterAnimationEnded$0();
            logV("removeOplusLayouts: remove taskId " + i);
            this.mActiveOplusCompatLayouts.remove(i);
        }
    }

    private void removeTimeout() {
        this.mHandler.removeCallbacks(this.mOnRotationChangeTimeout);
    }

    private void scheduleTimeout(long j) {
        this.mHandler.postDelayed(this.mOnRotationChangeTimeout, j);
    }

    private boolean shouldShowLayout(int i) {
        return i == 0 && !this.mInRotationChange;
    }

    private boolean showOnDisplay(int i, TaskInfo taskInfo) {
        return i == 0 || ReflectionHelper.isExternalDisplayConnect(taskInfo);
    }

    public void forAllLayouts(Predicate<CompatUIWindowManagerAbstract> predicate, Consumer<CompatUIWindowManagerAbstract> consumer) {
        for (int i = 0; i < this.mActiveOplusCompatLayouts.size(); i++) {
            OplusCompatUIWindowManager oplusCompatUIWindowManager = this.mActiveOplusCompatLayouts.get(this.mActiveOplusCompatLayouts.keyAt(i));
            if (oplusCompatUIWindowManager != null && predicate.test(oplusCompatUIWindowManager)) {
                consumer.accept(oplusCompatUIWindowManager);
            }
        }
    }

    public OplusFullscreenSwitchController getFullscreenSwitchController() {
        return this.mFullScreenSwitchController;
    }

    public boolean isInZoomMode(TaskInfo taskInfo) {
        if (taskInfo == null || !taskInfo.appCompatTaskInfo.hasCompatUI() || taskInfo.getWindowingMode() != 100) {
            return false;
        }
        logV("Need removes the CompatUI if there is size compat activity and in zoom mode for " + taskInfo);
        return true;
    }

    public void onCompatInfoChanged(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        logV("onCompatInfoChanged " + taskInfo);
        createOrUpdateOplusCompatLayout(taskInfo, taskListener);
    }

    public void onFixedRotationFinished(int i) {
        logD(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onFixedRotationFinished  "));
        if (i == 0) {
            this.mInFixedRotation = false;
            for (int i2 = 0; i2 < this.mActiveOplusCompatLayouts.size(); i2++) {
                OplusCompatUIWindowManager oplusCompatUIWindowManager = this.mActiveOplusCompatLayouts.get(this.mActiveOplusCompatLayouts.keyAt(i2));
                if (oplusCompatUIWindowManager != null) {
                    logV("onFixedRotationFinished");
                    oplusCompatUIWindowManager.showLayout(shouldShowLayout(i));
                }
            }
        }
    }

    public void onFixedRotationStarted(int i, int i2) {
        logD(TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "onFixedRotationStarted  ", " "));
        if (i == 0) {
            this.mInFixedRotation = true;
            for (int i3 = 0; i3 < this.mActiveOplusCompatLayouts.size(); i3++) {
                OplusCompatUIWindowManager oplusCompatUIWindowManager = this.mActiveOplusCompatLayouts.get(this.mActiveOplusCompatLayouts.keyAt(i3));
                if (oplusCompatUIWindowManager != null) {
                    logV(ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "onFixedRotationStarted "));
                    oplusCompatUIWindowManager.showLayout(shouldShowLayout(i));
                }
            }
        }
    }

    public void removeLayouts(int i) {
        removeOplusLayouts(i);
    }

    public void topActivityChanged(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2;
        if (runningTaskInfo == null || (activityInfo = runningTaskInfo.topActivityInfo) == null || runningTaskInfo2 == null || (activityInfo2 = runningTaskInfo2.topActivityInfo) == null || activityInfo.name.equals(activityInfo2.name)) {
            return;
        }
        for (int i = 0; i < this.mActiveOplusCompatLayouts.size(); i++) {
            OplusCompatUIWindowManager oplusCompatUIWindowManager = this.mActiveOplusCompatLayouts.get(this.mActiveOplusCompatLayouts.keyAt(i));
            if (oplusCompatUIWindowManager != null) {
                logV("topActivityChanged " + runningTaskInfo.topActivityInfo);
                oplusCompatUIWindowManager.topActivityChanged();
            }
        }
    }
}
