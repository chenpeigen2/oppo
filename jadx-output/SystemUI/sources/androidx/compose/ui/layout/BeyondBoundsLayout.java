package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface BeyondBoundsLayout {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BeyondBoundsScope {
        boolean getHasMoreContent();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class LayoutDirection {
        public static final Companion Companion = new Companion();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getAbove-hoxUOeE, reason: not valid java name */
            public final int m3817getAbovehoxUOeE() {
                return 5;
            }

            /* renamed from: getAfter-hoxUOeE, reason: not valid java name */
            public final int m3818getAfterhoxUOeE() {
                return 2;
            }

            /* renamed from: getBefore-hoxUOeE, reason: not valid java name */
            public final int m3819getBeforehoxUOeE() {
                return 1;
            }

            /* renamed from: getBelow-hoxUOeE, reason: not valid java name */
            public final int m3820getBelowhoxUOeE() {
                return 6;
            }

            /* renamed from: getLeft-hoxUOeE, reason: not valid java name */
            public final int m3821getLefthoxUOeE() {
                return 3;
            }

            /* renamed from: getRight-hoxUOeE, reason: not valid java name */
            public final int m3822getRighthoxUOeE() {
                return 4;
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m3816toStringimpl(int i) {
            return i == 1 ? "Before" : i == 2 ? "After" : i == 3 ? "Left" : i == 4 ? "Right" : i == 5 ? "Above" : i == 6 ? "Below" : "invalid LayoutDirection";
        }
    }

    /* renamed from: layout-o7g1Pn8 */
    <T> T mo573layouto7g1Pn8(int i, Function1 function1);
}
