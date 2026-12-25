package com.android.systemui.keyguard.domain.interactor;

import javax.inject.Provider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardInteractor$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ Provider f$0;
    public /* synthetic */ KeyguardInteractor f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$1.repository.getAnimateBottomAreaDozingTransitions();
    }
}
