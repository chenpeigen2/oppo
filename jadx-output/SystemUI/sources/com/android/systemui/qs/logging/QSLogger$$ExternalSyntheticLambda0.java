package com.android.systemui.qs.logging;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QSLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QSLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), ". TileState=", logMessage.getStr3(), ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile secondary clicked. StatusBarState="));
            case 1:
                return DebugInfo$$ExternalSyntheticOutline0.m(ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage.getInt1(), "[", logMessage.getStr1(), "] mLastTileState=", ", Callback="), logMessage.getStr2(), ".");
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("[", logMessage.getStr1(), "] Tile added");
            case 3:
                return CursorUtil$$ExternalSyntheticOutline0.m("[", logMessage.getStr1(), "] Tile state=", logMessage.getStr2());
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m("change tile layout: ", logMessage.getStr1(), " horizontal=", logMessage.getBool1(), " (was "), logMessage.getBool2(), "), force? ", logMessage.getBool3());
            case 5:
                String str1 = logMessage.getStr1();
                int int2 = logMessage.getInt2();
                String str = "undefined";
                String str2 = int2 != 1 ? int2 != 2 ? "undefined" : "land" : "port";
                int int1 = logMessage.getInt1();
                String str3 = int1 != 1 ? int1 != 2 ? "undefined" : "land" : "port";
                int long1 = (int) logMessage.getLong1();
                String str4 = long1 != 16 ? long1 != 32 ? "undefined" : "long" : "notlong";
                int long2 = (int) logMessage.getLong2();
                if (long2 == 16) {
                    str = "notlong";
                } else if (long2 == 32) {
                    str = "long";
                }
                boolean bool2 = logMessage.getBool2();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("config change: ", str1, " orientation=", str2, " (was ");
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str3, "), screen layout=", str4, " (was ");
                DeviceSettingItem$$ExternalSyntheticOutline0.m(str, "), splitShade=", " (was ", sbM, bool2);
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, bool1);
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onViewAttached: ", logMessage.getStr1(), " orientation ", logMessage.getInt1());
            case 7:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onViewDetached: ", logMessage.getStr1(), " orientation ", logMessage.getInt1());
            case 8:
                return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(logMessage.getStr1(), " visibility: ", logMessage.getStr2());
            case 9:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                int int12 = logMessage.getInt1();
                String str32 = logMessage.getStr3();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("[", str12, "] Tile updated. Label=", str22, ". State=");
                sbM2.append(int12);
                sbM2.append(". Icon=");
                sbM2.append(str32);
                sbM2.append(".");
                return sbM2.toString();
            case 10:
                String str13 = logMessage.getStr1();
                int int13 = logMessage.getInt1();
                boolean bool12 = logMessage.getBool1();
                int int22 = logMessage.getInt2();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int13, "[", str13, "] state=", ", disabledByPolicy=");
                sbM4621m.append(bool12);
                sbM4621m.append(", color=");
                sbM4621m.append(int22);
                sbM4621m.append(".");
                return sbM4621m.toString();
            case 11:
                return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), ". TileState=", logMessage.getStr3(), ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile long clicked. StatusBarState="));
            case 12:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Adding ", logMessage.getStr1(), " to page number ", logMessage.getInt1());
            case 13:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile handling click.");
            case 14:
                boolean bool13 = logMessage.getBool1();
                String str14 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                StringBuilder sbM3 = AuthenticationResultModel$$ExternalSyntheticOutline0.m("Tiles listening=", " in ", str14, bool13, ". ");
                sbM3.append(str23);
                return sbM3.toString();
            case 15:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile handling secondary click.");
            case 16:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("[", logMessage.getStr1(), "] Tile listening=", logMessage.getBool1());
            case 17:
                return CursorUtil$$ExternalSyntheticOutline0.m("[", logMessage.getStr1(), "] Tile destroyed. Reason: ", logMessage.getStr2());
            case 18:
                return logMessage.getStr1() + " expanded=" + logMessage.getBool1();
            case 19:
                return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), ". TileState=", logMessage.getStr3(), ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile clicked. StatusBarState="));
            case 20:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile handling long click.");
            default:
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Distributing tiles: [tilesPerPageCount=", logMessage.getInt1(), logMessage.getInt2(), "] [totalTilesCount=", "]");
        }
    }
}
