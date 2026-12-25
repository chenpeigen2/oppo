package com.android.systemui.qs.footer.data.repository;

import com.android.systemui.qs.FgsManagerController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ForegroundServicesRepositoryImpl implements ForegroundServicesRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ForegroundServicesRepositoryImpl";
    private final Flow foregroundServicesCount;
    private final Flow hasNewChanges;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ForegroundServicesRepositoryImpl(FgsManagerController fgsManagerController) {
        this.foregroundServicesCount = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new ForegroundServicesRepositoryImpl$foregroundServicesCount$1(fgsManagerController, null)));
        this.hasNewChanges = FlowKt.transformLatest(fgsManagerController.getShowFooterDot(), new ForegroundServicesRepositoryImpl$special$$inlined$flatMapLatest$1(null, this, fgsManagerController));
    }

    @Override // com.android.systemui.qs.footer.data.repository.ForegroundServicesRepository
    public Flow getForegroundServicesCount() {
        return this.foregroundServicesCount;
    }

    @Override // com.android.systemui.qs.footer.data.repository.ForegroundServicesRepository
    public Flow getHasNewChanges() {
        return this.hasNewChanges;
    }
}
