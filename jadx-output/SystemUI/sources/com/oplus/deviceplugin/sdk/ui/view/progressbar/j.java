package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import android.content.res.Resources;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class j extends Lambda implements Function0 {
    public final /* synthetic */ BatteryCircularProgressLayout a;
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(BatteryCircularProgressLayout batteryCircularProgressLayout, int i) {
        super(0);
        this.a = batteryCircularProgressLayout;
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        this.a.c.setVisibility(0);
        this.a.c.setAlpha(1.0f);
        this.a.setProgressBarColor(this.b);
        this.a.c.setProgress(this.b);
        return Unit.INSTANCE;
    }
}
