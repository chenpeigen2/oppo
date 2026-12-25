package com.android.compose.animation.scene.transformation;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.compose.animation.scene.transformation.Transformation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedElementTransformation implements Transformation {
    private final ContentKey elevateInContent;
    public final boolean enabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements Transformation.Factory {
        private final ContentKey elevateInContent;
        public final boolean enabled;
        private final ElementMatcher matcher;

        public Factory(ElementMatcher elementMatcher, boolean z, ContentKey contentKey) {
            this.matcher = elementMatcher;
            this.enabled = z;
            this.elevateInContent = contentKey;
        }

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public Transformation create() {
            return new SharedElementTransformation(this.enabled, this.elevateInContent);
        }

        public final ContentKey getElevateInContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            return this.elevateInContent;
        }

        public final boolean getEnabled$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            return this.enabled;
        }

        public final ElementMatcher getMatcher$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            return this.matcher;
        }
    }

    public SharedElementTransformation(boolean z, ContentKey contentKey) {
        this.enabled = z;
        this.elevateInContent = contentKey;
    }

    public final ContentKey component2$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.elevateInContent;
    }

    public final SharedElementTransformation copy(boolean z, ContentKey contentKey) {
        return new SharedElementTransformation(z, contentKey);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedElementTransformation)) {
            return false;
        }
        SharedElementTransformation sharedElementTransformation = (SharedElementTransformation) obj;
        return this.enabled == sharedElementTransformation.enabled && Intrinsics.areEqual(this.elevateInContent, sharedElementTransformation.elevateInContent);
    }

    public final ContentKey getElevateInContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.elevateInContent;
    }

    public final boolean getEnabled$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.enabled;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        ContentKey contentKey = this.elevateInContent;
        return iHashCode + (contentKey == null ? 0 : contentKey.hashCode());
    }

    public String toString() {
        return "SharedElementTransformation(enabled=" + this.enabled + ", elevateInContent=" + this.elevateInContent + ")";
    }
}
