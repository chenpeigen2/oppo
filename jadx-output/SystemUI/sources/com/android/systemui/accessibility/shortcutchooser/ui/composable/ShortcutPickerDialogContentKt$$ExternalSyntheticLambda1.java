package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutPickerDialogContentKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        boolean z = this.f$1;
        Function0 function0 = this.f$2;
        Function0 function02 = this.f$3;
        Function1 function1 = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).intValue();
        ShortcutPickerDialogContentKt.ShortcutPickerDialogContent(list, z, function0, function02, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
