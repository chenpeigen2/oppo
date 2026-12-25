package com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SingleWidthAnimController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SingleWidthAnimController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SingleWidthAnimController singleWidthAnimController = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                singleWidthAnimController.getCurUpdateData().setHeight(fFloatValue);
                break;
            default:
                singleWidthAnimController.getCurUpdateData().setP1BlurRadius(fFloatValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
