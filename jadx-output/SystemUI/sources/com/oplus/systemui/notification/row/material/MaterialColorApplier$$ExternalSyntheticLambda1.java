package com.oplus.systemui.notification.row.material;

import android.content.Context;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class MaterialColorApplier$$ExternalSyntheticLambda1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaterialColorApplier f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MaterialColorApplier$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                return MaterialColorApplier.$r8$lambda$GvqBHeGc7m4_A86jEuT10qwRePk(this.f$0, (MaterialColorMode) this.f$1, (Context) obj, (View) obj2, (ExpandableNotificationRow) obj3);
            case 1:
                return MaterialColorApplier.m10333$r8$lambda$S1etHQbHv9hF2Z3fAC_b22dkYk(this.f$0, (MaterialColorMode) this.f$1, (Context) obj, (View) obj2, (ExpandableNotificationRow) obj3);
            default:
                return MaterialColorApplier.m10332$r8$lambda$2gMem6zXgzfe7FBgSDAt7BLX_k(this.f$0, (NotificationColorTransitionPalette) this.f$1, (Context) obj, (View) obj2, (ExpandableNotificationRow) obj3);
        }
    }
}
