package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.AnimateSharedAsStateKt;
import com.android.compose.animation.scene.AnimatedState;
import com.android.compose.animation.scene.ElementScope;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda14 implements Function3 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ LayoutDirection f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Color f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f = this.f$0;
        Modifier modifier = this.f$1;
        LayoutDirection layoutDirection = this.f$2;
        Function0 function0 = this.f$3;
        Color color = this.f$4;
        ElementScope elementScope = (ElementScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(elementScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-281643293, iIntValue, -1, "com.android.systemui.shade.ui.composable.Clock.<anonymous> (ShadeHeader.kt:604)");
            }
            AnimatedState animatedStateAnimateElementFloatAsState = AnimateSharedAsStateKt.animateElementFloatAsState(elementScope, f, ShadeHeader$Values.INSTANCE.getClockScale(), false, composer, (iIntValue & 14) | 3456, 0);
            ShadeHeaderKt$$ExternalSyntheticLambda28 shadeHeaderKt$$ExternalSyntheticLambda28 = new ShadeHeaderKt$$ExternalSyntheticLambda28();
            shadeHeaderKt$$ExternalSyntheticLambda28.f$0 = modifier;
            shadeHeaderKt$$ExternalSyntheticLambda28.f$1 = animatedStateAnimateElementFloatAsState;
            shadeHeaderKt$$ExternalSyntheticLambda28.f$2 = layoutDirection;
            shadeHeaderKt$$ExternalSyntheticLambda28.f$3 = function0;
            shadeHeaderKt$$ExternalSyntheticLambda28.f$4 = color;
            VarHandle.storeStoreFence();
            elementScope.content(ComposableLambdaKt.rememberComposableLambda(56892680, true, shadeHeaderKt$$ExternalSyntheticLambda28, composer, 54), composer, ((iIntValue << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
