package com.android.systemui.communal.shared.log;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CommunalSceneLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CursorUtil$$ExternalSyntheticOutline0.m("Scene change committed: ", logMessage.getStr1(), " → ", logMessage.getStr2());
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("Scene transition started: ", logMessage.getStr1(), " → ", logMessage.getStr2());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Scene transition idle on: ", logMessage.getStr1());
            default:
                StringBuilder sb = new StringBuilder("REJECTED ");
                sb.append(CarZone$$ExternalSyntheticOutline0.m("scene change ", logMessage.getStr1(), " because \"", logMessage.getStr2(), "\""));
                if (logMessage.getStr3() != null) {
                    NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m(" (original change reason: \"", logMessage.getStr3(), "\")", sb);
                }
                return sb.toString();
        }
    }
}
