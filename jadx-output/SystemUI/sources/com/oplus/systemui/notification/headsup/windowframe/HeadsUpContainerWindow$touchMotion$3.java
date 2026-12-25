package com.oplus.systemui.notification.headsup.windowframe;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final /* synthetic */ class HeadsUpContainerWindow$touchMotion$3 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj2).floatValue();
        ((HeadsUpContainerWindow) this.receiver).handleOneHandedMode(fFloatValue, (View) obj);
        return Unit.INSTANCE;
    }
}
