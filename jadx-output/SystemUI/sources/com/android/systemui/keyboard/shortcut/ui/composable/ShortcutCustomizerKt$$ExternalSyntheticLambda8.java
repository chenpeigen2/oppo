package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        boolean z = this.f$1;
        Function0 function02 = this.f$2;
        String str = this.f$3;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        ShortcutCustomizerKt.DialogButtons(function0, z, function02, str, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1), i);
        return Unit.INSTANCE;
    }
}
