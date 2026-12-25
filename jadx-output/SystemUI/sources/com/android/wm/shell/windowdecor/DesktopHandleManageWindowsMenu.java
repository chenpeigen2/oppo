package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.window.TaskSnapshot;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.ColorKt;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.DesktopMenuPositionUtilityKt;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopHandleManageWindowsMenu extends ManageWindowsViewContainer {
    private final ActivityManager.RunningTaskInfo callerTaskInfo;
    private final int captionWidth;
    private final int captionX;
    private final DesktopState desktopState;
    private AdditionalViewContainer menuViewContainer;
    private final SplitScreenController splitScreenController;
    private final WindowManagerWrapper windowManagerWrapper;

    public DesktopHandleManageWindowsMenu(ActivityManager.RunningTaskInfo runningTaskInfo, SplitScreenController splitScreenController, int i, int i2, WindowManagerWrapper windowManagerWrapper, DesktopState desktopState, Context context, List<? extends Pair<Integer, ? extends TaskSnapshot>> list, Function1 function1, Function0 function0) {
        super(context, ColorKt.m3041toArgb8_81llA(new DecorThemeUtil(context).getColorScheme(runningTaskInfo).m1155getBackground0d7_KjU()));
        this.callerTaskInfo = runningTaskInfo;
        this.splitScreenController = splitScreenController;
        this.captionX = i;
        this.captionWidth = i2;
        this.windowManagerWrapper = windowManagerWrapper;
        this.desktopState = desktopState;
        createMenu(list, function1, function0);
        ManageWindowsViewContainer.animateOpen$default(this, null, 1, null);
    }

    private final Point calculateMenuPosition() {
        return DesktopMenuPositionUtilityKt.calculateMenuPosition(this.splitScreenController, this.callerTaskInfo, getContext().getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_margin_top), this.captionX, 0, this.captionWidth, getMenuView().getMenuWidth(), isRtl(getContext()));
    }

    private final boolean isRtl(Context context) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(context) == 1;
    }

    @Override // com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer
    public void addToContainer(ManageWindowsViewContainer.ManageWindowsView manageWindowsView) {
        Point pointCalculateMenuPosition = calculateMenuPosition();
        this.menuViewContainer = new AdditionalSystemViewContainer(this.windowManagerWrapper, this.callerTaskInfo.taskId, pointCalculateMenuPosition.x, pointCalculateMenuPosition.y, manageWindowsView.getMenuWidth(), manageWindowsView.getScrollableMenuHeight(), 262152, 0, this.desktopState.canEnterDesktopModeOrShowAppHandle(), manageWindowsView.getScrollableMenuView(), 128, (DefaultConstructorMarker) null);
    }

    @Override // com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer
    public void removeFromContainer() {
        AdditionalViewContainer additionalViewContainer = this.menuViewContainer;
        if (additionalViewContainer != null) {
            additionalViewContainer.releaseView();
        }
    }
}
