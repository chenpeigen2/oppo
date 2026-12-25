package androidx.lifecycle;

import android.app.Application;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharsKt__CharJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewModelProvider$special$$inlined$Key$1 implements CreationExtras.Key {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ViewModelProvider$special$$inlined$Key$1(int i) {
        this.$r8$classId = i;
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                int iHashCode = hashCode();
                CharsKt__CharJVMKt.checkRadix(16);
                return "CreationExtras.Key@" + Integer.toString(iHashCode, 16) + '<' + Reflection.getOrCreateKotlinClass(String.class).getSimpleName() + '>';
            default:
                int iHashCode2 = hashCode();
                CharsKt__CharJVMKt.checkRadix(16);
                return "CreationExtras.Key@" + Integer.toString(iHashCode2, 16) + '<' + Reflection.getOrCreateKotlinClass(Application.class).getSimpleName() + '>';
        }
    }
}
