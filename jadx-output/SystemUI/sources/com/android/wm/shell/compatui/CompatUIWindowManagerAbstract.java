package com.android.wm.shell.compatui;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.TaskInfo;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Handler;
import android.util.Log;
import android.view.IWindow;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.SyncTransactionQueue;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CompatUIWindowManagerAbstract extends WindowlessWindowManager {
    protected Context mContext;
    private final int mDisplayId;
    private DisplayLayout mDisplayLayout;

    @Nullable
    protected SurfaceControl mLeash;
    private final Rect mStableBounds;
    private final SyncTransactionQueue mSyncQueue;
    private Configuration mTaskConfig;
    protected final int mTaskId;

    @NonNull
    private TaskInfo mTaskInfo;
    private ShellTaskOrganizer.TaskListener mTaskListener;

    @Nullable
    protected SurfaceControlViewHost mViewHost;

    public CompatUIWindowManagerAbstract(Context context, TaskInfo taskInfo, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer.TaskListener taskListener, DisplayLayout displayLayout) {
        super(taskInfo.configuration, (SurfaceControl) null, (InputTransferToken) null);
        this.mTaskInfo = taskInfo;
        this.mContext = context;
        this.mSyncQueue = syncTransactionQueue;
        this.mTaskConfig = taskInfo.configuration;
        this.mDisplayId = context.getDisplayId();
        this.mTaskId = taskInfo.taskId;
        this.mTaskListener = taskListener;
        this.mDisplayLayout = displayLayout;
        Rect rect = new Rect();
        this.mStableBounds = rect;
        this.mDisplayLayout.getStableBounds(rect);
    }

    public static boolean hasUiModeChanged(TaskInfo taskInfo, TaskInfo taskInfo2) {
        return taskInfo.configuration.uiMode != taskInfo2.configuration.uiMode;
    }

    private void initSurface(SurfaceControl surfaceControl) {
        int zOrder = getZOrder();
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        CompatUIWindowManagerAbstract$$ExternalSyntheticLambda1 compatUIWindowManagerAbstract$$ExternalSyntheticLambda1 = new CompatUIWindowManagerAbstract$$ExternalSyntheticLambda1();
        compatUIWindowManagerAbstract$$ExternalSyntheticLambda1.f$0 = this;
        compatUIWindowManagerAbstract$$ExternalSyntheticLambda1.f$1 = surfaceControl;
        compatUIWindowManagerAbstract$$ExternalSyntheticLambda1.f$2 = zOrder;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(compatUIWindowManagerAbstract$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSurface$0(SurfaceControl surfaceControl, int i, SurfaceControl.Transaction transaction) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            Log.w(getTag(), "The leash has been released.");
        } else {
            transaction.setLayer(surfaceControl, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$1() {
        removeLayout();
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            this.mViewHost = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$release$2(View view, Runnable runnable) {
        view.setVisibility(8);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSurfacePosition$4(int i, int i2, SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            Log.w(getTag(), "The leash has been released.");
        } else {
            transaction.setPosition(this.mLeash, i, i2);
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public void attachToParentSurface(SurfaceControl.Builder builder) {
        this.mTaskListener.attachChildSurfaceToTask(this.mTaskId, builder);
    }

    public abstract View createLayout();

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PROTECTED)
    public boolean createLayout(boolean z) {
        if (!eligibleToShowLayout()) {
            return false;
        }
        if (!z || getLayout() != null) {
            return true;
        }
        if (this.mViewHost != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("A UI has already been created with this window manager.");
            return false;
        }
        SurfaceControlViewHost surfaceControlViewHostCreateSurfaceViewHost = createSurfaceViewHost();
        this.mViewHost = surfaceControlViewHostCreateSurfaceViewHost;
        surfaceControlViewHostCreateSurfaceViewHost.setView(createLayout(), getWindowLayoutParams());
        updateSurfacePosition();
        return true;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public SurfaceControlViewHost createSurfaceViewHost() {
        Context context = this.mContext;
        return new SurfaceControlViewHost(context, context.getDisplay(), this, getClass().getSimpleName());
    }

    public abstract boolean eligibleToShowLayout();

    public int getDisplayId() {
        return this.mDisplayId;
    }

    @NonNull
    public TaskInfo getLastTaskInfo() {
        return this.mTaskInfo;
    }

    @Nullable
    public abstract View getLayout();

    public int getLayoutDirection() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(this.mContext);
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        String simpleName = getClass().getSimpleName();
        SurfaceControl.Builder callsite = new SurfaceControl.Builder().setContainerLayer().setName(simpleName.concat("Leash")).setHidden(false).setCallsite(simpleName.concat("#attachToParentSurface"));
        attachToParentSurface(callsite);
        SurfaceControl surfaceControlBuild = callsite.build();
        this.mLeash = surfaceControlBuild;
        initSurface(surfaceControlBuild);
        return this.mLeash;
    }

    public final String getTag() {
        return getClass().getSimpleName();
    }

    public Rect getTaskBounds() {
        return this.mTaskConfig.windowConfiguration.getBounds();
    }

    public int getTaskId() {
        return this.mTaskId;
    }

    public ShellTaskOrganizer.TaskListener getTaskListener() {
        return this.mTaskListener;
    }

    public Rect getTaskStableBounds() {
        Rect rect = new Rect(this.mStableBounds);
        rect.intersect(getTaskBounds());
        return rect;
    }

    public WindowManager.LayoutParams getWindowLayoutParams(int i, int i2) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i2, 2038, getWindowManagerLayoutParamsFlags(), -3);
        layoutParams.token = new Binder();
        layoutParams.setTitle(getClass().getSimpleName() + this.mTaskId);
        layoutParams.privateFlags = layoutParams.privateFlags | 536870976;
        return layoutParams;
    }

    public int getWindowManagerLayoutParamsFlags() {
        return 40;
    }

    public abstract int getZOrder();

    public boolean hasTaskListenerChanged(ShellTaskOrganizer.TaskListener taskListener) {
        return !this.mTaskListener.equals(taskListener);
    }

    public boolean needsToBeRecreated(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        return hasUiModeChanged(this.mTaskInfo, taskInfo) || hasTaskListenerChanged(taskListener);
    }

    public void onParentBoundsChanged() {
        updateSurfacePosition();
    }

    public void relayout(WindowManager.LayoutParams layoutParams) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost == null) {
            return;
        }
        surfaceControlViewHost.relayout(layoutParams);
        updateSurfacePosition();
    }

    /* renamed from: release */
    public void lambda$onDialogEnterAnimationEnded$0() {
        CompatUIWindowManagerAbstract$$ExternalSyntheticLambda2 compatUIWindowManagerAbstract$$ExternalSyntheticLambda2 = new CompatUIWindowManagerAbstract$$ExternalSyntheticLambda2();
        compatUIWindowManagerAbstract$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        View layout = getLayout();
        if (layout != null) {
            Handler handler = layout.getHandler();
            if (handler == null || handler.getLooper().isCurrentThread()) {
                layout.setVisibility(8);
                compatUIWindowManagerAbstract$$ExternalSyntheticLambda2.run();
            } else {
                CompatUIWindowManagerAbstract$$ExternalSyntheticLambda3 compatUIWindowManagerAbstract$$ExternalSyntheticLambda3 = new CompatUIWindowManagerAbstract$$ExternalSyntheticLambda3();
                compatUIWindowManagerAbstract$$ExternalSyntheticLambda3.f$0 = layout;
                compatUIWindowManagerAbstract$$ExternalSyntheticLambda3.f$1 = compatUIWindowManagerAbstract$$ExternalSyntheticLambda2;
                VarHandle.storeStoreFence();
                handler.post(compatUIWindowManagerAbstract$$ExternalSyntheticLambda3);
            }
        } else {
            compatUIWindowManagerAbstract$$ExternalSyntheticLambda2.run();
        }
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null) {
            SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
            CompatUIWindowManagerAbstract$$ExternalSyntheticLambda4 compatUIWindowManagerAbstract$$ExternalSyntheticLambda4 = new CompatUIWindowManagerAbstract$$ExternalSyntheticLambda4();
            compatUIWindowManagerAbstract$$ExternalSyntheticLambda4.f$0 = surfaceControl;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(compatUIWindowManagerAbstract$$ExternalSyntheticLambda4);
            this.mLeash = null;
        }
    }

    public abstract void removeLayout();

    public void setConfiguration(Configuration configuration) {
        super.setConfiguration(configuration);
        this.mContext = this.mContext.createConfigurationContext(configuration);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PROTECTED)
    public boolean updateCompatInfo(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener, boolean z) {
        this.mTaskInfo = taskInfo;
        Configuration configuration = this.mTaskConfig;
        ShellTaskOrganizer.TaskListener taskListener2 = this.mTaskListener;
        Configuration configuration2 = taskInfo.configuration;
        this.mTaskConfig = configuration2;
        this.mTaskListener = taskListener;
        setConfiguration(configuration2);
        if (!eligibleToShowLayout()) {
            lambda$onDialogEnterAnimationEnded$0();
            return false;
        }
        View layout = getLayout();
        if (layout != null && taskListener2 == taskListener) {
            Configuration configuration3 = this.mTaskConfig;
            if (configuration3.uiMode == configuration.uiMode) {
                boolean zEquals = configuration3.windowConfiguration.getBounds().equals(configuration.windowConfiguration.getBounds());
                boolean z2 = this.mTaskConfig.getLayoutDirection() != configuration.getLayoutDirection();
                if (!zEquals || z2) {
                    onParentBoundsChanged();
                }
                if (z2) {
                    layout.setLayoutDirection(this.mTaskConfig.getLayoutDirection());
                }
                return true;
            }
        }
        lambda$onDialogEnterAnimationEnded$0();
        return createLayout(z);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void updateDisplayLayout(DisplayLayout displayLayout) {
        Rect rect = this.mStableBounds;
        Rect rect2 = new Rect();
        displayLayout.getStableBounds(rect2);
        this.mDisplayLayout = displayLayout;
        if (rect.equals(rect2)) {
            return;
        }
        this.mStableBounds.set(rect2);
        onParentBoundsChanged();
    }

    public void updateSurfaceBounds(@NonNull SurfaceControl.Transaction transaction, @NonNull Rect rect) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null) {
            return;
        }
        transaction.setPosition(surfaceControl, rect.left, rect.top).setWindowCrop(this.mLeash, rect.width(), rect.height());
    }

    public abstract void updateSurfacePosition();

    public void updateSurfacePosition(int i, int i2) {
        if (this.mLeash == null) {
            return;
        }
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        CompatUIWindowManagerAbstract$$ExternalSyntheticLambda0 compatUIWindowManagerAbstract$$ExternalSyntheticLambda0 = new CompatUIWindowManagerAbstract$$ExternalSyntheticLambda0();
        compatUIWindowManagerAbstract$$ExternalSyntheticLambda0.f$0 = this;
        compatUIWindowManagerAbstract$$ExternalSyntheticLambda0.f$1 = i;
        compatUIWindowManagerAbstract$$ExternalSyntheticLambda0.f$2 = i2;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(compatUIWindowManagerAbstract$$ExternalSyntheticLambda0);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void updateVisibility(boolean z) {
        View layout = getLayout();
        if (layout == null) {
            createLayout(z);
            return;
        }
        int i = (z && eligibleToShowLayout()) ? 0 : 8;
        if (layout.getVisibility() != i) {
            layout.setVisibility(i);
        }
    }

    void relayout() {
        relayout(getWindowLayoutParams());
    }

    public void updateSurfacePosition(@NonNull SurfaceControl.Transaction transaction) {
    }

    public WindowManager.LayoutParams getWindowLayoutParams() {
        View layout = getLayout();
        if (layout == null) {
            return new WindowManager.LayoutParams();
        }
        layout.measure(0, 0);
        return getWindowLayoutParams(layout.getMeasuredWidth(), layout.getMeasuredHeight());
    }
}
