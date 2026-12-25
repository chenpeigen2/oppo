package androidx.compose.foundation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidExternalSurface_androidKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        boolean z = this.f$1;
        long j = this.f$2;
        int i = this.f$3;
        boolean z2 = this.f$4;
        Function1 function1 = this.f$5;
        int i2 = this.f$6;
        int i3 = this.f$7;
        ((Integer) obj2).intValue();
        AndroidExternalSurface_androidKt.m136AndroidExternalSurface58FFMhA(modifier, z, j, i, z2, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
