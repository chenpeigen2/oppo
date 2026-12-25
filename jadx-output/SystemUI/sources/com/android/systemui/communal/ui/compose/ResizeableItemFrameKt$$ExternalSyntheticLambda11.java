package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.ui.viewmodel.ResizeHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda11 implements Function2 {
    public /* synthetic */ BoxScope f$0;
    public /* synthetic */ ResizeHandle f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Modifier f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BoxScope boxScope = this.f$0;
        ResizeHandle resizeHandle = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        boolean z3 = this.f$4;
        Function0 function0 = this.f$5;
        Function0 function02 = this.f$6;
        Modifier modifier = this.f$7;
        int i = this.f$8;
        ((Integer) obj2).getClass();
        ResizeableItemFrameKt.AccessibilityButtons(boxScope, resizeHandle, z, z2, z3, function0, function02, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
