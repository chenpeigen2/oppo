package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda23 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
                float fFloatValue = ((Number) ((State) obj2).getValue()).floatValue() / 0.3f;
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(fFloatValue);
                return Unit.INSTANCE;
            case 1:
                return Integer.valueOf(((Density) obj).mo233roundToPx0680j_4(((Dp) ((Function0) obj2).invoke()).value));
            default:
                ((MutableState) obj2).setValue(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj, true));
                return Unit.INSTANCE;
        }
    }
}
