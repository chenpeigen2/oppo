package com.oplus.systemui.notification.extbutton;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.extbutton.model.ExtButtonInfo;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ExtButtonController$$ExternalSyntheticLambda13 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ExtButtonController$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("phase=controller.revealForPendingHide layout key=", this.f$0.getKey(), " height=", ((NotificationExtButtonView) this.f$1).getHeight());
            case 1:
                ExpandableNotificationRow expandableNotificationRow = this.f$0;
                ExtButtonRowData extButtonRowData = (ExtButtonRowData) this.f$1;
                return "phase=controller.prepareRemove key=" + expandableNotificationRow.getKey() + " contentBase=" + extButtonRowData.getAddRemoveContentBase();
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("phase=extButtonClick result=skip reason=no_or_canceled_intent key=", this.f$0.getKey(), " button=", ((ExtButtonInfo) this.f$1).getName());
        }
    }
}
