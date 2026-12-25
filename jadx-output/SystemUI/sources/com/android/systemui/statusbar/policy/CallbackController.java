package com.android.systemui.statusbar.policy;

import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CallbackController {
    void addCallback(Object obj);

    default Object observe(Lifecycle lifecycle, Object obj) {
        CallbackController$$ExternalSyntheticLambda0 callbackController$$ExternalSyntheticLambda0 = new CallbackController$$ExternalSyntheticLambda0();
        callbackController$$ExternalSyntheticLambda0.f$0 = this;
        callbackController$$ExternalSyntheticLambda0.f$1 = obj;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(callbackController$$ExternalSyntheticLambda0);
        return obj;
    }

    void removeCallback(Object obj);
}
