package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class f extends Lambda implements Function0 {
    public final /* synthetic */ BatteryCircularProgressLayout a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(BatteryCircularProgressLayout batteryCircularProgressLayout) {
        super(0);
        this.a = batteryCircularProgressLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.c.setProgress(0);
        this.a.c.setVisibility(8);
        this.a.c.setAlpha(1.0f);
        return Unit.INSTANCE;
    }
}
