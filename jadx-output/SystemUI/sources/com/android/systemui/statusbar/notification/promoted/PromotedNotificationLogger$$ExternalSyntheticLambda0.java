package com.android.systemui.statusbar.notification.promoted;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PromotedNotificationLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CursorUtil$$ExternalSyntheticOutline0.m("extraction failed: ", logMessage.getStr2(), " for ", logMessage.getStr1());
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("extraction succeeded: ", logMessage.getStr2(), " for ", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("binder skipped binding: ", logMessage.getStr1());
            case 3:
                return CursorUtil$$ExternalSyntheticOutline0.m("skeleton inflation failed: ", logMessage.getStr2(), " for ", logMessage.getStr1());
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("extraction skipped: ", logMessage.getStr2(), " for ", logMessage.getStr1());
        }
    }
}
