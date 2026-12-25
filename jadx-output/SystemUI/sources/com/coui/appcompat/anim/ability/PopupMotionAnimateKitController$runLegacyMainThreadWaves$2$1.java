package com.coui.appcompat.anim.ability;

import com.coui.appcompat.anim.ability.PopupMotionAnimateKitController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final /* synthetic */ class PopupMotionAnimateKitController$runLegacyMainThreadWaves$2$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((PopupMotionAnimateKitController.WaveEndAggregator) this.receiver).onWaveEnd(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
