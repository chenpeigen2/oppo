package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((FocusProperties) obj).setCanFocus(true);
                break;
            case 1:
                ((FocusProperties) obj).setCanFocus(true);
                break;
            case 2:
                break;
            default:
                SemanticsPropertiesKt.hideFromAccessibility((SemanticsPropertyReceiver) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
