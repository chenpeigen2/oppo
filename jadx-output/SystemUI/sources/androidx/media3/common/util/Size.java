package androidx.media3.common.util;

import com.google.common.base.Preconditions;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Size {
    public static final Size UNKNOWN = new Size(-1, -1);
    public final int height;
    public final int width;

    static {
        new Size(0, 0);
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public Size(int i, int i2) {
        Preconditions.checkArgument((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.width = i;
        this.height = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            if (this.width == size.width && this.height == size.height) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i = this.width;
        int i2 = i << 16;
        return this.height ^ ((i >>> 16) | i2);
    }

    public final String toString() {
        return this.width + SurfaceAnimValueHolder.PROPERTY_X + this.height;
    }
}
