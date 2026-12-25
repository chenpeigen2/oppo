package com.oplus.systemui.notification.extbutton;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ExtButtonController$$ExternalSyntheticLambda12 implements Function0 {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        String key = expandableNotificationRow.getKey();
        float groupExpansionProgress = expandableNotificationRow.mRowEx.getGroupExpansionProgress();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("phase=controller.prepareGroupAarOverlay key=", key, " expanding=", z, " extButtonHeight=");
        sbM.append(i);
        sbM.append(" progress=");
        sbM.append(groupExpansionProgress);
        return sbM.toString();
    }
}
