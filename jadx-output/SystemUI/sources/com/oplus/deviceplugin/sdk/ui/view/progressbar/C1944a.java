package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.oplus.deviceplugin.sdk.ui.view.progressbar.a, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C1944a extends Lambda implements Function0 {
    public final /* synthetic */ BatteryCircularProgressLayout a;
    public final /* synthetic */ Drawable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1944a(BatteryCircularProgressLayout batteryCircularProgressLayout, Drawable drawable) {
        super(0);
        this.a = batteryCircularProgressLayout;
        this.b = drawable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.f.setImageDrawable(this.b);
        return Unit.INSTANCE;
    }
}
