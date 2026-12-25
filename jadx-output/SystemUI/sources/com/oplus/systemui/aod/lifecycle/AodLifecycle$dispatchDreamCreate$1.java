package com.oplus.systemui.aod.lifecycle;

import com.oplus.systemui.aod.lifecycle.AodLifecycle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodLifecycle$dispatchDreamCreate$1 implements Consumer {
    public static final AodLifecycle$dispatchDreamCreate$1 INSTANCE = new AodLifecycle$dispatchDreamCreate$1();

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((AodLifecycle.Observer) obj).onDreamingCreated();
    }
}
