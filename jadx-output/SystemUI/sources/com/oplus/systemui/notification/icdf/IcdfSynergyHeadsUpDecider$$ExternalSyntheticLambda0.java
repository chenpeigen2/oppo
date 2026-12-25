package com.oplus.systemui.notification.icdf;

import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class IcdfSynergyHeadsUpDecider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IcdfSynergyHeadsUpDecider f$0;

    public /* synthetic */ IcdfSynergyHeadsUpDecider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        IcdfSynergyHeadsUpDecider icdfSynergyHeadsUpDecider = this.f$0;
        switch (i) {
            case 0:
                return IcdfSynergyHeadsUpDecider.m10298$r8$lambda$Qeq3xf7_L5EfrwAYClKo3L9gGA(icdfSynergyHeadsUpDecider);
            default:
                return ((NotifPipeline) icdfSynergyHeadsUpDecider.notifPipeline.get()).getAllNotifs();
        }
    }
}
