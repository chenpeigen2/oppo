package com.oplus.deviceplugin.sdk.data;

import android.os.Bundle;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Deferred;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class d extends Lambda implements Function1 {
    public final /* synthetic */ i a;
    public final /* synthetic */ PanelDevice b;
    public final /* synthetic */ Deferred c;
    public final /* synthetic */ com.oplus.deviceplugin.sdk.port.d d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, PanelDevice panelDevice, Deferred deferred, com.oplus.deviceplugin.sdk.ui.view.a aVar) {
        super(1);
        this.a = iVar;
        this.b = panelDevice;
        this.c = deferred;
        this.d = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (((Throwable) obj) == null) {
            this.a.a(this.b, (Bundle) this.c.getCompleted(), (com.oplus.deviceplugin.sdk.ui.view.a) this.d);
        }
        return Unit.INSTANCE;
    }
}
