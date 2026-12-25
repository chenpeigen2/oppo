package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ OffsetProvider f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ ResolvedTextDirection f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        OffsetProvider offsetProvider = this.f$0;
        boolean z = this.f$1;
        ResolvedTextDirection resolvedTextDirection = this.f$2;
        boolean z2 = this.f$3;
        long j = this.f$4;
        float f = this.f$5;
        Modifier modifier = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        AndroidSelectionHandles_androidKt.m957SelectionHandlewLIcFTc(offsetProvider, z, resolvedTextDirection, z2, j, f, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
