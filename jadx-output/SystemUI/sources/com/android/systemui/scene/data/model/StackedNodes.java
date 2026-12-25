package com.android.systemui.scene.data.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.SceneKey;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StackedNodes implements SceneStack {
    private final SceneKey head;
    private final SceneStack tail;

    public StackedNodes(SceneKey sceneKey, SceneStack sceneStack) {
        this.head = sceneKey;
        this.tail = sceneStack;
    }

    public final SceneKey component1() {
        return this.head;
    }

    public final SceneStack component2() {
        return this.tail;
    }

    public final StackedNodes copy(SceneKey sceneKey, SceneStack sceneStack) {
        return new StackedNodes(sceneKey, sceneStack);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StackedNodes)) {
            return false;
        }
        StackedNodes stackedNodes = (StackedNodes) obj;
        return Intrinsics.areEqual(this.head, stackedNodes.head) && Intrinsics.areEqual(this.tail, stackedNodes.tail);
    }

    public final SceneKey getHead() {
        return this.head;
    }

    public final SceneStack getTail() {
        return this.tail;
    }

    public final int hashCode() {
        return this.tail.hashCode() + (this.head.hashCode() * 31);
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("SceneStack([", CollectionsKt___CollectionsKt.joinToString$default(SceneStackKt.asIterable(this), null, null, null, new SceneStackKt$$ExternalSyntheticLambda0(), 31), "])");
    }
}
