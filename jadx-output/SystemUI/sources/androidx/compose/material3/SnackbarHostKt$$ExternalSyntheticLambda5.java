package androidx.compose.material3;

import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnackbarHostKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ SnackbarData f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        String str = this.f$1;
        SnackbarData snackbarData = this.f$2;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        if (z) {
            SemanticsPropertiesKt.m4090setLiveRegionhR3wRGc(semanticsPropertyReceiver, LiveRegionMode.Companion.m4071getPolite0phEisY());
        }
        SnackbarHostKt$$ExternalSyntheticLambda6 snackbarHostKt$$ExternalSyntheticLambda6 = new SnackbarHostKt$$ExternalSyntheticLambda6();
        snackbarHostKt$$ExternalSyntheticLambda6.f$0 = snackbarData;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.dismiss(semanticsPropertyReceiver, null, snackbarHostKt$$ExternalSyntheticLambda6);
        SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, str);
        return Unit.INSTANCE;
    }
}
