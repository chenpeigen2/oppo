package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PrimaryButtonKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Icon f$4;
    public /* synthetic */ PaddingValues f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ String f$7;
    public /* synthetic */ String f$8;
    public /* synthetic */ ButtonColors f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        Icon icon = this.f$4;
        PaddingValues paddingValues = this.f$5;
        float f = this.f$6;
        String str2 = this.f$7;
        String str3 = this.f$8;
        ButtonColors buttonColors = this.f$9;
        int i = this.f$10;
        int i2 = this.f$11;
        ((Integer) obj2).intValue();
        PrimaryButtonKt.m6585PrimaryButtoncJHQLPU(str, function0, modifier, z, icon, paddingValues, f, str2, str3, buttonColors, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
