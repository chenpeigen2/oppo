package com.oplus.systemui.statusbar;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class CommandQueueLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onSystemBarAttributesChanged displayId=", int1, int2, " appearance=", " packageName=");
                sbM.append(str1);
                return sbM.toString();
            case 1:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "abortTransient displayId=", " types=");
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("appTransitionPending displayId=", logMessage.getInt1(), " forced=", logMessage.getBool1());
            case 3:
                int int12 = logMessage.getInt1();
                long long1 = logMessage.getLong1();
                long long2 = logMessage.getLong2();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sb = new StringBuilder("appTransitionStarting displayId=");
                sb.append(int12);
                sb.append(" startTime=");
                sb.append(long1);
                DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, " duration=", long2, " forced=");
                sb.append(bool1);
                return sb.toString();
            case 4:
                int int13 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                boolean bool12 = logMessage.getBool1();
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("showTransient displayId=", int13, int22, " types=", " isGestureOnSystemBar=");
                sbM2.append(bool12);
                return sbM2.toString();
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "appTransitionCancelled displayId=");
        }
    }
}
