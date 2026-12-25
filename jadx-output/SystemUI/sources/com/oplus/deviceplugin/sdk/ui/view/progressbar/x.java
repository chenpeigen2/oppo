package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import android.view.View;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class x extends Lambda implements Function0 {
    public final /* synthetic */ E a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(E e) {
        super(0);
        this.a = e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PluginLog.INSTANCE.i("SingleBatteryHorizontalProgressLayout", "playLayoutHideAnimation end");
        this.a.setVisibility(8);
        View view = this.a.g;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        this.a.d.setAlpha(0.0f);
        this.a.f.setAlpha(0.0f);
        this.a.d.setText("");
        this.a.j = com.oplus.deviceplugin.sdk.ui.view.battery.a.e;
        return Unit.INSTANCE;
    }
}
