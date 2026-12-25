package com.oplus.systemui.notification.extbutton;

import android.app.PendingIntent;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.extbutton.model.ExtButtonInfo;
import com.oplus.systemui.notification.extbutton.model.NotificationExtButtonEntry;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ExtButtonController$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExtButtonController f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;
    public /* synthetic */ NotificationExtButtonEntry f$2;

    public /* synthetic */ ExtButtonController$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws PendingIntent.CanceledException {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.handleButtonClick(this.f$1, (ExtButtonInfo) obj, this.f$2);
                break;
            case 1:
                this.f$0.handleButtonClick(this.f$1, (ExtButtonInfo) obj, this.f$2);
                break;
            case 2:
                this.f$0.handleButtonClick(this.f$1, (ExtButtonInfo) obj, this.f$2);
                break;
            default:
                this.f$0.handleButtonClick(this.f$1, (ExtButtonInfo) obj, this.f$2);
                break;
        }
        return Unit.INSTANCE;
    }
}
