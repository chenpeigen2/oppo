package com.android.systemui.log;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchHandlingViewLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TouchHandlingViewLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "on MotionEvent.Up: distanceMoved: " + logMessage.getDouble1() + ", allowedTouchSlop: " + logMessage.getInt1() + ", eventDuration: " + logMessage.getLong1();
            case 1:
                return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "on MotionEvent.Down: scheduling long press activation after ", " ms");
            default:
                return "on MotionEvent.Motion: May cancel long press due to movement: distanceMoved: " + logMessage.getDouble1() + ", allowedTouchSlop: " + logMessage.getInt1() + " ";
        }
    }
}
