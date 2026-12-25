package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ShortcutCustomizationUiState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShortcutCustomizationUiState shortcutCustomizationUiState = this.f$0;
        Modifier modifier = this.f$1;
        Function1 function1 = this.f$2;
        Function0 function0 = this.f$3;
        Function0 function02 = this.f$4;
        Function0 function03 = this.f$5;
        Function0 function04 = this.f$6;
        Function0 function05 = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        ShortcutCustomizerKt.ShortcutCustomizationDialog(shortcutCustomizationUiState, modifier, function1, function0, function02, function03, function04, function05, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
