package com.android.keyguard;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ClockEventController$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ClockEventController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m("bind(", logMessage.getStr1(), ")");
            case 1:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Failed to get zen mode from int: ", logMessage.getStr1(), " (", ")");
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("New Clock: ", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Pushing cached weather data to new clock: ", logMessage.getStr1());
            default:
                return OplusLockIconView$$ExternalSyntheticOutline0.m("updateColors(isThemeDark = ", ")", logMessage.getBool1());
        }
    }
}
