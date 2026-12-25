package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ModalBottomSheet_androidKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ ModalBottomSheetProperties f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        long j = this.f$1;
        ModalBottomSheetProperties modalBottomSheetProperties = this.f$2;
        Function2 function2 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        ModalBottomSheet_androidKt.m1508ModalBottomSheetDialogsW7UJKQ(function0, j, modalBottomSheetProperties, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
