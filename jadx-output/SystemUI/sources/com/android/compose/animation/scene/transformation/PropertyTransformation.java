package com.android.compose.animation.scene.transformation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PropertyTransformation extends Transformation {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Property {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Alpha extends Property {
            public static final Alpha INSTANCE = new Alpha();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Alpha);
            }

            public final int hashCode() {
                return -907944060;
            }

            public String toString() {
                return "Alpha";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Offset extends Property {
            public static final Offset INSTANCE = new Offset();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Offset);
            }

            public final int hashCode() {
                return -1981482195;
            }

            public String toString() {
                return "Offset";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Scale extends Property {
            public static final Scale INSTANCE = new Scale();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Scale);
            }

            public final int hashCode() {
                return -891603088;
            }

            public String toString() {
                return "Scale";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Size extends Property {
            public static final Size INSTANCE = new Size();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Size);
            }

            public final int hashCode() {
                return -1968417509;
            }

            public String toString() {
                return "Size";
            }
        }
    }

    Property getProperty();
}
