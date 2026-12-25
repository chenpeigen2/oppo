package com.android.systemui.statusbar.notification;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.StatusBarState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return OplusLockIconView$$ExternalSyntheticOutline0.m("setWakingUp(wakingUp=", ")", logMessage.getBool1());
            case 1:
                return "setVisibilityAmount(" + logMessage.getDouble1() + ")";
            case 2:
                return "setDozeAmountOverride(dozing=" + logMessage.getBool1() + ", source=\"" + logMessage.getStr1() + "\")";
            case 3:
                return "onDozeAmountChanged(linear=" + logMessage.getDouble1() + ", eased=" + logMessage.getStr2() + ")";
            case 4:
                return "setHideAmount(" + logMessage.getDouble1() + ")";
            case 5:
                double double1 = logMessage.getDouble1();
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String string = StatusBarState.toString(logMessage.getInt1());
                boolean bool1 = logMessage.getBool1();
                StringBuilder sb = new StringBuilder("updateDozeAmount() inputLinear=");
                sb.append(double1);
                sb.append(" hardOverride=");
                sb.append(str1);
                ConstraintWidget$$ExternalSyntheticOutline0.m(sb, " outputLinear=", str2, " state=", string);
                sb.append(" changed=");
                sb.append(bool1);
                return sb.toString();
            case 6:
                return FileProvider$$ExternalSyntheticOutline0.m("maybeClearHardDozeAmountOverrideHidingNotifs() ", logMessage.getStr1());
            case 7:
                double double12 = logMessage.getDouble1();
                boolean bool12 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                StringBuilder sb2 = new StringBuilder("onPanelExpansionChanged(");
                sb2.append(double12);
                sb2.append("): collapsedEnoughToHide: ");
                sb2.append(bool12);
                OplusLockIconView$$ExternalSyntheticOutline0.m(" -> ", ", canShowPulsingHuns: ", sb2, bool2, bool3);
                sb2.append(" -> ");
                sb2.append(bool4);
                return sb2.toString();
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("onStateChanged(newState=", StatusBarState.toString(logMessage.getInt1()), ") stored=", StatusBarState.toString(logMessage.getInt2()));
        }
    }
}
