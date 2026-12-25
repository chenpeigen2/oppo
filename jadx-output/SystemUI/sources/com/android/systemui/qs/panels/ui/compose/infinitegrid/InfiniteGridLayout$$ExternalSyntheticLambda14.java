package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda14 implements Function0 {
    public /* synthetic */ InfiniteGridSnapshotViewModel f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ ScrollState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        ScrollState scrollState = this.f$2;
        infiniteGridSnapshotViewModel.clearStack();
        BuildersKt.launch$default(coroutineScope, null, null, new InfiniteGridLayout$EditTileGrid$dialogDelegate$1$1$1$1(scrollState, null), 3);
        return Unit.INSTANCE;
    }
}
