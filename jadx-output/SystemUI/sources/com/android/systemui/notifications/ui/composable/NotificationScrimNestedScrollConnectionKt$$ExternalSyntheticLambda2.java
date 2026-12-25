package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.gestures.FlingBehavior;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ FlingBehavior f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Function1 f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        Function0 function0 = this.f$1;
        float f = this.f$2;
        Function0 function02 = this.f$3;
        Function1 function12 = this.f$4;
        FlingBehavior flingBehavior = this.f$5;
        Function1 function13 = this.f$6;
        Function1 function14 = this.f$7;
        Float f2 = (Float) obj;
        f2.floatValue();
        function1.invoke(f2);
        NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1 notificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1 = new NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1();
        notificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1.$scrimOffset = function0;
        notificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1.$maxScrimOffset = f;
        notificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1.$minScrimOffset = function02;
        notificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1.$snapScrimOffset = function12;
        notificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1.$flingBehavior = flingBehavior;
        notificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1.$onStop = function13;
        notificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1.$animateScrimOffset = function14;
        VarHandle.storeStoreFence();
        return notificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1;
    }
}
