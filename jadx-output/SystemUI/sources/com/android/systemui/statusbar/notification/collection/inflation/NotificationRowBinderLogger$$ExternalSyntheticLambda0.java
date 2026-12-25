package com.android.systemui.statusbar.notification.collection.inflation;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowBinderLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CursorUtil$$ExternalSyntheticOutline0.m("requesting rebind for ", logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("rebind complete for ", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("inflating row for ", logMessage.getStr1());
            case 3:
                return CursorUtil$$ExternalSyntheticOutline0.m("updating row for ", logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2());
            case 4:
                return CursorUtil$$ExternalSyntheticOutline0.m("creating row for ", logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2());
            case 5:
                return Bundler$$ExternalSyntheticOutline0.m("not releasing views for ", logMessage.getStr1(), ": row doesn't exist");
            case 6:
                return FileProvider$$ExternalSyntheticOutline0.m("inflated row for ", logMessage.getStr1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("releasing views for ", logMessage.getStr1());
        }
    }
}
