package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda28 implements Function0 {
    public /* synthetic */ NotificationsPlaceholderViewModel f$0;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$0;
        MutableState mutableState = this.f$2;
        notificationsPlaceholderViewModel.resetStackBounds();
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }
}
