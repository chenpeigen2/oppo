package com.android.systemui.statusbar.notification.headsup;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                boolean bool2 = logMessage.getBool2();
                String str2 = logMessage.getStr2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("update notification ", str1, ". hasEntry: ", bool2, ". requestedPinnedStatus: ");
                sbM.append(str2);
                return sbM.toString();
            case 1:
                String str12 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                String str22 = logMessage.getStr2();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("request: update notification ", str12, ". hasEntry: ", bool1, ". requestedPinnedStatus: ");
                sbM2.append(str22);
                return sbM2.toString();
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("package snoozed ", logMessage.getStr1());
            case 3:
                return CursorUtil$$ExternalSyntheticOutline0.m("[AC] ", logMessage.getStr1(), " ", logMessage.getStr2());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("request: unpin entry ", logMessage.getStr1());
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("request: show notification ", logMessage.getStr1(), ". isFromUserOpenAction=", logMessage.getBool1());
            case 6:
                String str13 = logMessage.getStr1();
                return DebugInfo$$ExternalSyntheticOutline0.m(SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "reschedule auto remove of ", str13, " in "), " ms reason: ", logMessage.getStr2());
            case 7:
                String str14 = logMessage.getStr1();
                boolean bool12 = logMessage.getBool1();
                String str23 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sb = new StringBuilder();
                sb.append(str14);
                sb.append("\n=> AC[enabled:");
                sb.append(bool12);
                sb.append("] update: ");
                sb.append(str23);
                return DebugInfo$$ExternalSyntheticOutline0.m(sb, "\n=> ", str3);
            case 8:
                return logMessage.getStr2() + " => set entry pinned " + logMessage.getStr1() + " pinned: " + logMessage.getStr3();
            case 9:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("show notification ", logMessage.getStr1(), ". isFromUserOpenAction=", logMessage.getBool1());
            case 10:
                return CursorUtil$$ExternalSyntheticOutline0.m("NotificationEntry mismatch in ", logMessage.getStr1(), " for key ", logMessage.getStr2());
            case 11:
                return FileProvider$$ExternalSyntheticOutline0.m("[AC] dropped:\n ", logMessage.getStr1());
            case 12:
                String str15 = logMessage.getStr1();
                boolean bool13 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                String str24 = logMessage.getStr2();
                StringBuilder sbM3 = KeyguardLogger$$ExternalSyntheticOutline0.m("remove notification ", str15, " releaseImmediately: ", bool13, " isWaiting: ");
                sbM3.append(bool22);
                sbM3.append(" reason: ");
                sbM3.append(str24);
                return sbM3.toString();
            case 13:
                return Bundler$$ExternalSyntheticOutline0.m("notification removed ", logMessage.getStr1(), " ");
            case 14:
                String str16 = logMessage.getStr1();
                boolean bool14 = logMessage.getBool1();
                String str25 = logMessage.getStr2();
                StringBuilder sbM4 = KeyguardLogger$$ExternalSyntheticOutline0.m("update entry ", str16, " updatePostTime: ", bool14, " reason: ");
                sbM4.append(str25);
                return sbM4.toString();
            case 15:
                return FileProvider$$ExternalSyntheticOutline0.m("remove entry after expand: ", logMessage.getStr1());
            case 16:
                String str17 = logMessage.getStr1();
                return DebugInfo$$ExternalSyntheticOutline0.m(SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "schedule auto remove of ", str17, " in "), " ms reason: ", logMessage.getStr2());
            case 17:
                String str18 = logMessage.getStr1();
                boolean bool15 = logMessage.getBool1();
                String str26 = logMessage.getStr2();
                String str32 = logMessage.getStr3();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str18);
                sb2.append("\n=> AC[enabled:");
                sb2.append(bool15);
                sb2.append("] delete: ");
                sb2.append(str26);
                return DebugInfo$$ExternalSyntheticOutline0.m(sb2, "\n=> ", str32);
            case 18:
                return CursorUtil$$ExternalSyntheticOutline0.m("remove notification ", logMessage.getStr1(), " when headsUpEntry is null, reason: ", logMessage.getStr2());
            case 19:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "snooze length changed: ", "ms");
            case 20:
                return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), " ", logMessage.getStr3(), ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage.getInt1(), "[AC] ", logMessage.getStr1(), " | ", " ms | "));
            case 21:
                return FileProvider$$ExternalSyntheticOutline0.m("package unsnoozed ", logMessage.getStr1());
            case 22:
                return FileProvider$$ExternalSyntheticOutline0.m("Add to next: ", logMessage.getStr1());
            case 23:
                return FileProvider$$ExternalSyntheticOutline0.m("unpin entry ", logMessage.getStr1());
            case 24:
                return FileProvider$$ExternalSyntheticOutline0.m("remove entry after reorder allowed: ", logMessage.getStr1());
            case 25:
                return DozeLogger$$ExternalSyntheticOutline0.m("has pinned notification changed to ", ", status=", logMessage.getStr1(), logMessage.getBool1());
            case 26:
                return FileProvider$$ExternalSyntheticOutline0.m("package snoozed when queried ", logMessage.getStr1());
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("cancel auto remove of ", logMessage.getStr1(), " reason: ", logMessage.getStr2());
        }
    }
}
