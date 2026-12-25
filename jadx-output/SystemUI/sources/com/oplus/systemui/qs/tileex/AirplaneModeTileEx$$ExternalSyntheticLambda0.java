package com.oplus.systemui.qs.tileex;

import android.os.customize.OplusCustomizeRestrictionManager;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AirplaneModeTileEx$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AirplaneModeTileEx f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AirplaneModeTileEx airplaneModeTileEx = this.f$0;
        int i = AirplaneModeTileEx.$r8$clinit;
        return OplusCustomizeRestrictionManager.getInstance(airplaneModeTileEx.getContext());
    }
}
