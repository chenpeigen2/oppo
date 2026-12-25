package com.android.systemui.customization.clocks;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClockLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ClockLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m("onDraw(", ClockLogger.Companion.escapeTime(logMessage.getStr1()), ")");
            case 1:
                ClockLogger.Companion companion = ClockLogger.Companion;
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onViewAdded(", logMessage.getStr1(), " @", ")");
            case 2:
                ClockLogger.Companion companion2 = ClockLogger.Companion;
                return CarZone$$ExternalSyntheticOutline0.m("onDraw(ls = ", companion2.escapeTime(logMessage.getStr1()), ", aod = ", companion2.escapeTime(logMessage.getStr2()), ")");
            case 3:
                ClockLogger.Companion companion3 = ClockLogger.Companion;
                return Bundler$$ExternalSyntheticOutline0.m("onTimeFormatChanged(", logMessage.getStr1(), ")");
            case 4:
                ClockLogger.Companion companion4 = ClockLogger.Companion;
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", ExifInterface$$ExternalSyntheticOutline1.m("updateAxes(LS = ", str1, ", AOD = ", str2, ", isAnimated="), logMessage.getBool1());
            case 5:
                ClockLogger.Companion companion5 = ClockLogger.Companion;
                return Bundler$$ExternalSyntheticOutline0.m("onLocaleChanged(", logMessage.getStr1(), ")");
            case 6:
                ClockLogger.Companion companion6 = ClockLogger.Companion;
                return Bundler$$ExternalSyntheticOutline0.m("onTimeZoneChanged(", logMessage.getStr1(), ")");
            case 7:
                return ClockLogger.setVisibility$lambda$14(logMessage);
            default:
                return ClockLogger.setAlpha$lambda$16(logMessage);
        }
    }
}
