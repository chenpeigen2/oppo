package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.f$0;
                long j = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).intValue();
                DefaultTextContextMenuDropdownProvider_androidKt.m793IconBoxRPmYEkk(i, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                int i3 = this.f$0;
                long j2 = this.f$1;
                int i4 = this.f$2;
                ((Integer) obj2).intValue();
                DefaultTextContextMenuDropdownProvider_androidKt.m793IconBoxRPmYEkk(i3, j2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
