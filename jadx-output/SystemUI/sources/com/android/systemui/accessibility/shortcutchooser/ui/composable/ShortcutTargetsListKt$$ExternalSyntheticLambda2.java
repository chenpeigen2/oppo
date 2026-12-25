package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutTargetsListKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ List f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertiesKt.setCollectionInfo((SemanticsPropertyReceiver) obj, new CollectionInfo(this.f$0.size(), 1));
        return Unit.INSTANCE;
    }
}
