package com.android.systemui.statusbar.notification.row;

import android.view.View;
import com.android.systemui.statusbar.notification.SourceType;
import com.oplus.systemui.notification.row.OplusNotificationClickEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ExpandableNotificationRow$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ExpandableNotificationRow expandableNotificationRow = this.f$0;
                View view = (View) this.f$1;
                SourceType sourceType = ExpandableNotificationRow.BASE_VALUE;
                view.setVisibility(4);
                expandableNotificationRow.resetAllContentAlphas();
                break;
            default:
                OplusNotificationClickEffect oplusNotificationClickEffect = (OplusNotificationClickEffect) this.f$1;
                ExpandableNotificationRow expandableNotificationRow2 = this.f$0;
                SourceType sourceType2 = ExpandableNotificationRow.BASE_VALUE;
                oplusNotificationClickEffect.handleClickAnimation(expandableNotificationRow2, true, false, "REVERT_EXP_CLICK_1", null);
                break;
        }
    }
}
