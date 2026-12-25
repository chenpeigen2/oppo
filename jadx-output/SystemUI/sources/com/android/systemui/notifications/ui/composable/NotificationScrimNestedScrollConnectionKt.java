package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationScrimNestedScrollConnectionKt {
    public static final PriorityNestedScrollConnection notificationScrimNestedScrollConnection(Function0 function0, Function1 function1, Function1 function12, Function0 function02, float f, Function0 function03, Function1 function13, Function1 function14, FlingBehavior flingBehavior) {
        Orientation orientation = Orientation.Vertical;
        NotificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda0 notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda0 = new NotificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda0();
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda0.f$0 = function03;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda0.f$1 = function0;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda0.f$2 = function02;
        VarHandle.storeStoreFence();
        NotificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda1 notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda1 = new NotificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda1();
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda1.f$0 = function0;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda1.f$1 = f;
        VarHandle.storeStoreFence();
        NotificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2 notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2 = new NotificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2();
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2.f$0 = function13;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2.f$1 = function0;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2.f$2 = f;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2.f$3 = function02;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2.f$4 = function1;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2.f$5 = flingBehavior;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2.f$6 = function14;
        notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2.f$7 = function12;
        VarHandle.storeStoreFence();
        return new PriorityNestedScrollConnection(orientation, notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda0, notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda1, notificationScrimNestedScrollConnectionKt$$ExternalSyntheticLambda2);
    }
}
