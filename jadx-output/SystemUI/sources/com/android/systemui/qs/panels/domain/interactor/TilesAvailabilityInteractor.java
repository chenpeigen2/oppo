package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.plugins.qs.QSFactory;
import com.android.systemui.qs.pipeline.shared.QSPipelineFlagsRepository;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TilesAvailabilityInteractor {
    private final NewTilesAvailabilityInteractor newTilesAvailabilityInteractor;
    private final QSFactory qsFactoryImpl;
    private final QSPipelineFlagsRepository qsPipelineFlagsRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.domain.interactor.TilesAvailabilityInteractor$getUnavailableTiles$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TilesAvailabilityInteractor.this.getUnavailableTiles(null, this);
        }
    }

    public TilesAvailabilityInteractor(NewTilesAvailabilityInteractor newTilesAvailabilityInteractor, QSFactory qSFactory, QSPipelineFlagsRepository qSPipelineFlagsRepository) {
        this.newTilesAvailabilityInteractor = newTilesAvailabilityInteractor;
        this.qsFactoryImpl = qSFactory;
        this.qsPipelineFlagsRepository = qSPipelineFlagsRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUnavailableTiles(java.lang.Iterable<? extends com.android.systemui.qs.pipeline.shared.TileSpec> r6, kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.domain.interactor.TilesAvailabilityInteractor.getUnavailableTiles(java.lang.Iterable, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
