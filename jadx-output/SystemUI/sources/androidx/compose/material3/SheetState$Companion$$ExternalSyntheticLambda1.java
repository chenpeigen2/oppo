package androidx.compose.material3;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetState$Companion$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ boolean f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        Function0 function0 = this.f$1;
        Function0 function02 = this.f$2;
        Function1 function1 = this.f$3;
        boolean z2 = this.f$4;
        SheetValue sheetValue = (SheetValue) obj;
        if (z && sheetValue == SheetValue.PartiallyExpanded) {
            sheetValue = SheetValue.Expanded;
        }
        return new SheetState(z, function0, function02, sheetValue, function1, z2);
    }
}
