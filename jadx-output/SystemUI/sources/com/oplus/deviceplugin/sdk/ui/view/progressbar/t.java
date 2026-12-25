package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class t extends Lambda implements Function1 {
    public final /* synthetic */ BatteryCircularProgressLayout a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(BatteryCircularProgressLayout batteryCircularProgressLayout) {
        super(1);
        this.a = batteryCircularProgressLayout;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        this.a.e.setScaleX(fFloatValue);
        this.a.e.setScaleY(fFloatValue);
        return Unit.INSTANCE;
    }
}
