package com.android.systemui.biometrics.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPinViewKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        Function1 function1 = this.f$1;
        Function0 function0 = this.f$2;
        boolean z = this.f$3;
        String str = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        CredentialPinViewKt.CredentialPinView(function2, function1, function0, z, str, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
