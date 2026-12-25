package androidx.compose.ui.text;

import androidx.compose.ui.geometry.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TextInclusionStrategy {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final TextInclusionStrategy AnyOverlap;
        private static final TextInclusionStrategy ContainsAll;
        private static final TextInclusionStrategy ContainsCenter;

        static {
            final int i = 0;
            AnyOverlap = new TextInclusionStrategy() { // from class: androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0
                @Override // androidx.compose.ui.text.TextInclusionStrategy
                public final boolean isIncluded(Rect rect, Rect rect2) {
                    switch (i) {
                        case 0:
                            return rect.overlaps(rect2);
                        case 1:
                            return !rect2.isEmpty() && rect.getLeft() >= rect2.getLeft() && rect.getRight() <= rect2.getRight() && rect.getTop() >= rect2.getTop() && rect.getBottom() <= rect2.getBottom();
                        default:
                            return rect2.m2847containsk4lQ0M(rect.m2851getCenterF1C5BW0());
                    }
                }
            };
            final int i2 = 1;
            ContainsAll = new TextInclusionStrategy() { // from class: androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0
                @Override // androidx.compose.ui.text.TextInclusionStrategy
                public final boolean isIncluded(Rect rect, Rect rect2) {
                    switch (i2) {
                        case 0:
                            return rect.overlaps(rect2);
                        case 1:
                            return !rect2.isEmpty() && rect.getLeft() >= rect2.getLeft() && rect.getRight() <= rect2.getRight() && rect.getTop() >= rect2.getTop() && rect.getBottom() <= rect2.getBottom();
                        default:
                            return rect2.m2847containsk4lQ0M(rect.m2851getCenterF1C5BW0());
                    }
                }
            };
            final int i3 = 2;
            ContainsCenter = new TextInclusionStrategy() { // from class: androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0
                @Override // androidx.compose.ui.text.TextInclusionStrategy
                public final boolean isIncluded(Rect rect, Rect rect2) {
                    switch (i3) {
                        case 0:
                            return rect.overlaps(rect2);
                        case 1:
                            return !rect2.isEmpty() && rect.getLeft() >= rect2.getLeft() && rect.getRight() <= rect2.getRight() && rect.getTop() >= rect2.getTop() && rect.getBottom() <= rect2.getBottom();
                        default:
                            return rect2.m2847containsk4lQ0M(rect.m2851getCenterF1C5BW0());
                    }
                }
            };
        }

        public final TextInclusionStrategy getAnyOverlap() {
            return AnyOverlap;
        }

        public final TextInclusionStrategy getContainsAll() {
            return ContainsAll;
        }

        public final TextInclusionStrategy getContainsCenter() {
            return ContainsCenter;
        }
    }

    boolean isIncluded(Rect rect, Rect rect2);
}
