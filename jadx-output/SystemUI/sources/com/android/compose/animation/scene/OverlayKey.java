package com.android.compose.animation.scene;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OverlayKey extends ContentKey {
    private final String testTag;

    public OverlayKey(String str, Object obj) {
        super(str, obj);
        this.testTag = FileProvider$$ExternalSyntheticOutline0.m("overlay:", str);
    }

    @Override // com.android.compose.animation.scene.ContentKey
    public String getTestTag() {
        return this.testTag;
    }

    @Override // com.android.compose.animation.scene.Key
    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("OverlayKey(debugName=", getDebugName(), ")");
    }

    public /* synthetic */ OverlayKey(String str) {
        this(str, new Object());
    }
}
