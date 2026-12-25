package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.IntSize;
import com.android.systemui.notifications.ui.YSpace;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimBounds;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationsPlaceholderViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$0;
        switch (i) {
            case 0:
                notificationsPlaceholderViewModel.onConstrainedAvailableSpaceChanged((int) (((IntSize) obj).packedValue & 4294967295L));
                break;
            case 1:
                ((Float) obj).getClass();
                NotificationsKt$NestedScrollingNotificationPanel$swipeToExpandNotificationScrollConnection$1$1$3$1 notificationsKt$NestedScrollingNotificationPanel$swipeToExpandNotificationScrollConnection$1$1$3$1 = new NotificationsKt$NestedScrollingNotificationPanel$swipeToExpandNotificationScrollConnection$1$1$3$1();
                notificationsKt$NestedScrollingNotificationPanel$swipeToExpandNotificationScrollConnection$1$1$3$1.$viewModel = notificationsPlaceholderViewModel;
                VarHandle.storeStoreFence();
                break;
            case 2:
                YSpace ySpaceRawBoundsInWindow = NotificationsKt.rawBoundsInWindow((LayoutCoordinates) obj);
                notificationsPlaceholderViewModel.getClass();
                notificationsPlaceholderViewModel.setStackBounds(ySpaceRawBoundsInWindow);
                break;
            case 3:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow(layoutCoordinates, true);
                YSpace ySpaceRawBoundsInWindow2 = NotificationsKt.rawBoundsInWindow(layoutCoordinates);
                notificationsPlaceholderViewModel.onScrimBoundsChanged(new ShadeScrimBounds(rectBoundsInWindow.getLeft(), ySpaceRawBoundsInWindow2.top, rectBoundsInWindow.getRight(), ySpaceRawBoundsInWindow2.bottom));
                break;
            default:
                notificationsPlaceholderViewModel.onLockScreenStackBottomChanged(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj, true).getBottom());
                break;
        }
        return Unit.INSTANCE;
    }
}
