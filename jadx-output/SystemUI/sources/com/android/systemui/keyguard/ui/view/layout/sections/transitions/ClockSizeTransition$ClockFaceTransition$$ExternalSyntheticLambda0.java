package com.android.systemui.keyguard.ui.view.layout.sections.transitions;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int i = ClockSizeTransition.ClockFaceTransition.$r8$clinit;
                return FileProvider$$ExternalSyntheticOutline0.m("Adding large clock views: ", logMessage.getStr1());
            case 1:
                ClockSizeTransition.SmartspaceMoveTransition.Companion companion = ClockSizeTransition.SmartspaceMoveTransition.Companion;
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Holding position of ");
            case 2:
                ClockSizeTransition.VisibilityBoundsTransition.Companion companion2 = ClockSizeTransition.VisibilityBoundsTransition.Companion;
                return FileProvider$$ExternalSyntheticOutline0.m("Failed to find smartspace equivalent target under ", logMessage.getStr1());
            case 3:
                ClockSizeTransition.VisibilityBoundsTransition.Companion companion3 = ClockSizeTransition.VisibilityBoundsTransition.Companion;
                return CursorUtil$$ExternalSyntheticOutline0.m("Couldn't create animator: startValues=", logMessage.getStr1(), "; endValues=", logMessage.getStr2());
            case 4:
                ClockSizeTransition.VisibilityBoundsTransition.Companion companion4 = ClockSizeTransition.VisibilityBoundsTransition.Companion;
                String str1 = logMessage.getStr1();
                ClockLogger.Companion companion5 = ClockLogger.Companion;
                String visText = companion5.getVisText(logMessage.getInt1());
                String visText2 = companion5.getVisText(logMessage.getInt2());
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Skipping no-op transition: ", str1, "; vis: ", visText, " -> ");
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, visText2, "; alpha: ", str2, "; bounds: ");
                return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str3, "; ");
            case 5:
                ClockSizeTransition.VisibilityBoundsTransition.Companion companion6 = ClockSizeTransition.VisibilityBoundsTransition.Companion;
                String str12 = logMessage.getStr1();
                ClockLogger.Companion companion7 = ClockLogger.Companion;
                String visText3 = companion7.getVisText(logMessage.getInt1());
                String visText4 = companion7.getVisText(logMessage.getInt2());
                String str22 = logMessage.getStr2();
                String str32 = logMessage.getStr3();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("transitioning: ", str12, "; vis: ", visText3, " -> ");
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM2, visText4, "; alpha: ", str22, "; bounds: ");
                return DebugInfo$$ExternalSyntheticOutline0.m(sbM2, str32, ";");
            default:
                ClockSizeTransition.VisibilityBoundsTransition.Companion companion8 = ClockSizeTransition.VisibilityBoundsTransition.Companion;
                String str13 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                int int1 = logMessage.getInt1();
                double double1 = logMessage.getDouble1();
                String visText5 = ClockLogger.Companion.getVisText(logMessage.getInt2());
                String str33 = logMessage.getStr3();
                StringBuilder sb = new StringBuilder();
                sb.append(str13);
                sb.append(IssueRecordingState.TAG_TITLE_DELIMITER);
                sb.append(str23);
                sb.append("; fract=");
                sb.append(int1);
                sb.append("%; alpha=");
                sb.append(double1);
                sb.append("; vis=");
                return FontRequest$$ExternalSyntheticOutline0.m(sb, visText5, "; bounds=", str33, ";");
        }
    }
}
