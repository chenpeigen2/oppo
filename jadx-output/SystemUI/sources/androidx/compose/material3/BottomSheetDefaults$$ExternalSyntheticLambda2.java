package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BottomSheetDefaults$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ BottomSheetDefaults f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BottomSheetDefaults bottomSheetDefaults = this.f$0;
        Modifier modifier = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        Shape shape = this.f$4;
        long j = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).getClass();
        bottomSheetDefaults.m1067DragHandlelgZ2HuY(modifier, f, f2, shape, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
