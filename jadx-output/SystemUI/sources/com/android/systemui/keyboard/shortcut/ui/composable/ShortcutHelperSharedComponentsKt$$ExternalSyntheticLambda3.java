package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ FlowRowScope f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FlowRowScope flowRowScope = this.f$0;
        float f = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        ShortcutHelperSharedComponentsKt.m5922ShortcutOrSeparatorziNgDLE(flowRowScope, f, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
