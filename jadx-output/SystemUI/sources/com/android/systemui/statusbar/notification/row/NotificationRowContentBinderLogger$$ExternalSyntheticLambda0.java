package com.android.systemui.statusbar.notification.row;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowContentBinderLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("async task for ", str1, " got exception ", str2, IssueRecordingState.TAG_TITLE_DELIMITER);
                sbM.append(str3);
                return sbM.toString();
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("binding views ", NotificationRowContentBinderLogger.Companion.flagToString(logMessage.getInt1()), " for ", logMessage.getStr1());
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("not inflating ", logMessage.getStr1(), ": row was removed");
            case 3:
                String strFlagToString = NotificationRowContentBinderLogger.Companion.flagToString(logMessage.getInt1());
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("inflateSingleLineView, inflationFlags: ", strFlagToString, " for ", str12, ", type: ");
                sbM2.append(str22);
                return sbM2.toString();
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("aborted task to cancel binding ", logMessage.getStr1());
            case 5:
                return CursorUtil$$ExternalSyntheticOutline0.m("async task for ", logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2());
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("unbinding views ", NotificationRowContentBinderLogger.Companion.flagToString(logMessage.getInt1()), " for ", logMessage.getStr1());
        }
    }
}
