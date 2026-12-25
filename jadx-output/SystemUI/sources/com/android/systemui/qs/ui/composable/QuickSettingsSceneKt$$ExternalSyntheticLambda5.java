package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsSceneKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ NotificationScrollView f$1;
    public /* synthetic */ QuickSettingsSceneContentViewModel f$2;
    public /* synthetic */ ShadeHeaderViewModel f$3;
    public /* synthetic */ NotificationsPlaceholderViewModel f$4;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ SaveableSession f$7;
    public /* synthetic */ InteractionJankMonitor f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        NotificationScrollView notificationScrollView = this.f$1;
        QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel = this.f$2;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$3;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$4;
        Modifier modifier = this.f$6;
        SaveableSession saveableSession = this.f$7;
        InteractionJankMonitor interactionJankMonitor = this.f$8;
        int i = this.f$9;
        ((Integer) obj2).getClass();
        QuickSettingsSceneKt.QuickSettingsScene(contentScope, notificationScrollView, quickSettingsSceneContentViewModel, shadeHeaderViewModel, notificationsPlaceholderViewModel, modifier, saveableSession, interactionJankMonitor, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
