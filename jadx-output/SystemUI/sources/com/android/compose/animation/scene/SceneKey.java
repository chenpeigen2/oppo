package com.android.compose.animation.scene;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SceneKey extends ContentKey {
    private final ElementKey rootElementKey;
    private final String testTag;

    public SceneKey(String str, Object obj) {
        super(str, obj);
        this.testTag = FileProvider$$ExternalSyntheticOutline0.m("scene:", str);
        this.rootElementKey = new ElementKey(str, obj, null, false, 12, null);
    }

    public final ElementKey getRootElementKey() {
        return this.rootElementKey;
    }

    @Override // com.android.compose.animation.scene.ContentKey
    public String getTestTag() {
        return this.testTag;
    }

    @Override // com.android.compose.animation.scene.Key
    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("SceneKey(debugName=", getDebugName(), ")");
    }

    public /* synthetic */ SceneKey(String str) {
        this(str, new Object());
    }
}
