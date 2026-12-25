package com.android.systemui.qs.pipeline.shared.logging;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedUpgrade;
import com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedUpgradeKt;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class QSPipelineLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LogMessage logMessage = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("Restore ", logMessage.getStr2(), " processed by ", logMessage.getStr1());
            case 1:
                LogMessage logMessage2 = (LogMessage) obj;
                int int1 = logMessage2.getInt1();
                String str1 = logMessage2.getStr1();
                String str2 = logMessage2.getStr2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(int1, "Restored settings data for user ", "\n\tRestored tiles: ", str1, "\n\tRestored auto added tiles: ");
                sbM.append(str2);
                return sbM.toString();
            case 2:
                LogMessage logMessage3 = (LogMessage) obj;
                String str12 = logMessage3.getStr1();
                int int12 = logMessage3.getInt1();
                String str22 = logMessage3.getStr2();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int12, "Processing ", str12, " for user ", "\nNew list: ");
                sbM4621m.append(str22);
                return sbM4621m.toString();
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Injected upgrades: ", ((LogMessage) obj).getStr1());
            case 4:
                return CustomTileAddedUpgradeKt.describe((CustomTileAddedUpgrade) obj);
            case 5:
                return Bundler$$ExternalSyntheticOutline0.m("Tile ", ((LogMessage) obj).getStr1(), " ignored as it was already destroyed.");
            case 6:
                return Bundler$$ExternalSyntheticOutline0.m("Tile ", ((LogMessage) obj).getStr1(), " not found in factory");
            case 7:
                LogMessage logMessage4 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Tile ", logMessage4.getStr1(), " marked as auto-added for user ", logMessage4.getInt1());
            case 8:
                LogMessage logMessage5 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Error performing upgrade ", logMessage5.getStr1(), " for user ", logMessage5.getInt1());
            case 9:
                LogMessage logMessage6 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Auto add tiles parsed for user ", logMessage6.getInt1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage6.getStr1());
            case 10:
                LogMessage logMessage7 = (LogMessage) obj;
                int int13 = logMessage7.getInt1();
                String str13 = logMessage7.getStr1();
                String str23 = logMessage7.getStr2();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m(int13, "Tiles restored and reconciled for user: ", "\nWas: ", str13, "\nSet to: ");
                sbM2.append(str23);
                return sbM2.toString();
            case 11:
                LogMessage logMessage8 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Tiles kept for not installed packages for user ", logMessage8.getInt1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage8.getStr1());
            case 12:
                LogMessage logMessage9 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("User changed to ", logMessage9.getInt1(), " for tile ", logMessage9.getStr1());
            case 13:
                LogMessage logMessage10 = (LogMessage) obj;
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage10.getInt2(), logMessage10.getInt1(), "Starting upgrade ", " for user ");
            case 14:
                return "Using retail tiles";
            case 15:
                LogMessage logMessage11 = (LogMessage) obj;
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage11.getInt2(), logMessage11.getInt1(), "Finished upgrade ", " for user ");
            case 16:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "UserTileSpecRepository created for user ");
            case 17:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "Restored from single intent after user setup complete for user ");
            case 18:
                LogMessage logMessage12 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Internet tile migrated in restore for user ", logMessage12.getInt1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage12.getStr1());
            case 19:
                LogMessage logMessage13 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Auto-add tiles reconciled for user ", logMessage13.getInt1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage13.getStr1());
            case 20:
                LogMessage logMessage14 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Internet tile migrated in loading from settings for user ", logMessage14.getInt1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage14.getStr1());
            case 21:
                LogMessage logMessage15 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Tile ", logMessage15.getStr1(), " unmarked as auto-added for user ", logMessage15.getInt1());
            case 22:
                LogMessage logMessage16 = (LogMessage) obj;
                String str14 = logMessage16.getStr1();
                int int14 = logMessage16.getInt1();
                int int2 = logMessage16.getInt2();
                String str24 = logMessage16.getStr2();
                StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int14, "Tile ", str14, " auto added for user ", " at position ");
                sbM4621m2.append(int2);
                sbM4621m2.append(" (");
                sbM4621m2.append(str24);
                sbM4621m2.append(")");
                return sbM4621m2.toString();
            case 23:
                return Bundler$$ExternalSyntheticOutline0.m("Tile ", ((LogMessage) obj).getStr1(), " created");
            case 24:
                LogMessage logMessage17 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Tile ", logMessage17.getStr1(), " auto removed for user ", logMessage17.getInt1());
            case 25:
                LogMessage logMessage18 = (LogMessage) obj;
                boolean bool1 = logMessage18.getBool1();
                int int15 = logMessage18.getInt1();
                String str15 = logMessage18.getStr1();
                StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m("Parsed tiles (default=", int15, ", user=", "): ", bool1);
                sbM3.append(str15);
                return sbM3.toString();
            default:
                LogMessage logMessage19 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("Tile ", logMessage19.getStr1(), " destroyed. Reason: ", logMessage19.getStr2());
        }
    }
}
