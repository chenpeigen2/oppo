package androidx.room;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BaseRoomConnectionManager$DriverWrapper$openLocked$2 implements Function1 {
    public /* synthetic */ String $filename;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        throw new IllegalStateException(DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder("Unable to open database '"), this.$filename, "'. Was a proper path / name used in Room's database builder?"), (Throwable) obj);
    }
}
