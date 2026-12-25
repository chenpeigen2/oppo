package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Integer num = (Integer) obj2;
                return Boolean.valueOf(num == null || ((MobileIconViewModelKairos) obj).getSubscriptionId() != num.intValue());
            default:
                return StackedMobileIconViewModelKairos.$r8$lambda$erllGvihcU2jkI0c8vdT_oqfjm8((StackedMobileIconViewModelKairos) obj2, (MobileContentDescription) obj);
        }
    }
}
