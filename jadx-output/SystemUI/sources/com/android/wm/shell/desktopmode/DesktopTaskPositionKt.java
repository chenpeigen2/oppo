package com.android.wm.shell.desktopmode;

import android.app.TaskInfo;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Size;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.DesktopModeCompatUtils;
import com.android.internal.policy.DesktopModeLaunchBoundsUtils;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.DesktopTaskPosition;
import com.heytap.accessory.constant.AFConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopTaskPositionKt {
    public static final boolean applyLayoutGravityIfNeeded(TaskInfo taskInfo, Rect rect, Rect rect2) {
        int i;
        int i2;
        ActivityInfo.WindowLayout windowLayout;
        ActivityInfo activityInfo = taskInfo.topActivityInfo;
        if (activityInfo == null || (windowLayout = activityInfo.windowLayout) == null) {
            i = 0;
            i2 = 0;
        } else {
            int i3 = windowLayout.gravity;
            i2 = i3 & 7;
            i = i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        }
        if (i <= 0 && i2 <= 0) {
            return false;
        }
        DesktopModeCompatUtils.applyLayoutGravity(i, i2, rect, rect2);
        return true;
    }

    public static final void cascadeWindow(Resources resources, Rect rect, Rect rect2, Rect rect3, boolean z) {
        if (z) {
            cascadeWindowForRememberedBounds(resources, rect, rect2, rect3);
            return;
        }
        Rect rect4 = new Rect(rect3);
        DesktopTaskPosition desktopTaskPosition = getDesktopTaskPosition(rect, rect2);
        DesktopTaskPosition.Center center = DesktopTaskPosition.Center.INSTANCE;
        Point topLeftCoordinates = center.getTopLeftCoordinates(rect, rect4);
        rect4.offsetTo(topLeftCoordinates.x, topLeftCoordinates.y);
        if (!prevBoundsMovedAboveThreshold(resources, rect2, rect4) || !Intrinsics.areEqual(center, desktopTaskPosition)) {
            topLeftCoordinates = desktopTaskPosition.next().getTopLeftCoordinates(rect, rect3);
        }
        rect3.offsetTo(topLeftCoordinates.x, topLeftCoordinates.y);
    }

    public static final void cascadeWindowForRememberedBounds(Resources resources, Rect rect, Rect rect2, Rect rect3) {
        DesktopTaskPosition desktopTaskPosition = getDesktopTaskPosition(rect, rect3);
        if (Intrinsics.areEqual(desktopTaskPosition, DesktopTaskPosition.Maximized.INSTANCE) || Intrinsics.areEqual(desktopTaskPosition, DesktopTaskPosition.LeftSnapped.INSTANCE) || Intrinsics.areEqual(desktopTaskPosition, DesktopTaskPosition.RightSnapped.INSTANCE) || prevBoundsMovedAboveThreshold(resources, rect2, rect3)) {
            return;
        }
        Point topLeftCoordinates = getDesktopTaskPosition(rect, rect2).next().getTopLeftCoordinates(rect, rect3);
        rect3.offsetTo(topLeftCoordinates.x, topLeftCoordinates.y);
    }

    public static final void cascadeWindowStepped(Rect rect, Rect rect2, List<Rect> list, boolean z, Resources resources) {
        Rect rectCenterInScreen;
        if (DesktopModeLaunchBoundsUtils.isMaximizedOrSnapped(rect, rect2)) {
            return;
        }
        if (z) {
            rectCenterInScreen = rect2;
        } else {
            rectCenterInScreen = DesktopModeLaunchBoundsUtils.centerInScreen(new Size(rect2.width(), rect2.height()), rect);
            rectCenterInScreen.getClass();
        }
        DesktopModeLaunchBoundsUtils.cascadeWindowStepped(rect, rectCenterInScreen, list, resources);
        rect2.set(rectCenterInScreen);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public static final DesktopTaskPosition getDesktopTaskPosition(Rect rect, Rect rect2) {
        if (Intrinsics.areEqual(rect, rect2)) {
            return DesktopTaskPosition.Maximized.INSTANCE;
        }
        if (rect.left == rect2.left && rect.height() == rect2.height() && rect.top == rect2.top) {
            return DesktopTaskPosition.LeftSnapped.INSTANCE;
        }
        if (rect.right == rect2.right && rect.height() == rect2.height() && rect.top == rect2.top) {
            return DesktopTaskPosition.RightSnapped.INSTANCE;
        }
        int i = rect.top;
        int i2 = rect2.top;
        if (i == i2 && rect.left == rect2.left && rect.bottom != rect2.bottom) {
            return DesktopTaskPosition.TopLeft.INSTANCE;
        }
        if (i == i2 && rect.right == rect2.right && rect.bottom != rect2.bottom) {
            return DesktopTaskPosition.TopRight.INSTANCE;
        }
        int i3 = rect.bottom;
        int i4 = rect2.bottom;
        return (i3 == i4 && rect.left == rect2.left && i != i2) ? DesktopTaskPosition.BottomLeft.INSTANCE : (i3 == i4 && rect.right == rect2.right && i != i2) ? DesktopTaskPosition.BottomRight.INSTANCE : DesktopTaskPosition.Center.INSTANCE;
    }

    public static final boolean prevBoundsMovedAboveThreshold(Resources resources, Rect rect, Rect rect2) throws Resources.NotFoundException {
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.freeform_required_visible_empty_space_in_header);
        return (rect2.left - rect.left > dimensionPixelSize) || (rect2.top - rect.top > dimensionPixelSize) || (rect.right - rect2.right > dimensionPixelSize) || (rect.bottom - rect2.bottom > dimensionPixelSize);
    }
}
