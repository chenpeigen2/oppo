package com.oplus.systemui.notification.extbutton;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ExtButtonController$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Integer f$3;
    public /* synthetic */ Integer f$4;
    public /* synthetic */ ExtButtonRowData f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        Integer num = this.f$3;
        Integer num2 = this.f$4;
        ExtButtonRowData extButtonRowData = this.f$5;
        float f = this.f$6;
        float f2 = this.f$7;
        String key = expandableNotificationRow.getKey();
        Integer addRemoveContentBase = extButtonRowData.getAddRemoveContentBase();
        if (addRemoveContentBase == null) {
            addRemoveContentBase = extButtonRowData.getGroupAnimContentBase();
        }
        int actualHeight = expandableNotificationRow.getActualHeight();
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "phase=pinExtButton key=", key, " ty=", " extra=");
        sbM4621m.append(i2);
        sbM4621m.append(" groupTarget=");
        sbM4621m.append(num);
        sbM4621m.append(" addRemoveTarget=");
        sbM4621m.append(num2);
        sbM4621m.append(" contentBase=");
        sbM4621m.append(addRemoveContentBase);
        sbM4621m.append(" actual=");
        IconProvider$$ExternalSyntheticOutline0.m(f, actualHeight, " swipeTx=", " radius=", sbM4621m);
        sbM4621m.append(f2);
        return sbM4621m.toString();
    }
}
