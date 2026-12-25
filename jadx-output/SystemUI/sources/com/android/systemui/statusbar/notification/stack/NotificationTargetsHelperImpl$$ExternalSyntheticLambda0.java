package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationTargetsHelperImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExpandableView expandableView = (ExpandableView) obj;
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(expandableView.getVisibility() == 0);
            default:
                return Boolean.valueOf(expandableView.getVisibility() == 0);
        }
    }
}
