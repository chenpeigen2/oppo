package com.android.wm.shell.pinnedlayer.phone;

import android.app.AppOpsManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.SparseArray;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerPermissionObserver implements PinnedLayerController.PinnedTasksListener {
    private final SparseArray<AppOpsManager.OnOpChangedListener> appOpsListeners;
    private final AppOpsManager appOpsManager;
    private final Context context;
    private final ShellExecutor mainShellExecutor;
    private final PinnedLayerController pinnedLayerController;

    public PinnedLayerPermissionObserver(Context context, ShellExecutor shellExecutor, PinnedLayerController pinnedLayerController) {
        this.context = context;
        this.mainShellExecutor = shellExecutor;
        this.pinnedLayerController = pinnedLayerController;
        Object systemService = context.getSystemService((Class<Object>) AppOpsManager.class);
        if (systemService == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            throw null;
        }
        this.appOpsManager = (AppOpsManager) systemService;
        this.appOpsListeners = new SparseArray<>();
        pinnedLayerController.addPinnedTasksListener(this);
    }

    private final String getPackageName(TaskInfo taskInfo) {
        String packageName;
        ComponentName componentName = taskInfo.baseActivity;
        if (componentName == null || (packageName = componentName.getPackageName()) == null) {
            ComponentName componentName2 = taskInfo.topActivity;
            packageName = componentName2 != null ? componentName2.getPackageName() : null;
            if (packageName == null) {
                ComponentName componentName3 = taskInfo.origActivity;
                packageName = componentName3 != null ? componentName3.getPackageName() : null;
                if (packageName == null) {
                    ComponentName componentName4 = taskInfo.realActivity;
                    packageName = componentName4 != null ? componentName4.getPackageName() : null;
                    if (packageName == null) {
                        return null;
                    }
                }
            }
        }
        if (packageName.length() == 0) {
            PinnedLayerLogs.logW$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("Failed to find package name for taskInfo=%s", taskInfo);
        }
        return packageName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPipAllowed(TaskInfo taskInfo) {
        String packageName = getPackageName(taskInfo);
        if (packageName == null) {
            return false;
        }
        try {
            return this.appOpsManager.checkOpNoThrow("android:picture_in_picture", this.context.getPackageManager().getApplicationInfoAsUser(packageName, 0, taskInfo.userId).uid, packageName) == 0;
        } catch (PackageManager.NameNotFoundException unused) {
            PinnedLayerLogs.logW$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("isPipAllowed: Failed to find applicationInfo for packageName=%s and userId=%d", packageName, Integer.valueOf(taskInfo.userId));
            return false;
        }
    }

    @Override // com.android.wm.shell.pinnedlayer.phone.PinnedLayerController.PinnedTasksListener
    public void onPinnedTasksAdded(final TaskInfo taskInfo) {
        if (this.appOpsListeners.contains(taskInfo.taskId)) {
            return;
        }
        AppOpsManager.OnOpChangedListener onOpChangedListener = new AppOpsManager.OnOpChangedListener() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedLayerPermissionObserver$onPinnedTasksAdded$appOpsCallback$1
            @Override // android.app.AppOpsManager.OnOpChangedListener
            public void onOpChanged(String str, String str2) {
                if (this.this$0.isPipAllowed(taskInfo)) {
                    return;
                }
                PinnedLayerLogs.logD$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell("onOpChanged: PiP is not allowed for taskInfo=%s, closing pinned task", taskInfo);
                ShellExecutor shellExecutor = this.this$0.mainShellExecutor;
                final PinnedLayerPermissionObserver pinnedLayerPermissionObserver = this.this$0;
                final TaskInfo taskInfo2 = taskInfo;
                shellExecutor.execute(new Runnable() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedLayerPermissionObserver$onPinnedTasksAdded$appOpsCallback$1$onOpChanged$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        pinnedLayerPermissionObserver.pinnedLayerController.closeTask(taskInfo2);
                    }
                });
            }
        };
        this.appOpsListeners.put(taskInfo.taskId, onOpChangedListener);
        this.appOpsManager.startWatchingMode("android:picture_in_picture", getPackageName(taskInfo), onOpChangedListener);
    }

    @Override // com.android.wm.shell.pinnedlayer.phone.PinnedLayerController.PinnedTasksListener
    public void onPinnedTasksRemoved(TaskInfo taskInfo) {
        AppOpsManager.OnOpChangedListener onOpChangedListener = (AppOpsManager.OnOpChangedListener) this.appOpsListeners.removeReturnOld(taskInfo.taskId);
        if (onOpChangedListener != null) {
            this.appOpsManager.stopWatchingMode(onOpChangedListener);
        }
    }
}
