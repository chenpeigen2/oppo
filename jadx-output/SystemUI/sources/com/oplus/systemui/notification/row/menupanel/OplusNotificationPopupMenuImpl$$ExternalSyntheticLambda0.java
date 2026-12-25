package com.oplus.systemui.notification.row.menupanel;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return OplusNotificationPopupMenuImpl.$r8$lambda$wUVF2Ixub1VO_nR6fzx0G3onhEk((OplusNotificationPopupMenuImpl) obj);
            default:
                ((ExpandableNotificationRow) obj).animateResetTranslation();
                return Unit.INSTANCE;
        }
    }
}
