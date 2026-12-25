package com.android.systemui.statusbar.gesture;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SwipeUpGestureLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int int1;
        String str;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int1 = logMessage.getInt1();
                str = "Gesture finished; no swipe up gesture detected. Final y=";
                break;
            case 1:
                int1 = logMessage.getInt1();
                str = "Beginning gesture detection. y=";
                break;
            case 2:
                return "Input listening stopped ";
            case 3:
                int1 = logMessage.getInt1();
                str = "Gesture detected; notifying callbacks. y=";
                break;
            default:
                return "Input listening started ";
        }
        return ListPopupWindow$$ExternalSyntheticOutline0.m(int1, str);
    }
}
