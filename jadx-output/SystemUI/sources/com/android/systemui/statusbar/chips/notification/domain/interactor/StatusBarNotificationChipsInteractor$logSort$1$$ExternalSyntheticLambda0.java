package com.android.systemui.statusbar.chips.notification.domain.interactor;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NotificationChipModel notificationChipModel = (NotificationChipModel) obj;
                String key = notificationChipModel.getKey();
                Long lastAppVisibleTime = notificationChipModel.getLastAppVisibleTime();
                long creationTime = notificationChipModel.getCreationTime();
                StringBuilder sb = new StringBuilder("{key=");
                sb.append(key);
                sb.append(". lastVisibleAppTime=");
                sb.append(lastAppVisibleTime);
                sb.append(". creationTime=");
                return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(creationTime, "}", sb);
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Sorted notif chips: ", ((LogMessage) obj).getStr1());
            default:
                return Bundler$$ExternalSyntheticOutline0.m("Attempted to remove ", ((LogMessage) obj).getStr1(), " from interactor map but it wasn't present");
        }
    }
}
