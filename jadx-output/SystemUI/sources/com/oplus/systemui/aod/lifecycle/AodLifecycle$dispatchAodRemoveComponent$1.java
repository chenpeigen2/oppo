package com.oplus.systemui.aod.lifecycle;

import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplus.systemui.aod.lifecycle.AodLifecycle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AodLifecycle$dispatchAodRemoveComponent$1 implements Consumer {
    public static final AodLifecycle$dispatchAodRemoveComponent$1 INSTANCE = new AodLifecycle$dispatchAodRemoveComponent$1();

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((BaseAodController) ((AodLifecycle.Observer) obj)).onAodRemoveComponent();
    }
}
