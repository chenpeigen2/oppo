package com.android.compose;

import androidx.compose.material3.IconButtonColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PlatformButtonsKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ IconButtonColors f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        IconButtonColors iconButtonColors = this.f$3;
        Shape shape = this.f$4;
        int i = this.f$5;
        String str = this.f$6;
        int i2 = this.f$7;
        int i3 = this.f$8;
        ((Integer) obj2).intValue();
        PlatformButtonsKt.PlatformIconButton(function0, modifier, z, iconButtonColors, shape, i, str, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
