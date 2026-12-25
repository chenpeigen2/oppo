package com.android.compose.animation.scene;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Key {
    private final String debugName;
    private final Object identity;

    public Key(String str, Object obj) {
        this.debugName = str;
        this.identity = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Object obj2 = this.identity;
        Key key = obj instanceof Key ? (Key) obj : null;
        return Intrinsics.areEqual(obj2, key != null ? key.identity : null);
    }

    public final String getDebugName() {
        return this.debugName;
    }

    public final Object getIdentity() {
        return this.identity;
    }

    public final int hashCode() {
        return this.identity.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("Key(debugName=", this.debugName, ")");
    }
}
