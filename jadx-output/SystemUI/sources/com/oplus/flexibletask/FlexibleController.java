package com.oplus.flexibletask;

import android.app.ActivityManager;
import android.app.UserSwitchObserver;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Handler;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.SparseArray;
import android.view.SurfaceControl;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.oplus.flexibletask.animation.FlexibleAnimationManager;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.settings.FlexibleSettingsObserver;
import com.oplus.flexibletask.tips.TipsController;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.flexiblewindow.IFlexibleTaskListener;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FlexibleController {
    private static final int FLEXIBLE_SHELL_VERSION = 1;
    private static final String FRAMEWORK_VERSION_FOR_CORNER = "framework_version_for_corner";
    public static final String TAG = "FlexibleController";
    private static volatile FlexibleController sFlexibleController;
    private FlexibleAnimationManager mAnimationManager;
    private Context mContext;
    private DisplayController mDisplayController;
    private FlexibleTaskListener mListener;
    private ShellExecutor mMainExecutor;
    private Handler mMainHandler;
    private ShellTaskOrganizer mShellTaskOrganizer;
    private TipsController mTipsController;
    private final SparseArray<FlexibleTaskManager> mFlexibleManagers = new SparseArray<>();
    private final Object mManagersLock = new Object();
    private Point mMenuSize = null;

    public static FlexibleController getInstance() {
        if (sFlexibleController == null) {
            synchronized (FlexibleController.class) {
                try {
                    if (sFlexibleController == null) {
                        sFlexibleController = new FlexibleController();
                    }
                } finally {
                }
            }
        }
        return sFlexibleController;
    }

    private void initShellVersionSettingIfNeeded() {
        try {
            if (Settings.Global.getInt(this.mContext.getContentResolver(), FRAMEWORK_VERSION_FOR_CORNER, 0) < 1) {
                Settings.Global.putInt(this.mContext.getContentResolver(), FRAMEWORK_VERSION_FOR_CORNER, 1);
            }
        } catch (Exception e) {
            LogUtils.e(TAG, "initShellVersionSettingIfNeeded error, e=" + e);
        }
    }

    private void registerUserSwitchObserver() {
        try {
            ActivityManager.getService().registerUserSwitchObserver(new FlexibleSwitchObserver(this, 0), TAG);
        } catch (RemoteException e) {
            LogUtils.e(TAG, "registerUserSwitchObserver error, e: " + e);
        }
    }

    public void forAllTaskManagers(Consumer<FlexibleTaskManager> consumer) {
        synchronized (this.mManagersLock) {
            try {
                LogUtils.d(TAG, "forAllTaskManagers  managerSize = " + this.mFlexibleManagers.size());
                for (int i = 0; i < this.mFlexibleManagers.size(); i++) {
                    FlexibleTaskManager flexibleTaskManagerValueAt = this.mFlexibleManagers.valueAt(i);
                    if (flexibleTaskManagerValueAt != null) {
                        consumer.accept(flexibleTaskManagerValueAt);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void forSpecifiedTaskManager(int i, Consumer<FlexibleTaskManager> consumer) {
        synchronized (this.mManagersLock) {
            try {
                FlexibleTaskManager flexibleTaskManager = this.mFlexibleManagers.get(i);
                if (flexibleTaskManager != null) {
                    consumer.accept(flexibleTaskManager);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Handler getMainHandler() {
        return this.mMainHandler;
    }

    public Point getMenuSize() {
        return this.mMenuSize;
    }

    public void initialize(Context context, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, Handler handler, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mDisplayController = displayController;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mMainHandler = handler;
        this.mMainExecutor = shellExecutor;
        this.mTipsController = new TipsController(context, handler, shellExecutor);
        this.mAnimationManager = new FlexibleAnimationManager(context, handler);
        FlexibleTaskListener flexibleTaskListener = new FlexibleTaskListener(this, 0);
        this.mListener = flexibleTaskListener;
        FlexibleUtils.registerFlexibleTaskListener(flexibleTaskListener);
        registerUserSwitchObserver();
        this.mShellTaskOrganizer.setFlexibleController(this);
        this.mDisplayController.addDisplayWindowListener(this.mListener);
        FlexibleSettingsObserver.getInstance().init(this.mContext, this.mMainHandler);
        FlexibleSeekBarManager.getInstance().init(this.mContext, this.mMainHandler);
        FlexibleThermalDialogManager.getInstance().init(this.mContext, this.mMainHandler);
        initShellVersionSettingIfNeeded();
        LogUtils.d(TAG, "FlexibleController init ***");
    }

    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (FlexibleUtils.isFlexibleTaskAndHasCaption(runningTaskInfo)) {
            this.mListener.onFlexibleTaskAppeared(runningTaskInfo, surfaceControl);
        }
    }

    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (FlexibleUtils.isFlexibleTaskAndHasCaption(runningTaskInfo)) {
            this.mListener.onFlexibleTaskChanged(runningTaskInfo, surfaceControl);
        } else {
            onTaskVanished(runningTaskInfo);
        }
    }

    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo != null) {
            synchronized (this.mManagersLock) {
                try {
                    if (this.mFlexibleManagers.contains(runningTaskInfo.taskId)) {
                        this.mListener.onFlexibleTaskVanished(runningTaskInfo);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void setMenuSize(Point point) {
        this.mMenuSize = point;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class FlexibleSwitchObserver extends UserSwitchObserver {
        private FlexibleSwitchObserver() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUserSwitchComplete$1(int i) {
            FlexibleController flexibleController = FlexibleController.this;
            FlexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda1 flexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda1 = new FlexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda1();
            flexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            flexibleController.forAllTaskManagers(flexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda1);
        }

        public void onUserSwitchComplete(int i) {
            super.onUserSwitchComplete(i);
            LogUtils.d(FlexibleController.TAG, "onUserSwitchComplete, userId = " + i);
            ShellExecutor shellExecutor = FlexibleController.this.mMainExecutor;
            FlexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda0 flexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda0 = new FlexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda0();
            flexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda0.f$0 = this;
            flexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(flexibleController$FlexibleSwitchObserver$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ FlexibleSwitchObserver(FlexibleController flexibleController, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class FlexibleTaskListener extends IFlexibleTaskListener.Stub implements DisplayController.OnDisplaysChangedListener {
        private FlexibleTaskListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$notifySystemEvent$4(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            int i2 = runningTaskInfo.taskId;
            synchronized (FlexibleController.this.mManagersLock) {
                try {
                    FlexibleTaskManager flexibleTaskManager = (FlexibleTaskManager) FlexibleController.this.mFlexibleManagers.get(i2);
                    if (flexibleTaskManager == null) {
                        FlexibleTaskManager flexibleTaskManager2 = new FlexibleTaskManager(FlexibleController.this.mContext, FlexibleController.this.mMainHandler, FlexibleController.this.mDisplayController, FlexibleController.this.mTipsController, FlexibleController.this.mAnimationManager, FlexibleController.getInstance());
                        FlexibleController.this.mFlexibleManagers.put(i2, flexibleTaskManager2);
                        flexibleTaskManager2.onFlexibleTaskAppeared(runningTaskInfo, FlexibleUtils.getFleixbleTaskSurfaceControl(runningTaskInfo));
                        LogUtils.d(FlexibleController.TAG, "notifySystemEvent taskId =  " + i2 + " change to flexible");
                        flexibleTaskManager = flexibleTaskManager2;
                    }
                    flexibleTaskManager.notifySystemEvent(runningTaskInfo, i);
                    FlexibleSeekBarManager.getInstance().notifySystemEvent(runningTaskInfo, i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDisplayConfigurationChanged$6(int i, Configuration configuration) {
            FlexibleController flexibleController = FlexibleController.this;
            FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda3 flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda3 = new FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda3();
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda3.f$0 = i;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda3.f$1 = configuration;
            VarHandle.storeStoreFence();
            flexibleController.forAllTaskManagers(flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFlexibleTaskAppeared$0(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
            if (runningTaskInfo == null) {
                return;
            }
            LogUtils.d(FlexibleController.TAG, "onFlexibleTaskAppeared taskId = " + runningTaskInfo.taskId);
            synchronized (FlexibleController.this.mManagersLock) {
                try {
                    int i = runningTaskInfo.taskId;
                    FlexibleTaskManager flexibleTaskManager = (FlexibleTaskManager) FlexibleController.this.mFlexibleManagers.get(i);
                    if (flexibleTaskManager == null) {
                        FlexibleTaskManager flexibleTaskManager2 = new FlexibleTaskManager(FlexibleController.this.mContext, FlexibleController.this.mMainHandler, FlexibleController.this.mDisplayController, FlexibleController.this.mTipsController, FlexibleController.this.mAnimationManager, FlexibleController.getInstance());
                        FlexibleController.this.mFlexibleManagers.put(i, flexibleTaskManager2);
                        flexibleTaskManager = flexibleTaskManager2;
                    }
                    flexibleTaskManager.onFlexibleTaskAppeared(runningTaskInfo, surfaceControl);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFlexibleTaskChanged$1(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
            int i = runningTaskInfo.taskId;
            synchronized (FlexibleController.this.mManagersLock) {
                try {
                    FlexibleTaskManager flexibleTaskManager = (FlexibleTaskManager) FlexibleController.this.mFlexibleManagers.get(i);
                    if (flexibleTaskManager == null) {
                        FlexibleTaskManager flexibleTaskManager2 = new FlexibleTaskManager(FlexibleController.this.mContext, FlexibleController.this.mMainHandler, FlexibleController.this.mDisplayController, FlexibleController.this.mTipsController, FlexibleController.this.mAnimationManager, FlexibleController.getInstance());
                        FlexibleController.this.mFlexibleManagers.put(i, flexibleTaskManager2);
                        flexibleTaskManager2.onFlexibleTaskAppeared(runningTaskInfo, surfaceControl);
                        LogUtils.d(FlexibleController.TAG, "onFlexibleTaskChanged taskId =  " + i + " change to flexible");
                        flexibleTaskManager = flexibleTaskManager2;
                    }
                    flexibleTaskManager.onFlexibleTaskChanged(runningTaskInfo, surfaceControl);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFlexibleTaskVanished$2(ActivityManager.RunningTaskInfo runningTaskInfo, int i, FlexibleTaskManager flexibleTaskManager) {
            synchronized (FlexibleController.this.mManagersLock) {
                flexibleTaskManager.onFlexibleTaskVanished(runningTaskInfo);
                FlexibleController.this.mFlexibleManagers.remove(i);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFlexibleTaskVanished$3(ActivityManager.RunningTaskInfo runningTaskInfo) {
            int i = runningTaskInfo.taskId;
            FlexibleController flexibleController = FlexibleController.this;
            FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda0 flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda0 = new FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda0();
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda0.f$0 = this;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda0.f$1 = runningTaskInfo;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            flexibleController.forSpecifiedTaskManager(i, flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda0);
        }

        @Override // com.oplus.flexiblewindow.IFlexibleTaskListener
        public void notifySystemEvent(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            ShellExecutor shellExecutor = FlexibleController.this.mMainExecutor;
            FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1 flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1 = new FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1(1);
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1.f$0 = this;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1.f$2 = runningTaskInfo;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public void onDisplayConfigurationChanged(int i, Configuration configuration) {
            ShellExecutor shellExecutor = FlexibleController.this.mMainExecutor;
            FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1 flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1 = new FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1(0);
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1.f$0 = this;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1.f$1 = i;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1.f$2 = configuration;
            VarHandle.storeStoreFence();
            shellExecutor.execute(flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1);
        }

        public void onFlexibleTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
            ShellExecutor shellExecutor = FlexibleController.this.mMainExecutor;
            FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2 flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2 = new FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2(1);
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2.f$0 = this;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2.f$1 = runningTaskInfo;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2.f$2 = surfaceControl;
            VarHandle.storeStoreFence();
            shellExecutor.execute(flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2);
        }

        public void onFlexibleTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
            ShellExecutor shellExecutor = FlexibleController.this.mMainExecutor;
            FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2 flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2 = new FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2(0);
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2.f$0 = this;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2.f$1 = runningTaskInfo;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2.f$2 = surfaceControl;
            VarHandle.storeStoreFence();
            shellExecutor.execute(flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2);
        }

        public void onFlexibleTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
            ShellExecutor shellExecutor = FlexibleController.this.mMainExecutor;
            FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda4 flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda4 = new FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda4();
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda4.f$0 = this;
            flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda4.f$1 = runningTaskInfo;
            VarHandle.storeStoreFence();
            shellExecutor.execute(flexibleController$FlexibleTaskListener$$ExternalSyntheticLambda4);
        }

        public /* synthetic */ FlexibleTaskListener(FlexibleController flexibleController, int i) {
            this();
        }
    }
}
