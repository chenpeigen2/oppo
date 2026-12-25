package com.oplus.systemui.seedlingservice.tip;

import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NormalTip$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NormalTip$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return NormalTip.sendIntent$lambda$4((SeedlingIntent) obj);
            default:
                return NormalTip$cancelIntent$cancelRunnable$1.run$lambda$0((String) obj);
        }
    }
}
