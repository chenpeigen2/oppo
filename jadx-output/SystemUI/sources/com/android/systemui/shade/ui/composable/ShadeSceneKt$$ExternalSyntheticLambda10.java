package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda10 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ Function0 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ NotificationScrollView f$2;
    public /* synthetic */ ShadeSceneContentViewModel f$3;
    public /* synthetic */ ShadeHeaderViewModel f$4;
    public /* synthetic */ NotificationsPlaceholderViewModel f$5;
    public /* synthetic */ Modifier f$7;
    public /* synthetic */ SaveableSession f$8;
    public /* synthetic */ InteractionJankMonitor f$9;

    public /* synthetic */ ShadeSceneKt$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = this.f$0;
                NotificationScrollView notificationScrollView = this.f$2;
                ShadeSceneContentViewModel shadeSceneContentViewModel = this.f$3;
                ShadeHeaderViewModel shadeHeaderViewModel = this.f$4;
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$5;
                Modifier modifier = this.f$7;
                SaveableSession saveableSession = this.f$8;
                InteractionJankMonitor interactionJankMonitor = this.f$9;
                Function0 function0 = this.f$10;
                int i = this.f$11;
                ((Integer) obj2).getClass();
                ShadeSceneKt.SplitShade(RecomposeScopeImplKt.updateChangedFlags(i | 1), (Composer) obj, modifier, contentScope, interactionJankMonitor, saveableSession, shadeHeaderViewModel, shadeSceneContentViewModel, notificationScrollView, notificationsPlaceholderViewModel, function0);
                break;
            default:
                ContentScope contentScope2 = this.f$0;
                NotificationScrollView notificationScrollView2 = this.f$2;
                ShadeSceneContentViewModel shadeSceneContentViewModel2 = this.f$3;
                ShadeHeaderViewModel shadeHeaderViewModel2 = this.f$4;
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel2 = this.f$5;
                InteractionJankMonitor interactionJankMonitor2 = this.f$9;
                Modifier modifier2 = this.f$7;
                SaveableSession saveableSession2 = this.f$8;
                Function0 function02 = this.f$10;
                int i2 = this.f$11;
                ((Integer) obj2).getClass();
                ShadeSceneKt.SingleShade(RecomposeScopeImplKt.updateChangedFlags(i2 | 1), (Composer) obj, modifier2, contentScope2, interactionJankMonitor2, saveableSession2, shadeHeaderViewModel2, shadeSceneContentViewModel2, notificationScrollView2, notificationsPlaceholderViewModel2, function02);
                break;
        }
        return Unit.INSTANCE;
    }
}
