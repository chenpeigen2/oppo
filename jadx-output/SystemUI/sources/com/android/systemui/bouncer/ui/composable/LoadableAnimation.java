package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface LoadableAnimation {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Loaded implements LoadableAnimation {
        private final AnimatedImageVector animation;

        public Loaded(AnimatedImageVector animatedImageVector) {
            this.animation = animatedImageVector;
        }

        public final AnimatedImageVector component1() {
            return this.animation;
        }

        public final Loaded copy(AnimatedImageVector animatedImageVector) {
            return new Loaded(animatedImageVector);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Loaded) && Intrinsics.areEqual(this.animation, ((Loaded) obj).animation);
        }

        public final AnimatedImageVector getAnimation() {
            return this.animation;
        }

        public final int hashCode() {
            return this.animation.hashCode();
        }

        public String toString() {
            return "Loaded(animation=" + this.animation + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotLoaded implements LoadableAnimation {
        public static final NotLoaded INSTANCE = new NotLoaded();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NotLoaded);
        }

        public final int hashCode() {
            return 1783815844;
        }

        public String toString() {
            return "NotLoaded";
        }
    }
}
