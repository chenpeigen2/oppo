package com.oplus.systemui.statusbar.pipeline.mobile.data.ims;

import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ImsListenerProxy$init$1$listener$2 implements BiConsumer {
    public /* synthetic */ ImsListenerProxy this$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ImsListenerProxy.access$imsConnectorUnavailableCallback(this.this$0, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
    }
}
