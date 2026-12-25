package androidx.window.embedding;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.window.RequiresWindowSdkExtension;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddingAnimationParams {
    private final EmbeddingAnimationBackground animationBackground;
    private final AnimationSpec changeAnimation;
    private final AnimationSpec closeAnimation;
    private final AnimationSpec openAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private EmbeddingAnimationBackground animationBackground = EmbeddingAnimationBackground.DEFAULT;
        private AnimationSpec changeAnimation;
        private AnimationSpec closeAnimation;
        private AnimationSpec openAnimation;

        public Builder() {
            AnimationSpec animationSpec = AnimationSpec.DEFAULT;
            this.openAnimation = animationSpec;
            this.closeAnimation = animationSpec;
            this.changeAnimation = animationSpec;
        }

        public final EmbeddingAnimationParams build() {
            return new EmbeddingAnimationParams(this.animationBackground, this.openAnimation, this.closeAnimation, this.changeAnimation);
        }

        @RequiresWindowSdkExtension
        public final Builder setAnimationBackground(EmbeddingAnimationBackground embeddingAnimationBackground) {
            this.animationBackground = embeddingAnimationBackground;
            return this;
        }

        @RequiresWindowSdkExtension
        public final Builder setChangeAnimation(AnimationSpec animationSpec) {
            this.changeAnimation = animationSpec;
            return this;
        }

        @RequiresWindowSdkExtension
        public final Builder setCloseAnimation(AnimationSpec animationSpec) {
            this.closeAnimation = animationSpec;
            return this;
        }

        @RequiresWindowSdkExtension
        public final Builder setOpenAnimation(AnimationSpec animationSpec) {
            this.openAnimation = animationSpec;
            return this;
        }
    }

    public EmbeddingAnimationParams(EmbeddingAnimationBackground embeddingAnimationBackground, AnimationSpec animationSpec, AnimationSpec animationSpec2, AnimationSpec animationSpec3) {
        this.animationBackground = embeddingAnimationBackground;
        this.openAnimation = animationSpec;
        this.closeAnimation = animationSpec2;
        this.changeAnimation = animationSpec3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddingAnimationParams)) {
            return false;
        }
        EmbeddingAnimationParams embeddingAnimationParams = (EmbeddingAnimationParams) obj;
        return Intrinsics.areEqual(this.animationBackground, embeddingAnimationParams.animationBackground) && Intrinsics.areEqual(this.openAnimation, embeddingAnimationParams.openAnimation) && Intrinsics.areEqual(this.closeAnimation, embeddingAnimationParams.closeAnimation) && Intrinsics.areEqual(this.changeAnimation, embeddingAnimationParams.changeAnimation);
    }

    public final EmbeddingAnimationBackground getAnimationBackground() {
        return this.animationBackground;
    }

    public final AnimationSpec getChangeAnimation() {
        return this.changeAnimation;
    }

    public final AnimationSpec getCloseAnimation() {
        return this.closeAnimation;
    }

    public final AnimationSpec getOpenAnimation() {
        return this.openAnimation;
    }

    public final int hashCode() {
        return this.changeAnimation.hashCode() + ((this.closeAnimation.hashCode() + ((this.openAnimation.hashCode() + (this.animationBackground.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "EmbeddingAnimationParams:{animationBackground=" + this.animationBackground + ", openAnimation=" + this.openAnimation + ", closeAnimation=" + this.closeAnimation + ", changeAnimation=" + this.changeAnimation + " }";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationSpec {
        public static final Companion Companion = new Companion(0);
        public static final AnimationSpec DEFAULT = new AnimationSpec(0);
        public static final AnimationSpec JUMP_CUT = new AnimationSpec(1);
        public final int value;

        public AnimationSpec(int i) {
            this.value = i;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof AnimationSpec) {
                return this.value == ((AnimationSpec) obj).value;
            }
            return false;
        }

        public final int getValue$window() {
            return this.value;
        }

        public final int hashCode() {
            return this.value * 31;
        }

        public String toString() {
            int i = this.value;
            return i != 0 ? i != 1 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown value: ") : "JUMP_CUT" : "DEFAULT";
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            public final AnimationSpec getAnimationSpecFromValue$window(int i) {
                AnimationSpec animationSpec = AnimationSpec.DEFAULT;
                if (i == animationSpec.getValue$window()) {
                    return animationSpec;
                }
                AnimationSpec animationSpec2 = AnimationSpec.JUMP_CUT;
                if (i == animationSpec2.getValue$window()) {
                    return animationSpec2;
                }
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Undefined value:"));
                return null;
            }

            private Companion() {
            }
        }
    }
}
