package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        long j = this.f$1;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        DrawScope.m3251drawPathLG529CI$default(layoutNodeDrawScope, (Path) mutableState.getValue(), j, null, 0, 60);
        return Unit.INSTANCE;
    }
}
