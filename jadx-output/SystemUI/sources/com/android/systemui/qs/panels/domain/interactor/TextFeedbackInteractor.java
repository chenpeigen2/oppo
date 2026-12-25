package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository;
import com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider;
import com.android.systemui.settings.UserTracker;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TextFeedbackInteractor extends ExclusiveActivatable {
    public static final long CLEAR_DELAY;
    public static final Companion Companion = new Companion();
    private final CoroutineDispatcher backgroundDispatcher;
    private final InstalledTilesComponentRepository installedTilesComponentRepository;
    private final QSTileConfigProvider qsConfigProvider;
    private final ToggleTextFeedbackRepository repository;
    private final Flow textFeedback;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCLEAR_DELAY-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m6433getCLEAR_DELAYUwyO8pc$annotations() {
        }

        /* renamed from: getCLEAR_DELAY-UwyO8pc, reason: not valid java name */
        public final long m6434getCLEAR_DELAYUwyO8pc() {
            return TextFeedbackInteractor.CLEAR_DELAY;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TextFeedbackInteractor.this.onActivated(this);
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        CLEAR_DELAY = DurationKt.toDuration(2, DurationUnit.SECONDS);
    }

    public TextFeedbackInteractor(ToggleTextFeedbackRepository toggleTextFeedbackRepository, QSTileConfigProvider qSTileConfigProvider, InstalledTilesComponentRepository installedTilesComponentRepository, UserTracker userTracker, CoroutineDispatcher coroutineDispatcher) {
        this.repository = toggleTextFeedbackRepository;
        this.qsConfigProvider = qSTileConfigProvider;
        this.installedTilesComponentRepository = installedTilesComponentRepository;
        this.userTracker = userTracker;
        this.backgroundDispatcher = coroutineDispatcher;
        this.textFeedback = FlowKt.mapLatest(FlowKt.distinctUntilChanged(FlowKt.transformLatest(toggleTextFeedbackRepository.getTextFeedback(), new TextFeedbackInteractor$textFeedback$1(this, null))), new TextFeedbackInteractor$textFeedback$2(this, null));
    }

    public final Flow getTextFeedback() {
        return this.textFeedback;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$onActivated$1 r0 = (com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$onActivated$1 r0 = new com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3e
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository r5 = r5.repository
            r0.label = r4
            java.lang.Object r5 = r5.activate(r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void requestShowFeedback(TileSpec tileSpec) {
        this.repository.setTextFeedback(tileSpec);
    }
}
