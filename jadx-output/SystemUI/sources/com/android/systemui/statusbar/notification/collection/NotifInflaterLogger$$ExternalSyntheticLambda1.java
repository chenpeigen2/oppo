package com.android.systemui.statusbar.notification.collection;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotifInflaterLogger$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CursorUtil$$ExternalSyntheticOutline0.m("exception inflating views for ", logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2());
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("inflating views for ", logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2());
            case 2:
                return CursorUtil$$ExternalSyntheticOutline0.m("rebinding views for ", logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("aborting inflation for ", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("aborted task to abort inflation for ", logMessage.getStr1());
            case 5:
                return FileProvider$$ExternalSyntheticOutline0.m("rebound views for ", logMessage.getStr1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("inflated views for ", logMessage.getStr1());
        }
    }
}
