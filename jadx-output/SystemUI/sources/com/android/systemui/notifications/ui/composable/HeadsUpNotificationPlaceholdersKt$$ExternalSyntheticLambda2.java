package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadsUpNotificationPlaceholdersKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ NotificationScrollView f$2;
    public /* synthetic */ NotificationsPlaceholderViewModel f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    public /* synthetic */ HeadsUpNotificationPlaceholdersKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = this.f$0;
                String str = this.f$1;
                NotificationScrollView notificationScrollView = this.f$2;
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$3;
                Modifier modifier = this.f$4;
                int i = this.f$5;
                int i2 = this.f$6;
                ((Integer) obj2).intValue();
                HeadsUpNotificationPlaceholdersKt.HeadsUpNotificationPlaceholder(contentScope, str, notificationScrollView, notificationsPlaceholderViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                ContentScope contentScope2 = this.f$0;
                String str2 = this.f$1;
                NotificationScrollView notificationScrollView2 = this.f$2;
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel2 = this.f$3;
                Modifier modifier2 = this.f$4;
                int i3 = this.f$5;
                int i4 = this.f$6;
                ((Integer) obj2).intValue();
                HeadsUpNotificationPlaceholdersKt.SnoozableHeadsUpNotificationPlaceholder(contentScope2, str2, notificationScrollView2, notificationsPlaceholderViewModel2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
