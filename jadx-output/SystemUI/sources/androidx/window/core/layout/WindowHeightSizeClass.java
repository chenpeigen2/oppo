package androidx.window.core.layout;

import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import kotlin.Deprecated;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated
/* loaded from: classes5.dex */
public final class WindowHeightSizeClass {
    public final int rawValue;
    public static final Companion Companion = new Companion(0);
    public static final WindowHeightSizeClass COMPACT = new WindowHeightSizeClass(0);
    public static final WindowHeightSizeClass MEDIUM = new WindowHeightSizeClass(1);
    public static final WindowHeightSizeClass EXPANDED = new WindowHeightSizeClass(2);

    public WindowHeightSizeClass(int i) {
        this.rawValue = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && WindowHeightSizeClass.class == obj.getClass() && this.rawValue == ((WindowHeightSizeClass) obj).rawValue;
    }

    public final int hashCode() {
        return this.rawValue;
    }

    public String toString() {
        return "WindowHeightSizeClass: ".concat(equals(COMPACT) ? "COMPACT" : equals(MEDIUM) ? "MEDIUM" : equals(EXPANDED) ? "EXPANDED" : "UNKNOWN");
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
        public final WindowHeightSizeClass compute$window_core(float f) {
            if (f >= 0.0f) {
                return f < 480.0f ? WindowHeightSizeClass.COMPACT : f < 900.0f ? WindowHeightSizeClass.MEDIUM : WindowHeightSizeClass.EXPANDED;
            }
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Protection$$ExternalSyntheticOutline0.m(f, "Height must be positive, received "));
            return null;
        }

        private Companion() {
        }
    }
}
