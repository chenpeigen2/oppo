package com.android.systemui.statusbar.phone.fragment;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class CollapsedStatusBarFragmentLogger$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CursorUtil$$ExternalSyntheticOutline0.m("pkg: ", logMessage.getStr1(), " hide notification icon reason: ", logMessage.getStr2());
            default:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                String str = logMessage.getInt1() == 1 ? "true" : "false";
                boolean bool4 = logMessage.getBool4();
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("New visibilities calculated internally. showClock=", " showNotificationIcons=", " showPrimaryOngoingActivityChip=", bool1, bool2);
                DeviceItem$$ExternalSyntheticOutline0.m(" showSecondaryOngoingActivityChip=", str, "showSystemInfo=", sbM, bool3);
                sbM.append(bool4);
                return sbM.toString();
        }
    }
}
