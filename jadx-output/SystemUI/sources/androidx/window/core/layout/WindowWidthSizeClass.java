package androidx.window.core.layout;

import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import kotlin.Deprecated;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated
/* loaded from: classes5.dex */
public final class WindowWidthSizeClass {
    public final int rawValue;
    public static final Companion Companion = new Companion(0);
    public static final WindowWidthSizeClass COMPACT = new WindowWidthSizeClass(0);
    public static final WindowWidthSizeClass MEDIUM = new WindowWidthSizeClass(1);
    public static final WindowWidthSizeClass EXPANDED = new WindowWidthSizeClass(2);

    public WindowWidthSizeClass(int i) {
        this.rawValue = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && WindowWidthSizeClass.class == obj.getClass() && this.rawValue == ((WindowWidthSizeClass) obj).rawValue;
    }

    public final int hashCode() {
        return this.rawValue;
    }

    public String toString() {
        return "WindowWidthSizeClass: ".concat(equals(COMPACT) ? "COMPACT" : equals(MEDIUM) ? "MEDIUM" : equals(EXPANDED) ? "EXPANDED" : "UNKNOWN");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @Deprecated
        public static /* synthetic */ void getCOMPACT$annotations() {
        }

        @Deprecated
        public static /* synthetic */ void getEXPANDED$annotations() {
        }

        @Deprecated
        public static /* synthetic */ void getMEDIUM$annotations() {
        }

        @Deprecated
        public final WindowWidthSizeClass compute$window_core(float f) {
            if (f >= 0.0f) {
                return f < 600.0f ? WindowWidthSizeClass.COMPACT : f < 840.0f ? WindowWidthSizeClass.MEDIUM : WindowWidthSizeClass.EXPANDED;
            }
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Protection$$ExternalSyntheticOutline0.m(f, "Width must be positive, received "));
            return null;
        }

        private Companion() {
        }
    }
}
