package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Shortcut f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Shortcut shortcut = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        Function0 function0 = this.f$4;
        Function0 function02 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        ShortcutHelperSharedComponentsKt.ShortcutKeyCombinations(modifier, shortcut, z, z2, function0, function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
