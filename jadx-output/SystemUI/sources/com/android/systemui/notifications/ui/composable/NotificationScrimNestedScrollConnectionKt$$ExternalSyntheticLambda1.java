package com.android.systemui.notifications.ui.composable;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function0 function0 = this.f$0;
        float f = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        ((Float) obj2).floatValue();
        return Boolean.valueOf(fFloatValue > 0.0f && ((Number) function0.invoke()).floatValue() < f);
    }
}
