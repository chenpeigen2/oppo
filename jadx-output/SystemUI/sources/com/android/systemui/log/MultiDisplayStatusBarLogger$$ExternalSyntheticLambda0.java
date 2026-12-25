package com.android.systemui.log;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MultiDisplayStatusBarLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Failed to remove PrivacyDot window for corner ", logMessage.getStr1(), " on display ", " to WindowManager");
            case 1:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "StatusBar window added to WindowManager on display ");
            case 2:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Creating StatusBarRootView on display ");
            case 3:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "StatusBar failed to add window to WindowManager on invalid display ");
            case 4:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "StatusBarRootView added to window on display ");
            case 5:
                return CursorUtil$$ExternalSyntheticOutline0.m("Displays with system decorations changed. Previous displays: ", logMessage.getStr1(), ", Current displays: ", logMessage.getStr2());
            case 6:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "PrivacyDot window for corner ", logMessage.getStr1(), " on display ", " removed from WindowManager");
            case 7:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Failed to add PrivacyDot window for corner ", logMessage.getStr1(), " on display ", " to WindowManager");
            case 8:
                return FileProvider$$ExternalSyntheticOutline0.m("New displays with system decorations: ", logMessage.getStr1());
            case 9:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "PrivacyDot window for corner ", logMessage.getStr1(), " on display ", " added to WindowManager");
            case 10:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "StatusBar failed to remove window from WindowManager on invalid display ");
            case 11:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "StatusBar window removed from WindowManager on display ");
            case 12:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Creating and starting components for display ");
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "StatusBarRootView created on display ");
        }
    }
}
