package com.android.systemui.biometrics.ui.view;

import androidx.compose.runtime.State;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialScreenKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function2 function2 = this.f$0;
        Boolean bool = (Boolean) this.f$1.getValue();
        bool.booleanValue();
        function2.invoke((byte[]) obj, bool);
        return Unit.INSTANCE;
    }
}
