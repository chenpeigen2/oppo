package androidx.core.app;

import android.app.NotificationChannelGroup;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NotificationChannelGroupCompat {
    public List mChannels;
    public String mDescription;
    public String mId;
    public CharSequence mName;

    public List<NotificationChannelCompat> getChannels() {
        return this.mChannels;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getId() {
        return this.mId;
    }

    public CharSequence getName() {
        return this.mName;
    }

    public NotificationChannelGroup getNotificationChannelGroup() {
        NotificationChannelGroup notificationChannelGroup = new NotificationChannelGroup(this.mId, this.mName);
        notificationChannelGroup.setDescription(this.mDescription);
        return notificationChannelGroup;
    }
}
