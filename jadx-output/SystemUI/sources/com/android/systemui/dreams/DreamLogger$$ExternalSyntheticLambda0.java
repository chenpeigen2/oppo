package com.android.systemui.dreams;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class DreamLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DreamLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Remove dream complication: ", logMessage.getStr1());
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Dream overlay active: ", logMessage.getBool1());
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Dream overlay enabled: ", logMessage.getBool1());
            case 3:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Low light mode active: ", logMessage.getBool1());
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Dream overlay has Assistant attention: ", logMessage.getBool1());
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Dream overlay should show complications: ", logMessage.getBool1());
            case 6:
                return FileProvider$$ExternalSyntheticOutline0.m("Add dream complication: ", logMessage.getStr1());
            case 7:
                return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getBool1() ? "Showing" : "Hiding", " dream status bar item: ");
            case 8:
                return CursorUtil$$ExternalSyntheticOutline0.m("Ignore adding complication, reason: ", logMessage.getStr1(), ", complication: ", logMessage.getStr2());
            case 9:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Dream overlay status bar visible: ", logMessage.getBool1());
            case 10:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Available complication types: ");
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("Ignore removing complication, reason: ", logMessage.getStr1(), ", complication: ", logMessage.getStr2());
        }
    }
}
