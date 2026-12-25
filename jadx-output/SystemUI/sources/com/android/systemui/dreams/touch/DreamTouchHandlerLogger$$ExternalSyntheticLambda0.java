package com.android.systemui.dreams.touch;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamTouchHandlerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "onUp/Cancel: action=" + logMessage.getInt1() + ", dx=" + logMessage.getLong1() + ", committed=" + logMessage.getBool1();
            case 1:
                return MutableVectorKt$$ExternalSyntheticOutline0.m("onDown: swipeDelegate refused to claim swipe (x=", logMessage.getInt1(), logMessage.getInt2(), ", y=", ")");
            case 2:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                long long1 = logMessage.getLong1();
                long long2 = logMessage.getLong2();
                int double1 = (int) logMessage.getDouble1();
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onDown: ignored non-edge swipe (x=", int1, int2, ", y=", ", edgeWidthLeft=");
                sbM.append(long1);
                DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ", edgeWidthRight=", long2, ", containerView.width=");
                return SurfaceContainer$$ExternalSyntheticOutline0.m(double1, ")", sbM);
            default:
                int int12 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                long long12 = logMessage.getLong1();
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("onDown consumed: x=", int12, int22, ", y=", ", isLeftEdge=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(", isRightEdge=", ", swipeThreshold=", sbM2, bool1, bool2);
                sbM2.append(long12);
                return sbM2.toString();
        }
    }
}
