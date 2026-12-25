package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OverlayShadeKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ ElementKey f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Alignment.Horizontal f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        ElementKey elementKey = this.f$1;
        Alignment.Horizontal horizontal = this.f$2;
        int i = this.f$3;
        boolean z = this.f$4;
        Function0 function0 = this.f$5;
        Modifier modifier = this.f$6;
        Function3 function3 = this.f$7;
        Function2 function2 = this.f$8;
        Function2 function22 = this.f$9;
        int i2 = this.f$10;
        int i3 = this.f$11;
        ((Integer) obj2).intValue();
        OverlayShadeKt.OverlayShade(contentScope, elementKey, horizontal, i, z, function0, modifier, function3, function2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
