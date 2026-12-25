package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Parcel f$0;
    public /* synthetic */ ClassLoader f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Parcel parcel = this.f$0;
        ClassLoader classLoader = this.f$1;
        ((Integer) obj).intValue();
        return parcel.readValue(classLoader);
    }
}
