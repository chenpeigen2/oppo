package com.oplus.systemui.qs.res.data.repository;

import com.coui.appcompat.COUIMaterialStateManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class QSPersonalityRepository$couiSpotLightEnabled$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSPersonalityRepository$couiSpotLightEnabled$1$listener$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this.f$0);
        return Unit.INSTANCE;
    }
}
