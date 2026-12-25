package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                int i = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.DoneButton(function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                Function0 function02 = this.f$0;
                int i2 = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.KeyboardSettings(function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            case 2:
                Function0 function03 = this.f$0;
                int i3 = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.ResetButton(function03, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
            case 3:
                Function0 function04 = this.f$0;
                int i4 = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.AddShortcutButton(function04, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
            default:
                Function0 function05 = this.f$0;
                int i5 = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.DeleteShortcutButton(function05, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
