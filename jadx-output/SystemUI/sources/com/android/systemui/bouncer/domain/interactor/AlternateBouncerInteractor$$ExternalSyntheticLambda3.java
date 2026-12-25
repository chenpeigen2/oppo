package com.android.systemui.bouncer.domain.interactor;

import dagger.Lazy;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AlternateBouncerInteractor$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ AlternateBouncerInteractor f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Lazy f$2;
    public /* synthetic */ Lazy f$3;
    public /* synthetic */ Lazy f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AlternateBouncerInteractor alternateBouncerInteractor = this.f$0;
        return FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.transformLatest(alternateBouncerInteractor.getAlternateBouncerSupported(), new AlternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$$inlined$flatMapLatest$1(null, this.f$2, this.f$3, this.f$4, alternateBouncerInteractor))), new AlternateBouncerInteractor$canShowAlternateBouncer$2$2(2, null)), this.f$1, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
    }
}
