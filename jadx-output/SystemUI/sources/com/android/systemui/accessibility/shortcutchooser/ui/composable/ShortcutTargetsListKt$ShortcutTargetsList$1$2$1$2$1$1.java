package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.ui.semantics.CollectionItemInfo;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutTargetsListKt$ShortcutTargetsList$1$2$1$2$1$1 implements Function1 {
    public /* synthetic */ int $index;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertiesKt.setCollectionItemInfo((SemanticsPropertyReceiver) obj, new CollectionItemInfo(this.$index, 0));
        return Unit.INSTANCE;
    }
}
