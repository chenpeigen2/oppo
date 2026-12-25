package com.android.systemui.biometrics.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.bouncer.ui.viewmodel.ActionButtonAppearance;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPinPadKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ ActionButtonAppearance f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1 = this.f$0;
        Function0 function0 = this.f$1;
        Function0 function02 = this.f$2;
        boolean z = this.f$3;
        ActionButtonAppearance actionButtonAppearance = this.f$4;
        float f = this.f$5;
        float f2 = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        CredentialPinPadKt.m5494CredentialPinPadnbWgWpA(function1, function0, function02, z, actionButtonAppearance, f, f2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
