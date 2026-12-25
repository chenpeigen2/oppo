package com.android.wm.shell.startingsurface;

import android.R;
import android.annotation.NonNull;
import android.app.TaskInfo;
import android.content.Context;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Debug;
import android.os.SystemProperties;
import android.util.SparseArray;
import android.view.IWindow;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import android.window.TaskSnapshot;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.annotations.ShellSplashscreenThread;
import com.android.wm.shell.startingsurface.StartingSurface;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ShellSplashscreenThread
/* loaded from: classes.dex */
public class StartingSurfaceDrawer {
    private static final boolean LOG_DEBUG;
    private StartingSurfaceDrawerExt mExt = new StartingSurfaceDrawerExt();
    private final SnapshotWindowCreator mSnapshotWindowCreator;
    private final ShellExecutor mSplashScreenExecutor;

    @VisibleForTesting
    final SplashscreenContentDrawer mSplashscreenContentDrawer;

    @VisibleForTesting
    final SplashscreenWindowCreator mSplashscreenWindowCreator;

    @VisibleForTesting
    final StartingWindowRecordManager mWindowRecords;

    @VisibleForTesting
    final StartingWindowRecordManager mWindowlessRecords;
    private final WindowlessSnapshotWindowCreator mWindowlessSnapshotWindowCreator;
    private final WindowlessSplashWindowCreator mWindowlessSplashWindowCreator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class SnapshotRecord extends StartingWindowRecord {
        private static final long DELAY_REMOVAL_TIME_GENERAL = 100;
        private static final long DELAY_REMOVAL_TIME_PREDICTIVE_IME = 300;
        private static final long MAX_DELAY_REMOVAL_TIME_FIXED_ROTATION = 3000;
        private static final long MAX_DELAY_REMOVAL_TIME_IME_VISIBLE = 600;
        protected final int mActivityType;
        private boolean mImeWindowDrawn;
        protected boolean mIsPredictiveWindowless;
        private final StartingWindowRecordManager mRecordManager;
        protected final ShellExecutor mRemoveExecutor;
        private final Runnable mScheduledRunnable;
        private final int mTaskId;

        public SnapshotRecord(int i, ShellExecutor shellExecutor, int i2, StartingWindowRecordManager startingWindowRecordManager) {
            StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 = new StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0(1);
            startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mScheduledRunnable = startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0;
            this.mActivityType = i;
            this.mRemoveExecutor = shellExecutor;
            this.mTaskId = i2;
            this.mRecordManager = startingWindowRecordManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$scheduleRemove$0() {
            SparseArray<StartingWindowRecord> sparseArray = StartingWindowRecordManager.mStartingWindowRecords;
            int iIndexOfValue = sparseArray.indexOfValue(this);
            if (iIndexOfValue != -1) {
                sparseArray.removeAt(iIndexOfValue);
            }
        }

        public abstract boolean hasImeSurface();

        public void onImeWindowDrawn() {
            if (hasImeSurface()) {
                this.mImeWindowDrawn = true;
                if (this.mRemoveExecutor.hasCallback(this.mScheduledRunnable)) {
                    if (!this.mIsPredictiveWindowless) {
                        removeImmediately();
                        return;
                    }
                    this.mRemoveExecutor.removeCallbacks(this.mScheduledRunnable);
                    this.mRemoveExecutor.executeDelayed(this.mScheduledRunnable, 300L);
                    if (StartingSurfaceDrawer.LOG_DEBUG) {
                        OplusShellStartingWindowUtils.formatLogD(SurfaceContainer$$ExternalSyntheticOutline0.m(this.mTaskId, " delay=300", new StringBuilder("Defer predictive windowless remove on IME drawn taskId=")), new Object[0]);
                    }
                }
            }
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.StartingWindowRecord
        public final boolean removeIfPossible(StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z) {
            int i;
            this.mIsPredictiveWindowless = StartingSurfaceDrawerExt.getIsPredictiveFromInfo(startingWindowRemovalInfo);
            if (z || this.mActivityType == 2 || (i = startingWindowRemovalInfo.deferRemoveMode) == 3 || this.mImeWindowDrawn) {
                removeImmediately();
                return true;
            }
            scheduleRemove(i);
            return false;
        }

        public void removeImmediately() {
            this.mRemoveExecutor.removeCallbacks(this.mScheduledRunnable);
            this.mRecordManager.onRecordRemoved(this, this.mTaskId);
        }

        public void scheduleRemove(int i) {
            this.mRemoveExecutor.removeCallbacks(this.mScheduledRunnable);
            long j = i != 1 ? i != 2 ? 100L : MAX_DELAY_REMOVAL_TIME_FIXED_ROTATION : MAX_DELAY_REMOVAL_TIME_IME_VISIBLE;
            this.mRemoveExecutor.executeDelayed(this.mScheduledRunnable, j);
            int i2 = 0;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 7226291696181264257L, 1L, Long.valueOf(j));
            }
            ShellExecutor shellExecutor = this.mRemoveExecutor;
            StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 = new StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0(i2);
            startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0, j);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class StartingWindowRecord {
        protected int mBGColor;

        public int getBGColor() {
            return this.mBGColor;
        }

        public abstract boolean removeIfPossible(StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class WindowlessStartingWindow extends WindowlessWindowManager {
        SurfaceControl mChildSurface;

        public WindowlessStartingWindow(Configuration configuration, SurfaceControl surfaceControl) {
            super(configuration, surfaceControl, (InputTransferToken) null);
        }

        public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
            this.mChildSurface = new SurfaceControl.Builder().setContainerLayer().setName("Windowless window-StartingSurface").setHidden(false).setParent(((WindowlessWindowManager) this).mRootSurface).setCallsite("WindowlessStartingWindow#attachToParentSurface").build();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.setLayer(this.mChildSurface, Integer.MAX_VALUE);
                transaction.apply();
                transaction.close();
                return this.mChildSurface;
            } catch (Throwable th) {
                try {
                    transaction.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    static {
        LOG_DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false) || SystemProperties.getBoolean("persist.sys.alwayson.enable", false);
    }

    public StartingSurfaceDrawer(Context context, ShellExecutor shellExecutor, IconProvider iconProvider, TransactionPool transactionPool, long j, ShellExecutor shellExecutor2, ShellController shellController) {
        StartingWindowRecordManager startingWindowRecordManager = new StartingWindowRecordManager();
        this.mWindowRecords = startingWindowRecordManager;
        StartingWindowRecordManager startingWindowRecordManager2 = new StartingWindowRecordManager();
        this.mWindowlessRecords = startingWindowRecordManager2;
        this.mSplashScreenExecutor = shellExecutor;
        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        SplashscreenContentDrawer splashscreenContentDrawer = new SplashscreenContentDrawer(context, iconProvider, transactionPool, j, shellController);
        this.mSplashscreenContentDrawer = splashscreenContentDrawer;
        displayManager.getDisplay(0);
        this.mSplashscreenWindowCreator = new SplashscreenWindowCreator(splashscreenContentDrawer, context, shellExecutor, displayManager, startingWindowRecordManager);
        this.mSnapshotWindowCreator = new SnapshotWindowCreator(context.getResources().getFloat(R.dimen.date_picker_month_text_size), shellExecutor, shellExecutor2, startingWindowRecordManager);
        this.mWindowlessSplashWindowCreator = new WindowlessSplashWindowCreator(splashscreenContentDrawer, context, shellExecutor, displayManager, startingWindowRecordManager2, transactionPool);
        this.mWindowlessSnapshotWindowCreator = new WindowlessSnapshotWindowCreator(startingWindowRecordManager2, context, displayManager, splashscreenContentDrawer, transactionPool);
    }

    private void onImeDrawnOnTask(StartingWindowRecordManager startingWindowRecordManager, int i) {
        StartingWindowRecord record = startingWindowRecordManager.getRecord(i);
        SnapshotRecord snapshotRecord = record instanceof SnapshotRecord ? (SnapshotRecord) record : null;
        if (snapshotRecord != null) {
            snapshotRecord.onImeWindowDrawn();
        }
    }

    public void addSplashScreenStartingWindow(StartingWindowInfo startingWindowInfo, @StartingWindowInfo.StartingWindowType int i) {
        this.mSplashscreenWindowCreator.addSplashScreenStartingWindow(startingWindowInfo, i);
    }

    public void addWindowlessQuickStartingSurface(StartingWindowInfo startingWindowInfo, int i) {
        this.mWindowlessSplashWindowCreator.addQuickSplashScreenStartingWindow(startingWindowInfo, startingWindowInfo.rootSurface, i);
    }

    public void addWindowlessStartingSurface(StartingWindowInfo startingWindowInfo) {
        TaskSnapshot taskSnapshot = startingWindowInfo.taskSnapshot;
        if (taskSnapshot != null) {
            this.mWindowlessSnapshotWindowCreator.makeTaskSnapshotWindow(startingWindowInfo, startingWindowInfo.rootSurface, taskSnapshot, this.mSplashScreenExecutor);
        } else {
            this.mWindowlessSplashWindowCreator.addSplashScreenStartingWindow(startingWindowInfo, startingWindowInfo.rootSurface);
        }
    }

    public void clearAllWindows() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 5962205083984802852L, 0L, null);
        }
        this.mWindowRecords.clearAllWindows();
        this.mWindowlessRecords.clearAllWindows();
    }

    public void copySplashScreenView(int i) {
        this.mSplashscreenWindowCreator.copySplashScreenView(i);
    }

    public int estimateTaskBackgroundColor(TaskInfo taskInfo) {
        return this.mSplashscreenWindowCreator.estimateTaskBackgroundColor(taskInfo);
    }

    public int getStartingWindowBackgroundColorForTask(int i) {
        StartingWindowRecord record = this.mWindowRecords.getRecord(i);
        if (record == null) {
            return 0;
        }
        return record.getBGColor();
    }

    public boolean hasStartingWindow(int i, boolean z) {
        return z ? this.mWindowlessRecords.getRecord(i) != null : this.mWindowRecords.getRecord(i) != null;
    }

    public void makeTaskSnapshotWindow(StartingWindowInfo startingWindowInfo, TaskSnapshot taskSnapshot) {
        this.mSnapshotWindowCreator.makeTaskSnapshotWindow(startingWindowInfo, taskSnapshot);
    }

    public void onAppSplashScreenViewRemoved(int i) {
        this.mSplashscreenWindowCreator.onAppSplashScreenViewRemoved(i);
    }

    public void removeStartingWindow(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        if (startingWindowRemovalInfo.windowlessSurface) {
            this.mWindowlessRecords.removeWindow(startingWindowRemovalInfo, startingWindowRemovalInfo.removeImmediately);
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 4806354277159419601L, 1L, Long.valueOf(startingWindowRemovalInfo.taskId));
        }
        this.mWindowRecords.removeWindow(startingWindowRemovalInfo, startingWindowRemovalInfo.removeImmediately);
    }

    public void setSysuiProxy(StartingSurface.SysuiProxy sysuiProxy) {
        this.mSplashscreenWindowCreator.setSysuiProxy(sysuiProxy);
        this.mWindowlessSplashWindowCreator.setSysuiProxy(sysuiProxy);
    }

    public void onImeDrawnOnTask(int i) {
        onImeDrawnOnTask(this.mWindowRecords, i);
        onImeDrawnOnTask(this.mWindowlessRecords, i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class StartingWindowRecordManager {
        public static final SparseArray<StartingWindowRecord> mStartingWindowRecords = new SparseArray<>();
        private final StartingWindowRemovalInfo mTmpRemovalInfo = new StartingWindowRemovalInfo();

        public void addRecord(int i, StartingWindowRecord startingWindowRecord) {
            SparseArray<StartingWindowRecord> sparseArray = mStartingWindowRecords;
            StartingWindowRecord startingWindowRecord2 = sparseArray.get(i);
            if (startingWindowRecord2 != null) {
                StartingWindowRemovalInfo startingWindowRemovalInfo = this.mTmpRemovalInfo;
                startingWindowRemovalInfo.taskId = i;
                startingWindowRecord2.removeIfPossible(startingWindowRemovalInfo, true);
            }
            sparseArray.put(i, startingWindowRecord);
        }

        public void clearAllWindows() {
            int size = mStartingWindowRecords.size();
            int[] iArr = new int[size];
            int i = size - 1;
            for (int i2 = i; i2 >= 0; i2--) {
                iArr[i2] = mStartingWindowRecords.keyAt(i2);
            }
            while (i >= 0) {
                removeWindow(iArr[i]);
                i--;
            }
        }

        public StartingWindowRecord getRecord(int i) {
            return mStartingWindowRecords.get(i);
        }

        public void onRecordRemoved(@NonNull StartingWindowRecord startingWindowRecord, int i) {
            SparseArray<StartingWindowRecord> sparseArray = mStartingWindowRecords;
            if (sparseArray.get(i) == startingWindowRecord) {
                sparseArray.remove(i);
            }
        }

        @VisibleForTesting
        public int recordSize() {
            return mStartingWindowRecords.size();
        }

        public void removeWindow(StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z) {
            int i = startingWindowRemovalInfo.taskId;
            SparseArray<StartingWindowRecord> sparseArray = mStartingWindowRecords;
            StartingWindowRecord startingWindowRecord = sparseArray.get(i);
            if (startingWindowRecord != null) {
                if (StartingSurfaceDrawer.LOG_DEBUG) {
                    OplusShellStartingWindowUtils.formatLogD("removeWindow: removeInfo=" + startingWindowRemovalInfo + ", immediately=" + z + ", caller=" + Debug.getCallers(6), new Object[0]);
                }
                if (startingWindowRecord.removeIfPossible(startingWindowRemovalInfo, z)) {
                    sparseArray.remove(i);
                }
            }
        }

        public void removeWindow(int i) {
            StartingWindowRemovalInfo startingWindowRemovalInfo = this.mTmpRemovalInfo;
            startingWindowRemovalInfo.taskId = i;
            removeWindow(startingWindowRemovalInfo, true);
        }
    }
}
