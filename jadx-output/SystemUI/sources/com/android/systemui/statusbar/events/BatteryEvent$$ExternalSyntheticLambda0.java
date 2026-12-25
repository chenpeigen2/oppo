package com.android.systemui.statusbar.events;

import android.content.Context;
import com.android.systemui.statusbar.events.ui.view.BatteryStatusEventComposeChip;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BatteryEvent$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BatteryEvent f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new BatteryStatusEventComposeChip(this.f$0.batteryLevel, (Context) obj, null);
    }
}
