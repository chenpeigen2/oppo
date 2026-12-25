package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AlternateBouncerInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Lazy f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ AlternateBouncerInteractor f$2;

    public /* synthetic */ AlternateBouncerInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Lazy lazy = this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                AlternateBouncerInteractor alternateBouncerInteractor = this.f$2;
                Flow flowCombine = FlowKt.combine(((FingerprintPropertyInteractor) lazy.get()).isUdfps(), ((FingerprintPropertyInteractor) lazy.get()).isSideFps(), new AlternateBouncerInteractor$alternateBouncerSupported$2$1(3, null));
                AlternateBouncerInteractor$alternateBouncerSupported_delegate$lambda$1$$inlined$map$1 alternateBouncerInteractor$alternateBouncerSupported_delegate$lambda$1$$inlined$map$1 = new AlternateBouncerInteractor$alternateBouncerSupported_delegate$lambda$1$$inlined$map$1();
                alternateBouncerInteractor$alternateBouncerSupported_delegate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
                alternateBouncerInteractor$alternateBouncerSupported_delegate$lambda$1$$inlined$map$1.this$0 = alternateBouncerInteractor;
                VarHandle.storeStoreFence();
                return FlowKt.stateIn(alternateBouncerInteractor$alternateBouncerSupported_delegate$lambda$1$$inlined$map$1, coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
            default:
                return FlowKt.combine(this.f$2.displayTypeInteractor.isInternalDisplay(), ((FingerprintPropertyInteractor) this.f$0.get()).isSideFps(), ((DisplayStateInteractor) ((Lazy) this.f$1).get()).isInRearDisplayMode(), new AlternateBouncerInteractor$currentDisplaySupported$2$1(4, null));
        }
    }
}
