package com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.stealthmode;

import com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class StealthModeRepository$_stealthModeState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StealthModeRepository f$0;
    public /* synthetic */ StealthModeRepository$_stealthModeState$1$observer$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StealthModeRepository stealthModeRepository = this.f$0;
        ThreeKeyStateListener.getInstance().removeObserver(stealthModeRepository.context, this.f$1);
        return Unit.INSTANCE;
    }
}
