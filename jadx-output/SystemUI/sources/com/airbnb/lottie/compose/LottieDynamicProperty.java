package com.airbnb.lottie.compose;

import com.airbnb.lottie.model.KeyPath;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LottieDynamicProperty {
    private final Function1 callback;
    private final KeyPath keyPath;
    public final Object property;

    public LottieDynamicProperty(Object obj, KeyPath keyPath, Object obj2) {
        LottieDynamicProperty$$ExternalSyntheticLambda0 lottieDynamicProperty$$ExternalSyntheticLambda0 = new LottieDynamicProperty$$ExternalSyntheticLambda0();
        lottieDynamicProperty$$ExternalSyntheticLambda0.f$0 = obj2;
        VarHandle.storeStoreFence();
        this(obj, keyPath, (Function1) lottieDynamicProperty$$ExternalSyntheticLambda0);
    }

    public final Function1 getCallback$external__lottie__android_common__lottie_compose() {
        return this.callback;
    }

    public final KeyPath getKeyPath$external__lottie__android_common__lottie_compose() {
        return this.keyPath;
    }

    public final Object getProperty$external__lottie__android_common__lottie_compose() {
        return this.property;
    }

    public LottieDynamicProperty(Object obj, KeyPath keyPath, Function1 function1) {
        this.property = obj;
        this.keyPath = keyPath;
        this.callback = function1;
    }
}
