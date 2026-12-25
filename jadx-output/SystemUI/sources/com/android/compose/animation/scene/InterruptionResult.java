package com.android.compose.animation.scene;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InterruptionResult {
    private final SceneKey animateFrom;
    public final boolean chain;

    public InterruptionResult(SceneKey sceneKey, boolean z) {
        this.animateFrom = sceneKey;
        this.chain = z;
    }

    public final SceneKey getAnimateFrom() {
        return this.animateFrom;
    }

    public final boolean getChain() {
        return this.chain;
    }
}
