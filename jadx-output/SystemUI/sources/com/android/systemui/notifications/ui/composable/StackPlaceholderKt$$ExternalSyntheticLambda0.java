package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StackPlaceholderKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationsPlaceholderViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$0;
        switch (i) {
            case 0:
                notificationsPlaceholderViewModel.getClass();
                break;
            default:
                long jPositionInWindow = LayoutCoordinatesKt.positionInWindow((LayoutCoordinates) obj);
                notificationsPlaceholderViewModel.getClass();
                notificationsPlaceholderViewModel.setStackScrollTop(Float.intBitsToFloat((int) (jPositionInWindow & 4294967295L)));
                break;
        }
        return Unit.INSTANCE;
    }
}
