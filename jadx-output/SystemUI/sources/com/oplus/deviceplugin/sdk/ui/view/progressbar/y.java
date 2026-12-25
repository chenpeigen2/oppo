package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class y extends Lambda implements Function1 {
    public final /* synthetic */ E a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(E e) {
        super(1);
        this.a = e;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        View view = this.a.g;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        this.a.c.setAlpha(fFloatValue);
        this.a.d.setAlpha(fFloatValue);
        this.a.f.setAlpha(fFloatValue);
        return Unit.INSTANCE;
    }
}
