package androidx.core.view;

import android.graphics.Path;
import android.graphics.Rect;
import android.view.DisplayCutout;
import androidx.core.graphics.Insets;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DisplayCutoutCompat {
    public DisplayCutout mDisplayCutout;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DisplayCutoutCompat.class != obj.getClass()) {
            return false;
        }
        return this.mDisplayCutout.equals(((DisplayCutoutCompat) obj).mDisplayCutout);
    }

    public List<Rect> getBoundingRects() {
        return this.mDisplayCutout.getBoundingRects();
    }

    public Path getCutoutPath() {
        return this.mDisplayCutout.getCutoutPath();
    }

    public int getSafeInsetBottom() {
        return this.mDisplayCutout.getSafeInsetBottom();
    }

    public int getSafeInsetLeft() {
        return this.mDisplayCutout.getSafeInsetLeft();
    }

    public int getSafeInsetRight() {
        return this.mDisplayCutout.getSafeInsetRight();
    }

    public int getSafeInsetTop() {
        return this.mDisplayCutout.getSafeInsetTop();
    }

    public Insets getWaterfallInsets() {
        return Insets.toCompatInsets(this.mDisplayCutout.getWaterfallInsets());
    }

    public final int hashCode() {
        return this.mDisplayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.mDisplayCutout + "}";
    }
}
