package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.oplus.deviceplugin.sdk.ui.view.progressbar.c, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C1946c extends Lambda implements Function1 {
    public final /* synthetic */ BatteryCircularProgressLayout a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1946c(BatteryCircularProgressLayout batteryCircularProgressLayout) {
        super(1);
        this.a = batteryCircularProgressLayout;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        this.a.f.setScaleY(fFloatValue);
        this.a.f.setScaleX(fFloatValue);
        return Unit.INSTANCE;
    }
}
