package com.android.systemui.statusbar.notification.stack;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotificationStackScrollLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("addTransientRowToNssl from onViewRemovedInternal: childKey: ", logMessage.getStr1());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("removeTransientRow from NSSL: childKey: ", logMessage.getStr1());
            case 2:
                return CursorUtil$$ExternalSyntheticOutline0.m("heads up animation skipped: key: ", logMessage.getStr1(), " reason: ", logMessage.getStr2());
            case 3:
                String str2 = logMessage.getStr2();
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("onSwipeBegin from ", str2, ": childKey = ", str1, " -- clearAllInProgress:");
                sbM.append(bool1);
                return sbM.toString();
            case 4:
                return CursorUtil$$ExternalSyntheticOutline0.m("heads up animation added: ", logMessage.getStr1(), " with type ", logMessage.getStr2());
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("childHeightUpdated: childKey: ", logMessage.getStr1(), " -- needsAnimation: ", logMessage.getBool1());
            case 6:
                return CursorUtil$$ExternalSyntheticOutline0.m("addTransientChildToContainer from onViewRemovedInternal: childKey: ", logMessage.getStr1(), " -- containerKey: ", logMessage.getStr2());
            case 7:
                int int1 = logMessage.getInt1();
                boolean bool12 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                String str12 = logMessage.getStr1();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("handleEmptySpaceClick: statusBarState: ", int1, " isTouchAClick: ", " isTouchBelowNotification: ", bool12);
                sbM2.append(bool2);
                sbM2.append(" motionEvent: ");
                sbM2.append(str12);
                return sbM2.toString();
            case 8:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("addTransientRow to NSSL: childKey: ", logMessage.getStr1(), " -- index: ", logMessage.getInt1());
            case 9:
                return CursorUtil$$ExternalSyntheticOutline0.m("addTransientRowTo unhandled ViewGroup from onViewRemovedInternal: childKey: ", logMessage.getStr1(), " -- ViewGroup: ", logMessage.getStr2());
            case 10:
                return NotificationStackScrollLogger.setMaxDisplayedNotifications$lambda$27(logMessage);
            case 11:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("removeSwipedOutView from NSSL: childKey = ", logMessage.getStr1(), " -- clearAllInProgress:", logMessage.getBool1());
            case 12:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("addSwipedOutView from NSSL: childKey = ", logMessage.getStr1(), " -- clearAllInProgress:", logMessage.getBool1());
            case 13:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onChildDismissed from NSSL: childKey = ", logMessage.getStr1(), " -- clearAllInProgress:", logMessage.getBool1());
            case 14:
                String str22 = logMessage.getStr2();
                String str13 = logMessage.getStr1();
                boolean bool13 = logMessage.getBool1();
                StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("onSwipeEnd from ", str22, ": childKey = ", str13, " -- clearAllInProgress:");
                sbM3.append(bool13);
                return sbM3.toString();
            case 15:
                boolean bool14 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                return KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("updateSensitivenessWithAnimation from NSSL: shouldAnimate=", " isSensitive(hideSensitive)=", " isSensitiveContentProtectionActive=", bool14, bool22), logMessage.getBool3(), " isAnyProfilePublic=", logMessage.getBool4());
            case 16:
                String str14 = logMessage.getStr1();
                boolean bool15 = logMessage.getBool1();
                boolean bool23 = logMessage.getBool2();
                StringBuilder sbM4 = KeyguardLogger$$ExternalSyntheticOutline0.m("onChildNotDismissed (ERROR) childKey = ", str14, " -- animationCancelled:", bool15, " -- viewWasRemoved:");
                sbM4.append(bool23);
                return sbM4.toString();
            case 17:
                return CursorUtil$$ExternalSyntheticOutline0.m("transientNotificationRowTraversalCleaned: key: ", logMessage.getStr1(), " reason: ", logMessage.getStr2());
            default:
                String str15 = logMessage.getStr1();
                boolean bool16 = logMessage.getBool1();
                boolean bool24 = logMessage.getBool2();
                StringBuilder sbM5 = KeyguardLogger$$ExternalSyntheticOutline0.m("HUN animation skipped for unexpected hun state: key: ", str15, " expected: ", bool16, " actual: ");
                sbM5.append(bool24);
                return sbM5.toString();
        }
    }
}
