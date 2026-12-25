package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileMappingsProxy f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        MobileMappingsProxy mobileMappingsProxy = this.f$0;
        MobileMappings.Config config = (MobileMappings.Config) obj2;
        switch (i) {
            case 0:
                return mobileMappingsProxy.mapIconSets(config);
            default:
                return mobileMappingsProxy.getDefaultIcons(config);
        }
    }
}
