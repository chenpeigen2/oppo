package com.oplus.systemui.notification.extbutton;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ExtButtonController$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExtButtonController f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ ExtButtonController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ExtButtonController.m10290$r8$lambda$T8yVufvfIwMI212sHpRUByCDLI(this.f$1, this.f$0, (NotificationExtButtonView) obj, this.f$2);
            default:
                return ExtButtonController.$r8$lambda$r2E781flQdnHisKx5bC1AyelLLc(this.f$1, this.f$0, (NotificationExtButtonView) obj, this.f$2);
        }
    }
}
