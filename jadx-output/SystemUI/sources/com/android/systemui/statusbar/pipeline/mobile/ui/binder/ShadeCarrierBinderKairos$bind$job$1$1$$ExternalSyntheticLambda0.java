package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String str2;
        int i = this.$r8$classId;
        int i2 = this.f$0;
        switch (i) {
            case 0:
                str = "ShadeCarrierBinderKairos(subId=";
                str2 = ").bind";
                break;
            default:
                str = "ShadeCarrierBinderKairos(subId=";
                str2 = ").carrierName";
                break;
        }
        return ActionsConstraints$$ExternalSyntheticOutline0.m(i2, str, str2);
    }
}
