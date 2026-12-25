package com.android.systemui.statusbar.chips.ui.compose;

import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OngoingActivityChipKt$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ NotificationIconContainerViewBinder.IconViewStore f$0;
    public /* synthetic */ OngoingActivityChipModel.ChipIcon f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.iconView(((OngoingActivityChipModel.ChipIcon.StatusBarNotificationIcon) this.f$1).getNotificationKey());
    }
}
