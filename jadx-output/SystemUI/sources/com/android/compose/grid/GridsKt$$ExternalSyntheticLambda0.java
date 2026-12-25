package com.android.compose.grid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class GridsKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.f$0;
                Modifier modifier = this.f$1;
                float f = this.f$2;
                float f2 = this.f$3;
                boolean z = this.f$4;
                Function2 function2 = this.f$5;
                int i2 = this.f$6;
                int i3 = this.f$7;
                ((Integer) obj2).intValue();
                GridsKt.m4961VerticalGrid1yyLQnY(i, modifier, f, f2, z, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                break;
            default:
                int i4 = this.f$0;
                Modifier modifier2 = this.f$1;
                float f3 = this.f$2;
                float f4 = this.f$3;
                boolean z2 = this.f$4;
                Function2 function22 = this.f$5;
                int i5 = this.f$6;
                int i6 = this.f$7;
                ((Integer) obj2).intValue();
                GridsKt.m4960HorizontalGrid1yyLQnY(i4, modifier2, f3, f4, z2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
