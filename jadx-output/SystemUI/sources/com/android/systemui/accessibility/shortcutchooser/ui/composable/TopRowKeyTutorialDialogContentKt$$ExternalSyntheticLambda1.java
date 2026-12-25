package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Function0 function02 = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        TopRowKeyTutorialDialogContentKt.TopRowKeyTutorialDialogContent(function0, function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
