package androidx.compose.ui.input.nestedscroll;

import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NestedScrollSource {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @Deprecated
        /* renamed from: getDrag-WNlRxjI$annotations, reason: not valid java name */
        public static /* synthetic */ void m3721getDragWNlRxjI$annotations() {
        }

        @Deprecated
        /* renamed from: getFling-WNlRxjI$annotations, reason: not valid java name */
        public static /* synthetic */ void m3722getFlingWNlRxjI$annotations() {
        }

        @Deprecated
        /* renamed from: getRelocate-WNlRxjI$annotations, reason: not valid java name */
        public static /* synthetic */ void m3723getRelocateWNlRxjI$annotations() {
        }

        @Deprecated
        /* renamed from: getWheel-WNlRxjI$annotations, reason: not valid java name */
        public static /* synthetic */ void m3724getWheelWNlRxjI$annotations() {
        }

        /* renamed from: getDrag-WNlRxjI, reason: not valid java name */
        public final int m3725getDragWNlRxjI() {
            return 1;
        }

        /* renamed from: getFling-WNlRxjI, reason: not valid java name */
        public final int m3726getFlingWNlRxjI() {
            return 2;
        }

        /* renamed from: getRelocate-WNlRxjI, reason: not valid java name */
        public final int m3727getRelocateWNlRxjI() {
            return 3;
        }

        /* renamed from: getSideEffect-WNlRxjI, reason: not valid java name */
        public final int m3728getSideEffectWNlRxjI() {
            return 2;
        }

        /* renamed from: getUserInput-WNlRxjI, reason: not valid java name */
        public final int m3729getUserInputWNlRxjI() {
            return 1;
        }

        /* renamed from: getWheel-WNlRxjI, reason: not valid java name */
        public final int m3730getWheelWNlRxjI() {
            return 1;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3720toStringimpl(int i) {
        return i == 1 ? "UserInput" : i == 2 ? "SideEffect" : i == 3 ? "Relocate" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof NestedScrollSource) && this.value == ((NestedScrollSource) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m3720toStringimpl(this.value);
    }
}
