package com.oplus.flashback.monitor;

import com.oplus.flashback.model.data.FlashViewsImpl;
import java.util.function.Consumer;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MonitorManager$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ MonitorManager f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws JSONException {
        this.f$0.sendViewEvent((FlashViewsImpl) obj, this.f$1);
    }
}
