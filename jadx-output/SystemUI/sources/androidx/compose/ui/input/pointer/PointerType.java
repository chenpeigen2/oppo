package androidx.compose.ui.input.pointer;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PointerType {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getEraser-T8wyACA, reason: not valid java name */
        public final int m3798getEraserT8wyACA() {
            return 4;
        }

        /* renamed from: getMouse-T8wyACA, reason: not valid java name */
        public final int m3799getMouseT8wyACA() {
            return 2;
        }

        /* renamed from: getStylus-T8wyACA, reason: not valid java name */
        public final int m3800getStylusT8wyACA() {
            return 3;
        }

        /* renamed from: getTouch-T8wyACA, reason: not valid java name */
        public final int m3801getTouchT8wyACA() {
            return 1;
        }

        /* renamed from: getUnknown-T8wyACA, reason: not valid java name */
        public final int m3802getUnknownT8wyACA() {
            return 0;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ PointerType m3796boximpl(int i) {
        PointerType pointerType = new PointerType();
        pointerType.value = i;
        VarHandle.storeStoreFence();
        return pointerType;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3797toStringimpl(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PointerType) && this.value == ((PointerType) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m3797toStringimpl(this.value);
    }
}
