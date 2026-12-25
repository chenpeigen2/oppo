package com.android.compose.animation.scene;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MovableElementKey extends ElementKey {
    private final StaticElementContentPicker contentPicker;

    public MovableElementKey(String str, StaticElementContentPicker staticElementContentPicker, Object obj) {
        super(str, obj, staticElementContentPicker, false, 8, null);
        this.contentPicker = staticElementContentPicker;
    }

    @Override // com.android.compose.animation.scene.ElementKey, com.android.compose.animation.scene.Key
    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("MovableElementKey(debugName=", getDebugName(), ")");
    }

    @Override // com.android.compose.animation.scene.ElementKey
    public StaticElementContentPicker getContentPicker() {
        return this.contentPicker;
    }

    public /* synthetic */ MovableElementKey(String str, StaticElementContentPicker staticElementContentPicker, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, staticElementContentPicker, (i & 4) != 0 ? new Object() : obj);
    }

    public /* synthetic */ MovableElementKey(String str, Set set, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (Set<? extends ContentKey>) set, (i & 4) != 0 ? new Object() : obj);
    }

    public MovableElementKey(String str, Set<? extends ContentKey> set, Object obj) {
        this(str, new MovableElementContentPicker(set), obj);
    }
}
