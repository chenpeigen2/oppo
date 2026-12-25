package com.android.systemui.navigationbar.gestural.domain;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GestureInteractor$_topActivity$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ GestureInteractor f$0;
    public /* synthetic */ GestureInteractor$_topActivity$1$taskListener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        GestureInteractor gestureInteractor = this.f$0;
        gestureInteractor.taskStackChangeListeners.unregisterTaskStackListener(this.f$1);
        return Unit.INSTANCE;
    }
}
