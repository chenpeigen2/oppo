package com.android.systemui.shade.ui.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeHeaderViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        boolean z = true;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$0;
        switch (i) {
            case 0:
                KProperty[] kPropertyArr = ShadeHeaderViewModel.$$delegatedProperties;
                return Boolean.valueOf(!shadeHeaderViewModel.getPrivacyItems().isEmpty());
            default:
                KProperty[] kPropertyArr2 = ShadeHeaderViewModel.$$delegatedProperties;
                if (!shadeHeaderViewModel.isMicCameraIndicationEnabled() && !shadeHeaderViewModel.isLocationIndicationEnabled()) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
