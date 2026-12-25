package com.android.systemui.qs.tiles.base.shared.logging;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.StatusBarState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSTileLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "tile data initial update";
            case 1:
                String str1 = logMessage.getStr1();
                str1.getClass();
                return str1;
            case 2:
                return "tile data force update";
            case 3:
                return "user action delivered to the service";
            case 4:
                String str12 = logMessage.getStr1();
                String string = StatusBarState.toString(logMessage.getInt1());
                return KeyguardLogger$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("tile ", str12, ": statusBarState=", string, ", hasState="), logMessage.getBool1(), ", hasData=", logMessage.getBool2());
            case 5:
                return Fragment$5$$ExternalSyntheticOutline0.m(logMessage.getStr2(), ", data=", logMessage.getStr3(), ExifInterface$$ExternalSyntheticOutline1.m("tile ", logMessage.getStr1(), " pipeline: statusBarState=", StatusBarState.toString(logMessage.getInt1()), ", state="));
            case 6:
                return CursorUtil$$ExternalSyntheticOutline0.m("tile state update: state=", logMessage.getStr1(), ", data=", logMessage.getStr2());
            case 7:
                return Bundler$$ExternalSyntheticOutline0.m("tile ", logMessage.getStr1(), ": rejected by falsing");
            default:
                String str13 = logMessage.getStr1();
                str13.getClass();
                return str13;
        }
    }
}
