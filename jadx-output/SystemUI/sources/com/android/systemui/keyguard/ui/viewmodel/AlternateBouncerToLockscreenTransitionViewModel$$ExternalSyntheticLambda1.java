package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AlternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ ViewStateAccessor f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.element = ((Number) this.f$1.getAlpha().invoke()).floatValue();
        return Unit.INSTANCE;
    }
}
