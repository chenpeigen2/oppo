package androidx.compose.ui.input.key;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyEventType {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getKeyDown-CS__XNY, reason: not valid java name */
        public final int m3706getKeyDownCS__XNY() {
            return 2;
        }

        /* renamed from: getKeyUp-CS__XNY, reason: not valid java name */
        public final int m3707getKeyUpCS__XNY() {
            return 1;
        }

        /* renamed from: getUnknown-CS__XNY, reason: not valid java name */
        public final int m3708getUnknownCS__XNY() {
            return 0;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3705toStringimpl(int i) {
        return i == 1 ? "KeyUp" : i == 2 ? "KeyDown" : i == 0 ? "Unknown" : "Invalid";
    }
}
