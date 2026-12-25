package androidx.compose.ui.input.indirect;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IndirectPointerEventPrimaryDirectionalMotionAxis {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        /* renamed from: getNone-nZO2Niw, reason: not valid java name */
        public final int m3388getNonenZO2Niw() {
            return 0;
        }

        /* renamed from: getX-nZO2Niw, reason: not valid java name */
        public final int m3389getXnZO2Niw() {
            return 1;
        }

        /* renamed from: getY-nZO2Niw, reason: not valid java name */
        public final int m3390getYnZO2Niw() {
            return 2;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ IndirectPointerEventPrimaryDirectionalMotionAxis m3387boximpl(int i) {
        IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxis = new IndirectPointerEventPrimaryDirectionalMotionAxis();
        indirectPointerEventPrimaryDirectionalMotionAxis.value = i;
        VarHandle.storeStoreFence();
        return indirectPointerEventPrimaryDirectionalMotionAxis;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof IndirectPointerEventPrimaryDirectionalMotionAxis) && this.value == ((IndirectPointerEventPrimaryDirectionalMotionAxis) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("IndirectPointerEventPrimaryDirectionalMotionAxis(value=", this.value, ')');
    }
}
