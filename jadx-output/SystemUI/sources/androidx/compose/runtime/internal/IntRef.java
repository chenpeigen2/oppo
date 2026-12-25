package androidx.compose.runtime.internal;

import kotlin.text.CharsKt__CharJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IntRef {
    public int element = 0;

    public final int getElement() {
        return this.element;
    }

    public final void setElement(int i) {
        this.element = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.element);
        sb.append(")@");
        int iHashCode = hashCode();
        CharsKt__CharJVMKt.checkRadix(16);
        sb.append(Integer.toString(iHashCode, 16));
        return sb.toString();
    }
}
