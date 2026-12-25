package com.oplus.systemui.notification.extbutton;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.extbutton.model.ExtButtonInfo;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ExtButtonController$$ExternalSyntheticLambda18 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ ExtButtonController$$ExternalSyntheticLambda18(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ExpandableNotificationRow expandableNotificationRow = this.f$0;
                ExtButtonInfo extButtonInfo = (ExtButtonInfo) this.f$1;
                int i = this.f$2;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("phase=extButtonClick result=await_aar_remove key=", expandableNotificationRow.getKey(), " button=", extButtonInfo.getName(), " index=");
                sbM.append(i);
                return sbM.toString();
            default:
                ExpandableNotificationRow expandableNotificationRow2 = this.f$0;
                int i2 = this.f$2;
                ExtButtonRowData extButtonRowData = (ExtButtonRowData) this.f$1;
                String key = expandableNotificationRow2.getKey();
                Integer addRemoveContentBase = extButtonRowData.getAddRemoveContentBase();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i2, "phase=controller.prepareAdd key=", key, " extButtonHeight=", " contentBase=");
                sbM4621m.append(addRemoveContentBase);
                return sbM4621m.toString();
        }
    }
}
