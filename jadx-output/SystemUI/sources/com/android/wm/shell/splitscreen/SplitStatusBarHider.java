package com.android.wm.shell.splitscreen;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Binder;
import android.view.InsetsState;
import android.view.WindowInsets;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitStatusBarHider {
    private int currentSplitState = -1;
    private WindowContainerToken displayToken;
    private boolean isDeviceFolded;
    private boolean isLeftRightSplit;
    private boolean isSplitVisible;
    private final SplitState.SplitStateChangeListener splitStateListener;
    private int statusBarHeight;
    private boolean statusBarImmersiveForSplit;
    private final Binder systemBarOwner;
    private final ShellTaskOrganizer taskOrganizer;

    public SplitStatusBarHider(ShellTaskOrganizer shellTaskOrganizer, SplitState splitState, RootDisplayAreaOrganizer rootDisplayAreaOrganizer) {
        this.taskOrganizer = shellTaskOrganizer;
        SplitState.SplitStateChangeListener splitStateChangeListener = new SplitState.SplitStateChangeListener() { // from class: com.android.wm.shell.splitscreen.SplitStatusBarHider$splitStateListener$1
            @Override // com.android.wm.shell.common.split.SplitState.SplitStateChangeListener
            public final void onSplitStateChanged(int i) {
                SplitStatusBarHider splitStatusBarHider = this.this$0;
                splitStatusBarHider.updateStatusBarBehavior(i, splitStatusBarHider.isLeftRightSplit, this.this$0.isSplitVisible, this.this$0.isDeviceFolded);
            }
        };
        this.splitStateListener = splitStateChangeListener;
        this.systemBarOwner = new Binder();
        splitState.registerSplitStateChangeListener(splitStateChangeListener);
        WindowContainerToken displayTokenForDisplay = rootDisplayAreaOrganizer.getDisplayTokenForDisplay(0);
        if (displayTokenForDisplay != null) {
            this.displayToken = displayTokenForDisplay;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            throw null;
        }
    }

    private final boolean hideStatusBarForSplitState(int i) {
        return i == 3 || i == 4 || i == 100;
    }

    private final void setStatusBarVisibilityOverride(boolean z) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        WindowContainerToken windowContainerToken = this.displayToken;
        if (z) {
            if (windowContainerToken == null) {
                windowContainerToken = null;
            }
            windowContainerTransaction.addInsetsSource(windowContainerToken, this.systemBarOwner, 0, WindowInsets.Type.captionBar(), Insets.of(0, this.statusBarHeight, 0, 0), (Rect[]) null, 4);
            WindowContainerToken windowContainerToken2 = this.displayToken;
            windowContainerTransaction.setSystemBarVisibilityOverride(windowContainerToken2 != null ? windowContainerToken2 : null, this.systemBarOwner, WindowInsets.Type.navigationBars() | WindowInsets.Type.captionBar(), WindowInsets.Type.statusBars());
        } else {
            if (windowContainerToken == null) {
                windowContainerToken = null;
            }
            windowContainerTransaction.removeInsetsSource(windowContainerToken, this.systemBarOwner, 0, WindowInsets.Type.captionBar());
            WindowContainerToken windowContainerToken3 = this.displayToken;
            windowContainerTransaction.setSystemBarVisibilityOverride(windowContainerToken3 != null ? windowContainerToken3 : null, this.systemBarOwner, 0, 0);
        }
        this.taskOrganizer.applyTransaction(windowContainerTransaction);
        this.statusBarImmersiveForSplit = z;
    }

    private final boolean shouldPutStatusBarInImmersive(int i, boolean z, boolean z2) {
        if (z2 && z) {
            return hideStatusBarForSplitState(i);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStatusBarBehavior(int i, boolean z, boolean z2, boolean z3) {
        boolean zShouldPutStatusBarInImmersive = shouldPutStatusBarInImmersive(i, z, z2);
        if (i == this.currentSplitState && z == this.isLeftRightSplit && z2 == this.isSplitVisible && zShouldPutStatusBarInImmersive == this.statusBarImmersiveForSplit) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "Updating status bar for split, no change in state", new Object[0]);
            return;
        }
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN;
        ProtoLog.d(shellProtoLogGroup, "Updating status bar override leftRight=%b currentSplit=%d splitVisible=%b overridden=%b", new Object[]{Boolean.valueOf(this.isLeftRightSplit), Integer.valueOf(this.currentSplitState), Boolean.valueOf(this.isSplitVisible), Boolean.valueOf(this.statusBarImmersiveForSplit)});
        this.isLeftRightSplit = z;
        this.currentSplitState = i;
        this.isSplitVisible = z2;
        if (zShouldPutStatusBarInImmersive == this.statusBarImmersiveForSplit) {
            ProtoLog.d(shellProtoLogGroup, "No change in status bar override state", new Object[0]);
        } else {
            ProtoLog.d(shellProtoLogGroup, "Updating status bar override to %b", new Object[]{Boolean.valueOf(zShouldPutStatusBarInImmersive)});
            setStatusBarVisibilityOverride(zShouldPutStatusBarInImmersive);
        }
    }

    private final void updateStatusBarForAppHandle(boolean z, boolean z2) {
        throw new IllegalStateException("showAppHandleLargeScreens() should be enabled");
    }

    public final boolean isStatusBarImmersive() {
        return this.statusBarImmersiveForSplit;
    }

    public final void onFoldStateChanged(boolean z) {
        updateStatusBarBehavior(this.currentSplitState, this.isLeftRightSplit, this.isSplitVisible, z);
    }

    public final void onInsetsChanged(InsetsState insetsState, Rect rect) {
        this.statusBarHeight = insetsState.calculateInsets(rect, rect, WindowInsets.Type.statusBars(), true).top;
    }

    public final void onLeftRightSplitUpdated(boolean z) {
        updateStatusBarBehavior(this.currentSplitState, z, this.isSplitVisible, this.isDeviceFolded);
    }

    public final void onSplitVisibilityChanged(boolean z) {
        updateStatusBarBehavior(this.currentSplitState, this.isLeftRightSplit, z, this.isDeviceFolded);
    }
}
