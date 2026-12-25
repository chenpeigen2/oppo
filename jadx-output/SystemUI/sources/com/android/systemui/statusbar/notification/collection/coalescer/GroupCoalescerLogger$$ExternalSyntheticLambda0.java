package com.android.systemui.statusbar.notification.collection.coalescer;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GroupCoalescerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "ms", ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage.getInt1(), "Emitting batch for group ", str1, " size=", " age="));
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("Modification of notif ", logMessage.getStr1(), " triggered early emit of batched group ", logMessage.getStr2());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("RankingMap is missing an entry for coalesced notification ", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("COALESCED: ", logMessage.getStr1());
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("Modification of notif ", logMessage.getStr1(), " triggered TIMEOUT emit of batched group ", logMessage.getStr2());
        }
    }
}
