package com.android.wm.shell.compatui.api;

import android.content.res.Configuration;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CompatUISharedState$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Configuration f$0;

    public /* synthetic */ CompatUISharedState$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Configuration configuration = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(configuration.getLayoutDirection());
            default:
                return CompatUISharedState._init_$lambda$1(configuration);
        }
    }
}
