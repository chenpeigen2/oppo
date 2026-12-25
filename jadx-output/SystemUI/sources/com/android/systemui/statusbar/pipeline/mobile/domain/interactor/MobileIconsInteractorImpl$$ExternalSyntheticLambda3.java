package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.settingslib.mobile.MobileMappings;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MobileIconsInteractorImpl$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MobileMappings.Config config = (MobileMappings.Config) obj;
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(config != null ? config.alwaysShowDataRatIcon : false);
            default:
                return Boolean.valueOf(config != null ? config.alwaysShowCdmaRssi : false);
        }
    }
}
