package com.android.systemui.statusbar.notification.collection.listbuilder;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.db.CommunalWidgetItem$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShadeListBuilderLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Fragment$5$$ExternalSyntheticOutline0.m(" (staying at ", logMessage.getStr2(), ")", CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Suppressing section change to ", logMessage.getStr1()));
            case 1:
                return Fragment$5$$ExternalSyntheticOutline0.m("' no longer suppressed; replaced parent '", logMessage.getStr2(), "'", CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Change of parent to '", logMessage.getStr1()));
            case 2:
                return Fragment$5$$ExternalSyntheticOutline0.m(" {", logMessage.getStr1(), "}", CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ") ", (logMessage.getStr2() != null || logMessage.getStr3() == null) ? (logMessage.getStr2() == null || logMessage.getStr3() != null) ? (logMessage.getStr2() == null && logMessage.getStr3() == null) ? "MODIFIED (DETACHED)" : "MODIFIED (ATTACHED)" : "DETACHED" : "ATTACHED"));
            case 3:
                if (logMessage.getStr1() != null) {
                    return DebugInfo$$ExternalSyntheticOutline0.m(CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Section changed: ", logMessage.getStr1()), " -> ", logMessage.getStr2());
                }
                return "(Build " + logMessage.getLong1() + ")     Section assigned: " + logMessage.getStr2();
            case 4:
                return DebugInfo$$ExternalSyntheticOutline0.m(CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Promoter changed: ", logMessage.getStr1()), " -> ", logMessage.getStr2());
            case 5:
                long long1 = logMessage.getLong1();
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(long1, "(Build ", ") Duplicate summary for group \"", str1);
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, "\": \"", str2, "\" vs. \"", str3);
                sbM.append("\"");
                return sbM.toString();
            case 6:
                return "Suppressing pipeline run during animation.";
            case 7:
                return "(Build " + logMessage.getLong1() + ") Build complete (" + logMessage.getInt1() + " top-level entries, " + logMessage.getInt2() + " children, " + logMessage.getLong2() + " bundled, " + ((int) logMessage.getDouble1()) + " bundled children) enforcedVisualStability=" + logMessage.getBool1();
            case 8:
                return DebugInfo$$ExternalSyntheticOutline0.m(CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Filter changed: ", logMessage.getStr1()), " -> ", logMessage.getStr2());
            case 9:
                return "(Build " + logMessage.getLong1() + ") Duplicate top-level key: " + logMessage.getStr1();
            case 10:
                return FileProvider$$ExternalSyntheticOutline0.m("Request received from NotifCollection for ", logMessage.getStr1());
            case 11:
                return "(empty list)";
            case 12:
                return Fragment$5$$ExternalSyntheticOutline0.m("' suppressed; keeping parent '", logMessage.getStr2(), "'", CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Change of parent to '", logMessage.getStr1()));
            case 13:
                return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), "\" because ", logMessage.getStr3(), ExifInterface$$ExternalSyntheticOutline1.m("Invalidated while ", PipelineState.getStateName(logMessage.getInt1()), " by ", logMessage.getStr1(), " \""));
            case 14:
                if (logMessage.getStr1() == null && logMessage.getStr2() != null) {
                    StringBuilder sbM2 = CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Parent is {", logMessage.getStr2());
                    sbM2.append("}");
                    return sbM2.toString();
                }
                if (logMessage.getStr1() == null || logMessage.getStr2() != null) {
                    return Fragment$5$$ExternalSyntheticOutline0.m("} -> {", logMessage.getStr2(), "}", CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Reparent: {", logMessage.getStr1()));
                }
                StringBuilder sbM3 = CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Parent was {", logMessage.getStr1());
                sbM3.append("}");
                return sbM3.toString();
            case 15:
                return DebugInfo$$ExternalSyntheticOutline0.m(CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Pruned reason changed: ", logMessage.getStr1()), " -> ", logMessage.getStr2());
            default:
                StringBuilder sbM4 = CommunalWidgetItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "(Build ", ")     Group pruning suppressed; keeping parent '", logMessage.getStr1());
                sbM4.append("'");
                return sbM4.toString();
        }
    }
}
