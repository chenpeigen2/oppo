package android.hidl.base.V1_0;

import android.os.HidlSupport;
import android.os.HwBlob;
import android.os.HwParcel;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DebugInfo {
    public int pid = 0;
    public long ptr = 0;
    public int arch = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != DebugInfo.class) {
            return false;
        }
        DebugInfo debugInfo = (DebugInfo) obj;
        return this.pid == debugInfo.pid && this.ptr == debugInfo.ptr && this.arch == debugInfo.arch;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.pid))), Integer.valueOf(HidlSupport.deepHashCode(Long.valueOf(this.ptr))), Integer.valueOf(HidlSupport.deepHashCode(Integer.valueOf(this.arch))));
    }

    public final void readFromParcel(HwParcel hwParcel) {
        HwBlob buffer = hwParcel.readBuffer(24L);
        this.pid = buffer.getInt32(0L);
        this.ptr = buffer.getInt64(8L);
        this.arch = buffer.getInt32(16L);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("{.pid = ");
        sb.append(this.pid);
        sb.append(", .ptr = ");
        sb.append(this.ptr);
        sb.append(", .arch = ");
        int i = this.arch;
        if (i == 0) {
            str = "UNKNOWN";
        } else if (i == 1) {
            str = "IS_64BIT";
        } else if (i == 2) {
            str = "IS_32BIT";
        } else {
            str = "0x" + Integer.toHexString(i);
        }
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, "}");
    }
}
