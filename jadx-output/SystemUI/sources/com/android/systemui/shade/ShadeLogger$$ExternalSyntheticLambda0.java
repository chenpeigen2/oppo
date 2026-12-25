package com.android.systemui.shade;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShadeLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("NPVC mLastFlingWasExpanding set to: ", logMessage.getBool1());
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("qsExpandImmediate=", logMessage.getBool1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("New panel State: ", logMessage.getStr1());
            case 3:
                return "Split shade state changed: split shade ".concat(logMessage.getBool1() ? FrameLayoutTouchPassthrough.COL_CLIP_ENABLED : "disabled");
            case 4:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                long long1 = logMessage.getLong1();
                double double1 = logMessage.getDouble1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "QsTrackingNotStarted: downTime=", str1, ",initTouchY=", ",y=");
                sbM4621m.append(int2);
                sbM4621m.append(",h=");
                sbM4621m.append(long1);
                sbM4621m.append(",slop=");
                sbM4621m.append(double1);
                sbM4621m.append(",qsExpanded=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(",keyguardShowing=", ",qsExpansion=", sbM4621m, bool1, bool2);
                sbM4621m.append(bool3);
                return sbM4621m.toString();
            case 5:
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                int int12 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                boolean bool32 = logMessage.getBool3();
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("Setting keyguard status bar visibility to: ", ", isOnAod: ", "oldShadeState: ", bool12, bool22);
                RectList$$ExternalSyntheticOutline0.m(int12, int22, ", newShadeState: ", ",animatingUnlockedShadeToKeyguardBypass: ", sbM);
                sbM.append(bool32);
                return sbM.toString();
            case 6:
                boolean bool13 = logMessage.getBool1();
                boolean bool23 = logMessage.getBool2();
                boolean bool33 = logMessage.getBool3();
                StringBuilder sbM2 = TextFieldImplKt$$ExternalSyntheticOutline0.m("NPVC not intercepting touch, instantExpanding: ", ", !notificationsDragEnabled: ", ", touchDisabled: ", bool13, bool23);
                sbM2.append(bool33);
                return sbM2.toString();
            case 7:
                return "onQsIntercept: move action, QS tracking enabled. h = " + logMessage.getDouble1();
            case 8:
                boolean bool14 = logMessage.getBool1();
                boolean bool24 = logMessage.getBool2();
                boolean bool34 = logMessage.getBool3();
                StringBuilder sbM3 = TextFieldImplKt$$ExternalSyntheticOutline0.m("QS expansion not enabled expansionEnabledPolicy: ", ", expansionEnabledAmbient: ", ",remoteInputActive: ", bool14, bool24);
                sbM3.append(bool34);
                return sbM3.toString();
            case 9:
                String str12 = logMessage.getStr1();
                long long12 = logMessage.getLong1();
                long long2 = logMessage.getLong2();
                double double12 = logMessage.getDouble1();
                int int13 = logMessage.getInt1();
                int int23 = logMessage.getInt2();
                return str12 + "\neventTime=" + long12 + ",downTime=" + long2 + ",y=" + double12 + ",action=" + int13 + ",statusBarState=" + (int23 != 0 ? int23 != 1 ? int23 != 2 ? ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt2(), "UNKNOWN:") : "SHADE_LOCKED" : "KEYGUARD" : "SHADE");
            case 10:
                return "hasVibratedOnOpen=" + logMessage.getBool1() + ", expansionFraction=" + logMessage.getDouble1();
            case 11:
                long long13 = logMessage.getLong1();
                long long22 = logMessage.getLong2();
                int int14 = logMessage.getInt1();
                double double13 = logMessage.getDouble1();
                boolean bool15 = logMessage.getBool1();
                boolean bool25 = logMessage.getBool2();
                StringBuilder sbM4 = TimerSpan$$ExternalSyntheticOutline0.m(long13, "NPVC flingExpands called with vel: ", ", vectorVel: ");
                sbM4.append(long22);
                sbM4.append(", interactionType: ");
                sbM4.append(int14);
                sbM4.append(", minVelocityPxPerSecond: ");
                sbM4.append(double13);
                sbM4.append(" expansionOverHalf: ");
                return KeyguardLogger$$ExternalSyntheticOutline0.m(sbM4, bool15, ", allowExpandForSmallExpansion: ", bool25);
            case 12:
                return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("NSWVC: touch not dispatched: isTrackingBarGesture: ", ", isExpandAnimationRunning: ", logMessage.getBool1(), logMessage.getBool2());
            case 13:
                boolean bool16 = logMessage.getBool1();
                boolean bool26 = logMessage.getBool2();
                boolean bool35 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                String str13 = logMessage.getStr1();
                StringBuilder sbM5 = TextFieldImplKt$$ExternalSyntheticOutline0.m("CentralSurfaces updateNotificationPanelTouchState set disabled to: ", "\nisGoingToSleep: ", ", !shouldControlScreenOff: ", bool16, bool26);
                KeyguardLogger$$ExternalSyntheticOutline0.m(",!mDeviceInteractive: ", ", !isPulsing: ", sbM5, bool35, bool4);
                sbM5.append(str13);
                return sbM5.toString();
            case 14:
                return logMessage.getStr1() + "; force=" + logMessage.getBool1() + "; expand=" + logMessage.getBool2();
            case 15:
                return logMessage.getStr1() + ": eventTime=" + logMessage.getLong1() + ",downTime=" + logMessage.getLong2() + ",action=" + logMessage.getInt1() + ",class=" + logMessage.getInt2();
            case 16:
                boolean bool17 = logMessage.getBool1();
                boolean bool27 = logMessage.getBool2();
                boolean bool36 = logMessage.getBool3();
                StringBuilder sbM6 = TextFieldImplKt$$ExternalSyntheticOutline0.m("PulsingGestureListener#onSingleTapUp all of this must true for single tap to be detected: isDozing: ", ", singleTapEnabled: ", ", isNotDocked: ", bool17, bool27);
                sbM6.append(bool36);
                return sbM6.toString();
            case 17:
                return logMessage.getStr1() + "; mPanelClosedOnDown=" + logMessage.getBool1() + "; mExpandedFraction=" + logMessage.getDouble1();
            case 18:
                return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("PulsingGestureListener#onSingleTapUp all of this must true for single tap to be detected: proximityIsNotNear: ", ", isNotFalseTap: ", logMessage.getBool1(), logMessage.getBool2());
            default:
                return logMessage.getStr1() + " qsExpanded=" + logMessage.getBool1() + ",qsMinExpansionHeight=" + logMessage.getInt1() + ",qsMaxExpansionHeight=" + logMessage.getInt2() + ",stackScrollerOverscrolling=" + logMessage.getBool2() + ",qsAnimatorExpand=" + logMessage.getBool3() + ",animatingQs=" + logMessage.getLong1();
        }
    }
}
