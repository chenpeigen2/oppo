package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StackPlaceholderKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ NotificationsPlaceholderViewModel f$0;
    public /* synthetic */ ContentScope f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$0;
        ContentScope contentScope = this.f$1;
        Notifications$Elements notifications$Elements = Notifications$Elements.INSTANCE;
        notificationsPlaceholderViewModel.setStackAlpha(contentScope.currentAlpha(notifications$Elements.getStackPlaceholder()));
        notificationsPlaceholderViewModel.setStackScale(contentScope.currentScale(notifications$Elements.getStackPlaceholder()));
        return Unit.INSTANCE;
    }
}
