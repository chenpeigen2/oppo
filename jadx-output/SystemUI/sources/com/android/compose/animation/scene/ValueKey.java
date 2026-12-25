package com.android.compose.animation.scene;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ValueKey extends Key {
    public /* synthetic */ ValueKey(String str) {
        this(str, new Object());
    }

    @Override // com.android.compose.animation.scene.Key
    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("ValueKey(debugName=", getDebugName(), ")");
    }

    public ValueKey(String str, Object obj) {
        super(str, obj);
    }
}
