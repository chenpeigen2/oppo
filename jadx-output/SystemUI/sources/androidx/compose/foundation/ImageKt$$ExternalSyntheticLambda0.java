package androidx.compose.foundation;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ImageKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, this.f$0);
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4078getImageo7Vup1c());
        return Unit.INSTANCE;
    }
}
