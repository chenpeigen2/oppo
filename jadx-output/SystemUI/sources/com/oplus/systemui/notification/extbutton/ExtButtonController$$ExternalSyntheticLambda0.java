package com.oplus.systemui.notification.extbutton;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ExtButtonController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;

    public /* synthetic */ ExtButtonController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        switch (i) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m("phase=controller.finishGroupExpansion key=", expandableNotificationRow.getKey(), " ");
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("phase=controller.maybeStartAddAnimation skip reason=not_should_show key=", expandableNotificationRow.getKey(), " onKeyguard=", expandableNotificationRow.mOnKeyguard);
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("phase=controller.prepareAdd result=inflate_failed key=", expandableNotificationRow.getKey());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("phase=controller.requestAddRemoveAnim result=no_nssl key=", expandableNotificationRow.getKey());
            case 4:
                String key = expandableNotificationRow.getKey();
                boolean z = expandableNotificationRow.mOnKeyguard;
                boolean zIsAttachedToWindow = expandableNotificationRow.isAttachedToWindow();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("phase=controller.startInflate skip key=", key, " onKeyguard=", z, " attached=");
                sbM.append(zIsAttachedToWindow);
                return sbM.toString();
            case 5:
                return FileProvider$$ExternalSyntheticOutline0.m("phase=controller.applyPendingHide key=", expandableNotificationRow.getKey());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("phase=controller.onExtButtonRemoved result=defer_until_group_animation key=", expandableNotificationRow.getKey());
        }
    }
}
