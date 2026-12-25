package com.oplus.systemui.qs.pipeline.dagger;

import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorEx;
import com.oplus.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface QSPipelineModuleExImpl {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CurrentTilesInteractorEx providerCurrentTilesInteractorEx(CurrentTilesInteractorExImpl currentTilesInteractorExImpl) {
            return currentTilesInteractorExImpl;
        }
    }
}
