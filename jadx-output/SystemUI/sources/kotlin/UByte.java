package kotlin;

import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UByte implements Comparable {
    public static final Companion Companion = new Companion();
    public byte data;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UByte m10821boximpl(byte b) {
        UByte uByte = new UByte();
        uByte.data = b;
        VarHandle.storeStoreFence();
        return uByte;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m10822toStringimpl(byte b) {
        return String.valueOf(b & FastPairConstants.GO_INTENT_NOT_SET);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.compare(this.data & FastPairConstants.GO_INTENT_NOT_SET, ((UByte) obj).data & FastPairConstants.GO_INTENT_NOT_SET);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof UByte) && this.data == ((UByte) obj).data;
    }

    public final int hashCode() {
        return Byte.hashCode(this.data);
    }

    public String toString() {
        return m10822toStringimpl(this.data);
    }
}
