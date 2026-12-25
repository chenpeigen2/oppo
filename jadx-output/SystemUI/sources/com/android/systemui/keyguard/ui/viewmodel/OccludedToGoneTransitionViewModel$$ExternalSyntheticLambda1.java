package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.viewmodel.OccludedToGoneTransitionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ ViewStateAccessor f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Ref$FloatRef ref$FloatRef = this.f$0;
        ViewStateAccessor viewStateAccessor = this.f$1;
        OccludedToGoneTransitionViewModel.Companion companion = OccludedToGoneTransitionViewModel.Companion;
        ref$FloatRef.element = ((Number) viewStateAccessor.getAlpha().invoke()).floatValue();
        return Unit.INSTANCE;
    }
}
