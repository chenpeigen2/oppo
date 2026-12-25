package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.layout.LayoutCoordinates;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadsUpNotificationPlaceholdersKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationsPlaceholderViewModel f$0;

    public /* synthetic */ HeadsUpNotificationPlaceholdersKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.setHeadsUpBounds(NotificationsKt.rawBoundsInWindow((LayoutCoordinates) obj));
                break;
            default:
                ((Boolean) obj).getClass();
                break;
        }
        return Unit.INSTANCE;
    }
}
