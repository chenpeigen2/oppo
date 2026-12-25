package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((Ref$FloatRef) this.f$0).element = ((Number) ((ViewStateAccessor) this.f$1).getAlpha().invoke()).floatValue();
                break;
            default:
                AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel = (AodToLockscreenTransitionViewModel) this.f$0;
                ShadeInteractor shadeInteractor = (ShadeInteractor) this.f$1;
                aodToLockscreenTransitionViewModel.isShadeExpanded = ((Number) shadeInteractor.getShadeExpansion().getValue()).floatValue() > 0.0f || ((Number) shadeInteractor.getQsExpansion().getValue()).floatValue() > 0.0f;
                break;
        }
        return Unit.INSTANCE;
    }
}
