package com.oplus.systemui.notification.extbutton;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ExtButtonController$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ ExtButtonController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        String key;
        String str;
        String str2;
        switch (this.$r8$classId) {
            case 0:
                ExpandableNotificationRow expandableNotificationRow = this.f$0;
                z = this.f$1;
                key = expandableNotificationRow.getKey();
                str = "phase=controller.startInflate key=";
                str2 = " animate=";
                break;
            case 1:
                ExpandableNotificationRow expandableNotificationRow2 = this.f$0;
                z = this.f$1;
                key = expandableNotificationRow2.getKey();
                str = "phase=controller.abortAddRemove key=";
                str2 = " reason=groupExpansion pendingDetach=";
                break;
            case 2:
                ExpandableNotificationRow expandableNotificationRow3 = this.f$0;
                z = this.f$1;
                key = expandableNotificationRow3.getKey();
                str = "phase=controller.prepareGroupExpansion key=";
                str2 = " expanding=";
                break;
            default:
                ExpandableNotificationRow expandableNotificationRow4 = this.f$0;
                z = this.f$1;
                key = expandableNotificationRow4.getKey();
                str = "phase=controller.finishAddRemove key=";
                str2 = " pendingDetach=";
                break;
        }
        return KeyguardLogger$$ExternalSyntheticOutline0.m(str, key, str2, z);
    }
}
