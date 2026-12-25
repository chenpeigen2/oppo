package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionManagerKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ResolvedTextDirection f$1;
    public /* synthetic */ TextFieldSelectionManager f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        ResolvedTextDirection resolvedTextDirection = this.f$1;
        TextFieldSelectionManager textFieldSelectionManager = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).intValue();
        TextFieldSelectionManagerKt.TextFieldSelectionHandle(z, resolvedTextDirection, textFieldSelectionManager, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
