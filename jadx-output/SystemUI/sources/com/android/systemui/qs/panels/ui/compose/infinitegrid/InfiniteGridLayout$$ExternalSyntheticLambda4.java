package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ InfiniteGridViewModel f$0;
    public /* synthetic */ InfiniteGridSnapshotViewModel f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ ScrollState f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InfiniteGridViewModel infiniteGridViewModel = this.f$0;
        InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        ScrollState scrollState = this.f$3;
        QSResetDialogDelegate.Factory resetDialogDelegateFactory = infiniteGridViewModel.getResetDialogDelegateFactory();
        InfiniteGridLayout$$ExternalSyntheticLambda14 infiniteGridLayout$$ExternalSyntheticLambda14 = new InfiniteGridLayout$$ExternalSyntheticLambda14();
        infiniteGridLayout$$ExternalSyntheticLambda14.f$0 = infiniteGridSnapshotViewModel;
        infiniteGridLayout$$ExternalSyntheticLambda14.f$1 = coroutineScope;
        infiniteGridLayout$$ExternalSyntheticLambda14.f$2 = scrollState;
        VarHandle.storeStoreFence();
        return resetDialogDelegateFactory.create(infiniteGridLayout$$ExternalSyntheticLambda14);
    }
}
