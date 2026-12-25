package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.IWallpaperManager;
import android.app.KeyguardManager;
import android.graphics.Rect;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.ArrayMap;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopScrimListener;
import com.android.wm.shell.sysui.OverviewVisibilityChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopScrimController implements KeyguardManager.KeyguardLockedStateListener, OverviewVisibilityChangeListener {
    private final DesktopRemoteListener desktopRemoteListener;
    private final DesktopTasksController desktopTasksController;
    private final KeyguardManager keyguardManager;
    private final ShellExecutor mainExecutor;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ShellController shellController;
    private final ArrayMap<DesktopScrimListener, Executor> mDesktopScrimListeners = new ArrayMap<>();
    private final IWallpaperManager wallpaperService = IWallpaperManager.Stub.asInterface(ServiceManager.getService(LauncherMessenger.KEY_WALLPAPER));
    private final float wallpaperDimAmount = SystemProperties.getInt("persist.wm.debug.wallpaper_dim_amount", 100) / 100.0f;
    private final Map<Integer, Boolean> lastAppliedScrimState = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopTasksController.SnapPosition.values().length];
            try {
                iArr[DesktopTasksController.SnapPosition.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopTasksController.SnapPosition.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DesktopScrimController(DesktopRemoteListener desktopRemoteListener, DesktopTasksController desktopTasksController, ShellController shellController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, KeyguardManager keyguardManager, @ShellMainThread ShellExecutor shellExecutor) {
        this.desktopRemoteListener = desktopRemoteListener;
        this.desktopTasksController = desktopTasksController;
        this.shellController = shellController;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.keyguardManager = keyguardManager;
        this.mainExecutor = shellExecutor;
    }

    public static /* synthetic */ void updateDesktopScrimIfNeeded$default(DesktopScrimController desktopScrimController, int i, int i2, Integer num, Integer num2, Rect rect, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        if ((i3 & 8) != 0) {
            num2 = null;
        }
        if ((i3 & 16) != 0) {
            rect = null;
        }
        desktopScrimController.updateDesktopScrimIfNeeded(i, i2, num, num2, rect);
    }

    public final void addDesktopScrimListener(DesktopScrimListener desktopScrimListener, Executor executor) {
        this.mDesktopScrimListeners.put(desktopScrimListener, executor);
    }

    public final void handleExitCleanUp(int i, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason) {
        if (z && exitReason == DesktopModeEventLogger.Companion.ExitReason.RETURN_HOME_OR_OVERVIEW) {
            updateDesktopScrim(i, false);
        }
        if (exitReason == DesktopModeEventLogger.Companion.ExitReason.FULLSCREEN_LAUNCH) {
            updateDesktopScrim(i, false);
        }
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public final void handleOnSnapped(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo, DesktopTasksController.SnapPosition snapPosition) {
        DesktopTasksController.SnapPosition snapPosition2;
        if (DesktopTasksController.isAnyTaskTiledAndVisible$default(this.desktopTasksController, runningTaskInfo.displayId, runningTaskInfo.userId, snapPosition, null, null, 24, null)) {
            int i = WhenMappings.$EnumSwitchMapping$0[snapPosition.ordinal()];
            if (i == 1) {
                snapPosition2 = DesktopTasksController.SnapPosition.RIGHT;
            } else {
                if (i != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                snapPosition2 = DesktopTasksController.SnapPosition.LEFT;
            }
            boolean zIsAnyTaskTiledAndVisible$default = DesktopTasksController.isAnyTaskTiledAndVisible$default(this.desktopTasksController, runningTaskInfo.displayId, runningTaskInfo.userId, snapPosition2, Integer.valueOf(runningTaskInfo.taskId), null, 16, null);
            int i2 = runningTaskInfo.displayId;
            if (zIsAnyTaskTiledAndVisible$default) {
                updateDesktopScrim(i2, true);
            } else {
                updateDesktopScrimIfNeeded$default(this, i2, runningTaskInfo.userId, Integer.valueOf(runningTaskInfo.taskId), null, null, 24, null);
            }
        }
    }

    public final void handleToggleTaskSize(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z2) {
        updateDesktopScrim(runningTaskInfo.displayId, z || DesktopTasksController.isAnyTaskMaximizedOrDoubleTiled$default(this.desktopTasksController, runningTaskInfo.displayId, runningTaskInfo.userId, Integer.valueOf(runningTaskInfo.taskId), null, null, 24, null));
    }

    public final void onInit() {
        this.keyguardManager.addKeyguardLockedStateListener(this.mainExecutor, this);
        this.shellController.addOverviewVisibilityChangeListener(this);
    }

    @Override // android.app.KeyguardManager.KeyguardLockedStateListener
    public void onKeyguardLockedStateChanged(boolean z) {
        DesktopScrimController desktopScrimController;
        int[] displayIds = this.rootTaskDisplayAreaOrganizer.getDisplayIds();
        int length = displayIds.length;
        int i = 0;
        while (i < length) {
            int i2 = displayIds[i];
            if (z) {
                this.updateDesktopScrim(i2, false);
                desktopScrimController = this;
            } else {
                desktopScrimController = this;
                updateDesktopScrimIfNeeded$default(desktopScrimController, i2, this.shellController.getCurrentUserId(), null, null, null, 28, null);
            }
            i++;
            this = desktopScrimController;
        }
    }

    @Override // com.android.wm.shell.sysui.OverviewVisibilityChangeListener
    public void onOverviewHidden(int i) {
        updateDesktopScrimIfNeeded$default(this, i, this.shellController.getCurrentUserId(), null, null, null, 28, null);
    }

    @Override // com.android.wm.shell.sysui.OverviewVisibilityChangeListener
    public void onOverviewShown(int i) {
        updateDesktopScrim(i, false);
    }

    public final void removeDesktopScrimListener(DesktopScrimListener desktopScrimListener) {
        this.mDesktopScrimListeners.remove(desktopScrimListener);
    }

    @VisibleForTesting
    public final void updateDesktopScrim(int i, boolean z) {
        if (Intrinsics.areEqual(this.lastAppliedScrimState.get(Integer.valueOf(i)), Boolean.valueOf(z))) {
            return;
        }
        this.lastAppliedScrimState.put(Integer.valueOf(i), Boolean.valueOf(z));
        this.desktopRemoteListener.onTaskbarCornerRoundingUpdate(z, i);
        this.wallpaperService.setWallpaperDimAmount(z ? this.wallpaperDimAmount : 0.0f, i, true);
    }

    public final void updateDesktopScrimIfNeeded(int i, int i2, Integer num, Integer num2, Rect rect) {
        updateDesktopScrim(i, this.desktopTasksController.isAnyTaskMaximizedOrDoubleTiled(i, i2, num, num2, rect));
    }

    public final void updateDesktopScrimOnResize(int i, int i2, Rect rect) {
        int i3;
        boolean z;
        if (!this.desktopTasksController.isMaximizedToStableBoundsEdges(i, rect)) {
            i3 = i;
            if (!DesktopTasksController.isAnyTaskMaximizedOrDoubleTiled$default(this.desktopTasksController, i3, this.shellController.getCurrentUserId(), Integer.valueOf(i2), null, null, 24, null)) {
                z = false;
            }
            updateDesktopScrim(i3, z);
        }
        i3 = i;
        z = true;
        updateDesktopScrim(i3, z);
    }
}
