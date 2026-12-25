package androidx.compose.ui.input.indirect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class IndirectPointerEventType {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getMove-4ZHQPSE, reason: not valid java name */
        public final int m3392getMove4ZHQPSE() {
            return 3;
        }

        /* renamed from: getPress-4ZHQPSE, reason: not valid java name */
        public final int m3393getPress4ZHQPSE() {
            return 1;
        }

        /* renamed from: getRelease-4ZHQPSE, reason: not valid java name */
        public final int m3394getRelease4ZHQPSE() {
            return 2;
        }

        /* renamed from: getUnknown-4ZHQPSE, reason: not valid java name */
        public final int m3395getUnknown4ZHQPSE() {
            return 0;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3391toStringimpl(int i) {
        return i == 1 ? "Press" : i == 2 ? "Release" : i == 3 ? "Move" : "Unknown";
    }
}
