package com.android.wm.shell;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.Log;
import android.util.Slog;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.IOplusTaskOrganizer;
import android.window.OplusStartingWindowExtendedInfo;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import android.window.TransitionInfo;
import androidx.profileinstaller.ProfileInstaller$$ExternalSyntheticLambda0;
import com.android.wm.shell.startingsurface.OplusShellStartingWindowUtils;
import com.android.wm.shell.startingsurface.StartingWindowControllerExt;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.FullScreenCornerGuideTipManager;
import com.oplus.app.IOplusSplitScreenObserver;
import com.oplus.splitscreen.OplusSplitScreenManager;
import com.oplus.splitscreen.ReflectionHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ShellTaskOrganizerExt {
    private static final String CLASS_NAME_TASK_ORGANIZER = "android.window.TaskOrganizer";
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String FIELD_NAME_TASK_ORGANIZER_BINDER_INTERFACE = "mInterface";
    private static final int LAUNCH_SCENARIO_CANVAS = 2;
    private static final int LAUNCH_SCENARIO_FLEXIBLE = 1;
    private static final int SCENARIO_CANVAS_SIZE = 2;
    private static final int SCENARIO_THREE_FLEXIBLE_CANVAS_SIZE = 3;
    private static final String TAG = "ShellTaskOrganizerExt";
    private final IOplusTaskOrganizer mInterface;
    private final ShellTaskOrganizer mOrganizer;
    private final Executor mShellExecutor;
    private final SparseArray<ActivityManager.RunningTaskInfo> mVisibleFlexibleTaskInfos = new SparseArray<>();
    private SparseArray<ActivityManager.RunningTaskInfo> mOldFlexibleTaskInfos = new SparseArray<>();
    private boolean mIsSplitScreenMode = false;
    private boolean mIsMinized = false;
    private boolean mFirstSendRecommend = true;
    private boolean mNeedUpdateRecommend = true;
    private boolean mNeedClearTaskInfo = true;
    private ArrayList<StartingWindowStateChangeListener> mListeners = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface StartingWindowStateChangeListener {
        void onStartingWindowAdding(StartingWindowInfo startingWindowInfo);

        void onStartingWindowRemoving(StartingWindowRemovalInfo startingWindowRemovalInfo);
    }

    public ShellTaskOrganizerExt(ShellTaskOrganizer shellTaskOrganizer) {
        int i = 0;
        IOplusTaskOrganizer.Stub stub = new IOplusTaskOrganizer.Stub() { // from class: com.android.wm.shell.ShellTaskOrganizerExt.1
            public void updateStartingWindowExtendedInfo(OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo, IBinder iBinder) {
                ShellTaskOrganizerExt.this.updateStartingWindowExtendedInfo(oplusStartingWindowExtendedInfo, iBinder);
            }
        };
        this.mInterface = stub;
        this.mOrganizer = shellTaskOrganizer;
        this.mShellExecutor = shellTaskOrganizer != null ? shellTaskOrganizer.getExecutor() : new ProfileInstaller$$ExternalSyntheticLambda0();
        Binder binder = (Binder) OplusShellStartingWindowUtils.getSuperField(shellTaskOrganizer, FIELD_NAME_TASK_ORGANIZER_BINDER_INTERFACE, CLASS_NAME_TASK_ORGANIZER);
        if (binder != null) {
            binder.setExtension(stub.asBinder());
        }
        OplusSplitScreenManager.getInstance().registerSplitScreenObserver(new SplitScreenStateObserver(this, i));
    }

    private boolean isContains() {
        boolean zContains = false;
        for (int i = 0; i < this.mVisibleFlexibleTaskInfos.size(); i++) {
            zContains = this.mOldFlexibleTaskInfos.contains(this.mVisibleFlexibleTaskInfos.valueAt(i).taskId);
            if (!zContains) {
                return zContains;
            }
        }
        return zContains;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStartingWindowExtendedInfo$0(OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo, IBinder iBinder) {
        StartingWindowControllerExt.getManager().updateStartingWindowExtendedInfo(oplusStartingWindowExtendedInfo, iBinder);
    }

    public void addStartingWindowStateChangeListener(@NonNull StartingWindowStateChangeListener startingWindowStateChangeListener) {
        this.mListeners.add(startingWindowStateChangeListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void adjustChangeForExitingMinimizeIfNeed(com.android.wm.shell.transition.Transitions.ActiveTransition r8, android.view.SurfaceControl.Transaction r9) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.ShellTaskOrganizerExt.adjustChangeForExitingMinimizeIfNeed(com.android.wm.shell.transition.Transitions$ActiveTransition, android.view.SurfaceControl$Transaction):void");
    }

    public void adjustChangeForFlexibleMinimizeIfNeed(Transitions.ActiveTransition activeTransition, SurfaceControl.Transaction transaction) {
        int iFlexibleWindowManager_getFlexibleMinimizedTaskId;
        Rect rectFlexibleWindowManager_adjustEndAbsForFlexibleMinimize;
        TransitionInfo transitionInfo;
        ArrayList arrayList = new ArrayList();
        TransitionInfo transitionInfo2 = activeTransition.mInfo;
        if (transitionInfo2 != null) {
            arrayList.add(transitionInfo2);
        }
        ArrayList<Transitions.ActiveTransition> arrayList2 = activeTransition.mMerged;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Transitions.ActiveTransition activeTransition2 = arrayList2.get(i);
                i++;
                Transitions.ActiveTransition activeTransition3 = activeTransition2;
                if (activeTransition3 != null && (transitionInfo = activeTransition3.mInfo) != null && (transitionInfo.getType() == 1 || activeTransition3.mInfo.getType() == 3)) {
                    arrayList.add(activeTransition3.mInfo);
                }
            }
        }
        if (transaction == null || arrayList.isEmpty() || (iFlexibleWindowManager_getFlexibleMinimizedTaskId = ReflectionHelper.FlexibleWindowManager_getFlexibleMinimizedTaskId()) == -1) {
            return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            List changes = ((TransitionInfo) arrayList.get(i2)).getChanges();
            for (int size2 = changes.size() - 1; size2 >= 0; size2--) {
                TransitionInfo.Change change = (TransitionInfo.Change) changes.get(size2);
                if (change.getTaskInfo() != null && change.getTaskInfo().taskId == iFlexibleWindowManager_getFlexibleMinimizedTaskId && (rectFlexibleWindowManager_adjustEndAbsForFlexibleMinimize = ReflectionHelper.FlexibleWindowManager_adjustEndAbsForFlexibleMinimize()) != null && !rectFlexibleWindowManager_adjustEndAbsForFlexibleMinimize.isEmpty() && rectFlexibleWindowManager_adjustEndAbsForFlexibleMinimize.right <= 0 && change.getLeash() != null && change.getLeash().isValid()) {
                    change.setEndAbsBounds(rectFlexibleWindowManager_adjustEndAbsForFlexibleMinimize);
                    transaction.setCrop(change.getLeash(), new Rect(0, 0, rectFlexibleWindowManager_adjustEndAbsForFlexibleMinimize.width(), rectFlexibleWindowManager_adjustEndAbsForFlexibleMinimize.height()));
                    transaction.setPosition(change.getLeash(), change.getEndAbsBounds().left, change.getEndAbsBounds().top);
                    Log.d(TAG, "adjust change for FlexibleMinimize : " + change + ", endAbsBounds: " + rectFlexibleWindowManager_adjustEndAbsForFlexibleMinimize);
                    return;
                }
            }
        }
    }

    public SparseArray<ActivityManager.RunningTaskInfo> getVisibleFlexibleTaskInfo() {
        return this.mVisibleFlexibleTaskInfos;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleRunningTaskInfo(android.app.ActivityManager.RunningTaskInfo r12) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.ShellTaskOrganizerExt.handleRunningTaskInfo(android.app.ActivityManager$RunningTaskInfo):void");
    }

    public boolean isOnCanvas() {
        Log.d(TAG, "isOnCanvas size:" + this.mVisibleFlexibleTaskInfos.size());
        return this.mVisibleFlexibleTaskInfos.size() == 2;
    }

    public boolean isOnThreeFlexibleCanvas() {
        Log.d(TAG, "isOnThreeFlexibleCanvas size:" + this.mVisibleFlexibleTaskInfos.size());
        return this.mVisibleFlexibleTaskInfos.size() == 3;
    }

    public void onStartingWindowAdding(StartingWindowInfo startingWindowInfo) {
        for (int i = 0; i < this.mListeners.size(); i++) {
            this.mListeners.get(i).onStartingWindowAdding(startingWindowInfo);
        }
    }

    public void onStartingWindowRemoving(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        for (int i = 0; i < this.mListeners.size(); i++) {
            this.mListeners.get(i).onStartingWindowRemoving(startingWindowRemovalInfo);
        }
    }

    public void updateStartingWindowExtendedInfo(OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo, IBinder iBinder) {
        Executor executor = this.mShellExecutor;
        ShellTaskOrganizerExt$$ExternalSyntheticLambda0 shellTaskOrganizerExt$$ExternalSyntheticLambda0 = new ShellTaskOrganizerExt$$ExternalSyntheticLambda0();
        shellTaskOrganizerExt$$ExternalSyntheticLambda0.f$0 = oplusStartingWindowExtendedInfo;
        shellTaskOrganizerExt$$ExternalSyntheticLambda0.f$1 = iBinder;
        VarHandle.storeStoreFence();
        executor.execute(shellTaskOrganizerExt$$ExternalSyntheticLambda0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class SplitScreenStateObserver extends IOplusSplitScreenObserver.Stub {
        private SplitScreenStateObserver() {
        }

        public void onStateChanged(String str, Bundle bundle) {
            if ("splitScreenMinimizedChange".equals(str) && bundle != null) {
                ShellTaskOrganizerExt.this.mIsMinized = bundle.getBoolean("isMinimized", false);
                if (!ShellTaskOrganizerExt.this.mIsMinized) {
                    ShellTaskOrganizerExt.this.mFirstSendRecommend = true;
                    ShellTaskOrganizerExt.this.mNeedClearTaskInfo = true;
                }
            }
            if ("splitScreenModeChange".equals(str) && bundle != null) {
                ShellTaskOrganizerExt.this.mIsSplitScreenMode = bundle.getBoolean("isInSplitScreenMode", false);
            }
            FullScreenCornerGuideTipManager.getsInstance().onSplitStateChanged(ShellTaskOrganizerExt.this.mIsMinized, ShellTaskOrganizerExt.this.mIsSplitScreenMode);
            Slog.d(ShellTaskOrganizerExt.TAG, "onStateChanged: event = " + str + " , mIsMinized = " + ShellTaskOrganizerExt.this.mIsMinized + " , mIsSplitScreenMode = " + ShellTaskOrganizerExt.this.mIsSplitScreenMode);
        }

        public /* synthetic */ SplitScreenStateObserver(ShellTaskOrganizerExt shellTaskOrganizerExt, int i) {
            this();
        }
    }
}
