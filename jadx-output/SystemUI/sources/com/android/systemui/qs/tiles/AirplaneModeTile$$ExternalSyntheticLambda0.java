package com.android.systemui.qs.tiles;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AirplaneModeTile$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AirplaneModeTile f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AirplaneModeTile airplaneModeTile = this.f$0;
        boolean z = this.f$1;
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        airplaneModeTile.setEnabled(!z);
        return null;
    }
}
