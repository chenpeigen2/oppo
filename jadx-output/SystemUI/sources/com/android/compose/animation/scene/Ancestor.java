package com.android.compose.animation.scene;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Ancestor {
    private final ContentKey inContent;
    private final SceneTransitionLayoutImpl layoutImpl;

    public Ancestor(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ContentKey contentKey) {
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.inContent = contentKey;
    }

    public final SceneTransitionLayoutImpl component1() {
        return this.layoutImpl;
    }

    public final ContentKey component2() {
        return this.inContent;
    }

    public final Ancestor copy(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ContentKey contentKey) {
        return new Ancestor(sceneTransitionLayoutImpl, contentKey);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ancestor)) {
            return false;
        }
        Ancestor ancestor = (Ancestor) obj;
        return Intrinsics.areEqual(this.layoutImpl, ancestor.layoutImpl) && Intrinsics.areEqual(this.inContent, ancestor.inContent);
    }

    public final ContentKey getInContent() {
        return this.inContent;
    }

    public final SceneTransitionLayoutImpl getLayoutImpl() {
        return this.layoutImpl;
    }

    public final int hashCode() {
        return this.inContent.hashCode() + (this.layoutImpl.hashCode() * 31);
    }

    public String toString() {
        return "Ancestor(layoutImpl=" + this.layoutImpl + ", inContent=" + this.inContent + ")";
    }
}
