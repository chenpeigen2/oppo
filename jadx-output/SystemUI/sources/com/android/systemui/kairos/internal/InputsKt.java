package com.android.systemui.kairos.internal;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class InputsKt {
    public static final <A> EventsImpl activated(InputNode inputNode) {
        InputsKt$activated$$inlined$EventsImplCheap$1 inputsKt$activated$$inlined$EventsImplCheap$1 = new InputsKt$activated$$inlined$EventsImplCheap$1();
        inputsKt$activated$$inlined$EventsImplCheap$1.$this_activated$inlined = inputNode;
        VarHandle.storeStoreFence();
        return inputsKt$activated$$inlined$EventsImplCheap$1;
    }
}
