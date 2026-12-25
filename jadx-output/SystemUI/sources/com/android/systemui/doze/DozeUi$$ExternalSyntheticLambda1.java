package com.android.systemui.doze;

import com.android.app.tracing.TraceUtils;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.phone.DozeServiceHost$$ExternalSyntheticLambda3;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeUi$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ DozeHost f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DozeServiceHost dozeServiceHost = (DozeServiceHost) this.f$0;
        dozeServiceHost.getClass();
        DozeServiceHost$$ExternalSyntheticLambda3 dozeServiceHost$$ExternalSyntheticLambda3 = new DozeServiceHost$$ExternalSyntheticLambda3();
        dozeServiceHost$$ExternalSyntheticLambda3.f$0 = dozeServiceHost;
        VarHandle.storeStoreFence();
        TraceUtils.trace("DozeServiceHost#dozeTimeTick", dozeServiceHost$$ExternalSyntheticLambda3);
    }
}
