package com.oplus.systemui.statusbar.seeding;

import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SeedlingPluginManager$$ExternalSyntheticLambda3 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SeedlingPluginManager.Companion companion = SeedlingPluginManager.Companion;
        return Boolean.valueOf(FeatureOption.isFluidDevice());
    }
}
