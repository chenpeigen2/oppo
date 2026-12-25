package com.android.systemui.media.controls.ui.controller;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class MediaCarouselControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                long long1 = logMessage.getLong1();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "media frame(", str1, "), width: ", " height: ");
                sbM4621m.append(int2);
                sbM4621m.append(", location:");
                sbM4621m.append(long1);
                return sbM4621m.toString();
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("removing player ", logMessage.getStr1(), ", by user ", logMessage.getBool1());
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("add player ", logMessage.getStr1(), ", active: ", logMessage.getBool1());
            case 3:
                int int12 = logMessage.getInt1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("media host visibility changed location=", int12, ", visible:", ", was:", bool1);
                sbM.append(bool2);
                return sbM.toString();
            case 4:
                return Bundler$$ExternalSyntheticOutline0.m("Potential memory leak: Removing control panel for ", logMessage.getStr1(), " from map without calling #onDestroy");
            case 5:
                String str12 = logMessage.getStr1();
                int int13 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                long long12 = logMessage.getLong1();
                StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int13, "media carousel(", str12, "), width: ", " height: ");
                sbM4621m2.append(int22);
                sbM4621m2.append(", location:");
                sbM4621m2.append(long12);
                return sbM4621m2.toString();
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("card visibility changed, isVisible: ", logMessage.getBool1(), ", index: ", logMessage.getInt1());
            case 7:
                return "hiding carousel";
            default:
                return "showing carousel";
        }
    }
}
