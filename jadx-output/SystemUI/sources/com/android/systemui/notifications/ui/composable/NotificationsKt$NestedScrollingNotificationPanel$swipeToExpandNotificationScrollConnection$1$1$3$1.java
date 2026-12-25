package com.android.systemui.notifications.ui.composable;

import com.android.compose.nestedscroll.OnStopScope;
import com.android.compose.nestedscroll.ScrollController;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationsKt$NestedScrollingNotificationPanel$swipeToExpandNotificationScrollConnection$1$1$3$1 implements ScrollController {
    public /* synthetic */ NotificationsPlaceholderViewModel $viewModel;

    @Override // com.android.compose.nestedscroll.ScrollController
    public final void onCancel() {
    }

    @Override // com.android.compose.nestedscroll.ScrollController
    /* renamed from: onScroll-CXx0G_w */
    public final float mo4977onScrollCXx0G_w(float f) {
        if (this.$viewModel.isCurrentGestureExpandingNotification()) {
            return f;
        }
        return 0.0f;
    }

    @Override // com.android.compose.nestedscroll.ScrollController
    public final Object onStop(OnStopScope onStopScope, float f, Continuation continuation) {
        return Boxing.boxFloat(0.0f);
    }
}
