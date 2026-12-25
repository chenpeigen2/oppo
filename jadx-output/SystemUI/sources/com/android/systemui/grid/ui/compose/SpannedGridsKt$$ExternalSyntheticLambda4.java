package com.android.systemui.grid.ui.compose;

import androidx.compose.ui.semantics.CollectionItemInfo;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SpannedGridsKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        int i = this.f$1;
        SemanticsPropertiesKt.setCollectionItemInfo((SemanticsPropertyReceiver) obj, z ? new CollectionItemInfo(i, 0) : new CollectionItemInfo(0, i));
        return Unit.INSTANCE;
    }
}
