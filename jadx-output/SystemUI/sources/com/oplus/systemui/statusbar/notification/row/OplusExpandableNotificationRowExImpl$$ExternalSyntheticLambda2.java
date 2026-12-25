package com.oplus.systemui.statusbar.notification.row;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ View f$4;
    public /* synthetic */ NotificationExtButtonView f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        float f3 = this.f$3;
        View view = this.f$4;
        NotificationExtButtonView notificationExtButtonView = this.f$5;
        OplusExpandableNotificationRowExImpl.Companion companion = OplusExpandableNotificationRowExImpl.Companion;
        String key = expandableNotificationRow.getKey();
        float translationX = expandableNotificationRow.getTranslationX();
        float translationX2 = view.getTranslationX();
        float translationX3 = notificationExtButtonView.getTranslationX();
        float pivotX = view.getPivotX();
        StringBuilder sbM = ConstraintSet$$ExternalSyntheticOutline0.m("phase=setTranslationX key=", key, " tx=", f, " rowTx=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, translationX, " xValue=", f2, " radius=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, " contentTx=", translationX2, " extButtonTx=");
        sbM.append(translationX3);
        sbM.append(" pivotX=");
        sbM.append(pivotX);
        return sbM.toString();
    }
}
