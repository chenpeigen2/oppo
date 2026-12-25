package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnackbarKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ SnackbarData f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ long f$7;
    public /* synthetic */ long f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SnackbarData snackbarData = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        Shape shape = this.f$3;
        long j = this.f$4;
        long j2 = this.f$5;
        long j3 = this.f$6;
        long j4 = this.f$7;
        long j5 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).intValue();
        SnackbarKt.m1637SnackbarsDKtq54(snackbarData, modifier, z, shape, j, j2, j3, j4, j5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
