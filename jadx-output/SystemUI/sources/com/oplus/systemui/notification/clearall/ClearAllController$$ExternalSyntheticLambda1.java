package com.oplus.systemui.notification.clearall;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ClearAllController$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusClearAllButton f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        OplusClearAllButton oplusClearAllButton = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                oplusClearAllButton.setAlpha(((Float) obj).floatValue());
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                oplusClearAllButton.setScaleX(fFloatValue);
                oplusClearAllButton.setScaleY(fFloatValue);
                break;
            case 3:
                break;
            case 4:
                oplusClearAllButton.setAlpha(((Float) obj).floatValue());
                break;
            default:
                float fFloatValue2 = ((Float) obj).floatValue();
                oplusClearAllButton.setScaleX(fFloatValue2);
                oplusClearAllButton.setScaleY(fFloatValue2);
                break;
        }
        return Unit.INSTANCE;
    }
}
