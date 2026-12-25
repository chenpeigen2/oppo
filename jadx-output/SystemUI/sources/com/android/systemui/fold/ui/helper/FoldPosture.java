package com.android.systemui.fold.ui.helper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface FoldPosture {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Book implements FoldPosture {
        public static final Book INSTANCE = new Book();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Book);
        }

        public final int hashCode() {
            return 688174756;
        }

        public String toString() {
            return "Book";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Folded implements FoldPosture {
        public static final Folded INSTANCE = new Folded();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Folded);
        }

        public final int hashCode() {
            return 25400667;
        }

        public String toString() {
            return "Folded";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FullyUnfolded implements FoldPosture {
        public static final FullyUnfolded INSTANCE = new FullyUnfolded();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof FullyUnfolded);
        }

        public final int hashCode() {
            return -1876114232;
        }

        public String toString() {
            return "FullyUnfolded";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Tabletop implements FoldPosture {
        public static final Tabletop INSTANCE = new Tabletop();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Tabletop);
        }

        public final int hashCode() {
            return 1745711362;
        }

        public String toString() {
            return "Tabletop";
        }
    }
}
