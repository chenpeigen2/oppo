package androidx.compose.foundation.selection;

import androidx.compose.ui.autofill.FillableData;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableStateKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TriStateToggleableNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SemanticsPropertyReceiver f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        SemanticsPropertyReceiver semanticsPropertyReceiver = this.f$0;
        Boolean booleanValue = ((FillableData) obj).getBooleanValue();
        if (booleanValue != null) {
            SemanticsPropertiesKt.setToggleableState(semanticsPropertyReceiver, ToggleableStateKt.ToggleableState(booleanValue.booleanValue()));
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
