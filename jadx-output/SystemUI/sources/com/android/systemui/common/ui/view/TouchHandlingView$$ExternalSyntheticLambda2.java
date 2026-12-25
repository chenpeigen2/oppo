package com.android.systemui.common.ui.view;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TouchHandlingView$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TouchHandlingView f$0;

    public /* synthetic */ TouchHandlingView$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        TouchHandlingView touchHandlingView = this.f$0;
        switch (i) {
            case 0:
                long jLongValue = ((Long) obj2).longValue();
                int i2 = TouchHandlingView.$r8$clinit;
                Object obj3 = new Object();
                touchHandlingView.getHandler().postDelayed((Runnable) obj, obj3, jLongValue);
                TouchHandlingView$interactionHandler$2$1$1 touchHandlingView$interactionHandler$2$1$1 = new TouchHandlingView$interactionHandler$2$1$1();
                touchHandlingView$interactionHandler$2$1$1.this$0 = touchHandlingView;
                touchHandlingView$interactionHandler$2$1$1.$dispatchToken = obj3;
                VarHandle.storeStoreFence();
                return touchHandlingView$interactionHandler$2$1$1;
            case 1:
                return TouchHandlingView.$r8$lambda$lHjXdmpk4bnV_zGqUGG7EuRjsB0(touchHandlingView, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            default:
                return TouchHandlingView.m5566$r8$lambda$OY8isGQMqPD8GRb0QFcSEIRABU(touchHandlingView, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
        }
    }
}
