package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import android.view.View;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class C extends Lambda implements Function0 {
    public final /* synthetic */ E a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(E e) {
        super(0);
        this.a = e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PluginLog.INSTANCE.i("SingleBatteryHorizontalProgressLayout", "playTypeIconShowAnimation start");
        this.a.setVisibility(0);
        View view = this.a.g;
        if (view != null) {
            view.setVisibility(0);
        }
        this.a.d.setVisibility(0);
        return Unit.INSTANCE;
    }
}
