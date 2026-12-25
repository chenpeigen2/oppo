package androidx.window.embedding;

import android.graphics.Color;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class EmbeddingAnimationBackground {
    public static final Companion Companion = new Companion(0);
    public static final EmbeddingAnimationBackground DEFAULT = new DefaultBackground();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ColorBackground extends EmbeddingAnimationBackground {
        public int color;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof ColorBackground) && this.color == ((ColorBackground) obj).color;
        }

        public final int getColor() {
            return this.color;
        }

        public final int hashCode() {
            return Integer.hashCode(this.color);
        }

        public String toString() {
            return "ColorBackground{color:" + Integer.toHexString(this.color) + '}';
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DefaultBackground extends EmbeddingAnimationBackground {
        public DefaultBackground() {
            super(0);
        }

        public final int hashCode() {
            return toString().hashCode();
        }

        public String toString() {
            return "DefaultBackground";
        }
    }

    public /* synthetic */ EmbeddingAnimationBackground(int i) {
        this();
    }

    public static final ColorBackground createColorBackground(int i) {
        return Companion.createColorBackground(i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final EmbeddingAnimationBackground buildFromValue$window(int i) {
            return Color.alpha(i) != 255 ? EmbeddingAnimationBackground.DEFAULT : createColorBackground(i);
        }

        public final ColorBackground createColorBackground(int i) {
            ColorBackground colorBackground = new ColorBackground(0);
            colorBackground.color = i;
            if (Color.alpha(i) == 255) {
                VarHandle.storeStoreFence();
                return colorBackground;
            }
            Path$$ExternalSyntheticBUOutline0.m("Background color must be opaque");
            return null;
        }

        private Companion() {
        }
    }

    private EmbeddingAnimationBackground() {
    }
}
