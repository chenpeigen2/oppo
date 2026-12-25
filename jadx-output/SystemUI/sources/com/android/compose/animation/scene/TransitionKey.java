package com.android.compose.animation.scene;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransitionKey extends Key {
    public static final Companion Companion = new Companion();
    private static final TransitionKey PredictiveBack = new TransitionKey("PredictiveBack");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TransitionKey getPredictiveBack() {
            return TransitionKey.PredictiveBack;
        }
    }

    public /* synthetic */ TransitionKey(String str) {
        this(str, new Object());
    }

    @Override // com.android.compose.animation.scene.Key
    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("TransitionKey(debugName=", getDebugName(), ")");
    }

    public TransitionKey(String str, Object obj) {
        super(str, obj);
    }
}
