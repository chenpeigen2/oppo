package com.android.systemui.qs.ui.composable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ShadeBodyState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Default implements ShadeBodyState {
        public static final Default INSTANCE = new Default();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Default);
        }

        public final int hashCode() {
            return -1979391575;
        }

        public String toString() {
            return "Default";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Editing implements ShadeBodyState {
        public static final Editing INSTANCE = new Editing();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Editing);
        }

        public final int hashCode() {
            return -1117191936;
        }

        public String toString() {
            return "Editing";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileDetails implements ShadeBodyState {
        public static final TileDetails INSTANCE = new TileDetails();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TileDetails);
        }

        public final int hashCode() {
            return 1622445852;
        }

        public String toString() {
            return "TileDetails";
        }
    }
}
