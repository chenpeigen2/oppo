package com.oplus.systemui.opthreekey.observer;

import com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ThreeKeyStateListener$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ThreeKeyStateListener.InternalHandler f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ThreeKeyStateListener.InternalHandler internalHandler = this.f$0;
        Boolean bool = (Boolean) obj;
        bool.getClass();
        ThreeKeyStateListener.this.mIsStealthModeOn.set(bool);
    }
}
