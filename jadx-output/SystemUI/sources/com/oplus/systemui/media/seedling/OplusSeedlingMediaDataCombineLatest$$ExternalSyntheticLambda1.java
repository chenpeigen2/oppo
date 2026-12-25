package com.oplus.systemui.media.seedling;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.media.seedling.OplusSeedlingMediaDataCombineLatest;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusSeedlingMediaDataCombineLatest$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SeedlingMediaData seedlingMediaData = (SeedlingMediaData) obj;
        OplusSeedlingMediaDataCombineLatest.Companion companion = OplusSeedlingMediaDataCombineLatest.Companion;
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(seedlingMediaData.getState(), seedlingMediaData.getPackageName(), "_");
    }
}
