package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import android.window.TaskSnapshot;
import androidx.compose.ui.graphics.ColorKt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewHostViewContainer;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import java.util.List;
import java.util.function.Supplier;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopHeaderManageWindowsMenu extends ManageWindowsViewContainer {
    private final ActivityManager.RunningTaskInfo callerTaskInfo;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private AdditionalViewContainer menuViewContainer;
    private final RootTaskDisplayAreaOrganizer rootTdaOrganizer;
    private final Supplier<SurfaceControl.Builder> surfaceControlBuilderSupplier;
    private final Supplier<SurfaceControl.Transaction> surfaceControlTransactionSupplier;
    private final int x;
    private final int y;

    public DesktopHeaderManageWindowsMenu(ActivityManager.RunningTaskInfo runningTaskInfo, int i, int i2, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, Context context, DesktopUserRepositories desktopUserRepositories, Supplier<SurfaceControl.Builder> supplier, Supplier<SurfaceControl.Transaction> supplier2, List<? extends Pair<Integer, ? extends TaskSnapshot>> list, Function1 function1, Function0 function0) {
        super(context, ColorKt.m3041toArgb8_81llA(new DecorThemeUtil(context).getColorScheme(runningTaskInfo).m1155getBackground0d7_KjU()));
        this.callerTaskInfo = runningTaskInfo;
        this.x = i;
        this.y = i2;
        this.displayController = displayController;
        this.rootTdaOrganizer = rootTaskDisplayAreaOrganizer;
        this.desktopUserRepositories = desktopUserRepositories;
        this.surfaceControlBuilderSupplier = supplier;
        this.surfaceControlTransactionSupplier = supplier2;
        createMenu(list, function1, function0);
        getMenuView().getScrollableMenuView().setPivotX(0.0f);
        getMenuView().getScrollableMenuView().setPivotY(0.0f);
        ManageWindowsViewContainer.animateOpen$default(this, null, 1, null);
    }

    private final AdditionalViewContainer createAsSystemViewContainer(Point point, int i) {
        return new AdditionalSystemViewContainer(new WindowManagerWrapper((WindowManager) getContext().getSystemService(WindowManager.class)), this.callerTaskInfo.taskId, point.x, point.y, getMenuView().getMenuWidth(), getMenuView().getScrollableMenuHeight(), i, WindowInsets.Type.systemBars(), false, (View) getMenuView().getScrollableMenuView(), 256, (DefaultConstructorMarker) null);
    }

    private final AdditionalViewContainer createAsViewHostContainer(Point point, int i) {
        SurfaceControl.Builder builder = this.surfaceControlBuilderSupplier.get();
        this.rootTdaOrganizer.attachToDisplayArea(this.callerTaskInfo.displayId, builder);
        SurfaceControl surfaceControlBuild = builder.setName("Manage Windows Menu").setContainerLayer().build();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(getMenuView().getMenuWidth(), getMenuView().getScrollableMenuHeight(), 2, i, -2);
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(getContext(), this.displayController.getDisplay(this.callerTaskInfo.displayId), new WindowlessWindowManager(this.callerTaskInfo.configuration, surfaceControlBuild, (InputTransferToken) null), "MaximizeMenu");
        surfaceControlViewHost.setView(getMenuView().getScrollableMenuView(), layoutParams);
        SurfaceControl.Transaction transaction = this.surfaceControlTransactionSupplier.get();
        transaction.setLayer(surfaceControlBuild, 80000).setPosition(surfaceControlBuild, point.x, point.y).show(surfaceControlBuild);
        transaction.apply();
        return new AdditionalViewHostViewContainer(surfaceControlBuild, surfaceControlViewHost, this.surfaceControlTransactionSupplier);
    }

    @VisibleForTesting
    public static /* synthetic */ void getMenuViewContainer$annotations() {
    }

    @Override // com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer
    public void addToContainer(ManageWindowsViewContainer.ManageWindowsView manageWindowsView) {
        Point point = new Point(this.x, this.y);
        this.menuViewContainer = this.desktopUserRepositories.getProfile(this.callerTaskInfo.userId).isTaskInFullImmersiveState(this.callerTaskInfo.taskId) ? createAsSystemViewContainer(point, 262152) : createAsViewHostContainer(point, 262152);
    }

    public final AdditionalViewContainer getMenuViewContainer() {
        return this.menuViewContainer;
    }

    @Override // com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer
    public void removeFromContainer() {
        AdditionalViewContainer additionalViewContainer = this.menuViewContainer;
        if (additionalViewContainer != null) {
            additionalViewContainer.releaseView();
        }
    }

    public final void setMenuViewContainer(AdditionalViewContainer additionalViewContainer) {
        this.menuViewContainer = additionalViewContainer;
    }
}
