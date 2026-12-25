package com.oplus.systemui.plugins.qs;

import com.oplus.systemui.plugins.qs.OplusQSRootViewComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusQSRootViewComponent$$ExternalSyntheticLambda5 implements Function3 {
    public /* synthetic */ OplusQSRootViewComponent f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        float fFloatValue3 = ((Float) obj3).floatValue();
        OplusQSRootViewComponent.Companion companion = OplusQSRootViewComponent.Companion;
        oplusQSRootViewComponent.setTileZoneScaleInfo(fFloatValue, fFloatValue2, fFloatValue3, true);
        return Unit.INSTANCE;
    }
}
