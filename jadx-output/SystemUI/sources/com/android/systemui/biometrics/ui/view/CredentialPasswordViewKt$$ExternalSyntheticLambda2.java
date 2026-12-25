package com.android.systemui.biometrics.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPasswordViewKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        Function1 function1 = this.f$1;
        boolean z = this.f$2;
        String str = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        int i3 = this.f$6;
        ((Integer) obj2).intValue();
        CredentialPasswordViewKt.CredentialPasswordView(function2, function1, z, str, i, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
