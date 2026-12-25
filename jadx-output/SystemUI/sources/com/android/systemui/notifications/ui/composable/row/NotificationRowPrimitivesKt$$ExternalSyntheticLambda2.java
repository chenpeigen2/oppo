package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.AnimateSharedAsStateKt;
import com.android.compose.animation.scene.AnimatedState;
import com.android.compose.animation.scene.ElementScope;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRowPrimitivesKt$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z = this.f$0;
        long j = this.f$1;
        ElementScope elementScope = (ElementScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(elementScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1114857226, iIntValue, -1, "com.android.systemui.notifications.ui.composable.row.Chevron.<anonymous> (NotificationRowPrimitives.kt:161)");
            }
            AnimatedState animatedStateAnimateElementFloatAsState = AnimateSharedAsStateKt.animateElementFloatAsState(elementScope, z ? 0.0f : 180.0f, NotificationRowPrimitives$Values.INSTANCE.getChevronRotation(), false, composer, (iIntValue & 14) | 384, 4);
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda6 notificationRowPrimitivesKt$$ExternalSyntheticLambda6 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda6();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda6.f$0 = animatedStateAnimateElementFloatAsState;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda6.f$1 = j;
            VarHandle.storeStoreFence();
            elementScope.content(ComposableLambdaKt.rememberComposableLambda(-91831653, true, notificationRowPrimitivesKt$$ExternalSyntheticLambda6, composer, 54), composer, ((iIntValue << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
