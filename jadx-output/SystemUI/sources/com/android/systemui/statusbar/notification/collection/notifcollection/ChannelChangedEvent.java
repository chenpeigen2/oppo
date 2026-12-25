package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.app.NotificationChannel;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ChannelChangedEvent extends NotifEvent {
    private final NotificationChannel channel;
    public final int modificationType;
    private final String pkgName;
    private final UserHandle user;

    public ChannelChangedEvent(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
        super("onNotificationChannelModified");
        this.pkgName = str;
        this.user = userHandle;
        this.channel = notificationChannel;
        this.modificationType = i;
    }

    public final String component1() {
        return this.pkgName;
    }

    public final UserHandle component2() {
        return this.user;
    }

    public final NotificationChannel component3() {
        return this.channel;
    }

    public final ChannelChangedEvent copy(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
        return new ChannelChangedEvent(str, userHandle, notificationChannel, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifEvent
    public void dispatchToListener(NotifCollectionListener notifCollectionListener) {
        notifCollectionListener.onNotificationChannelModified(this.pkgName, this.user, this.channel, this.modificationType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelChangedEvent)) {
            return false;
        }
        ChannelChangedEvent channelChangedEvent = (ChannelChangedEvent) obj;
        return Intrinsics.areEqual(this.pkgName, channelChangedEvent.pkgName) && Intrinsics.areEqual(this.user, channelChangedEvent.user) && Intrinsics.areEqual(this.channel, channelChangedEvent.channel) && this.modificationType == channelChangedEvent.modificationType;
    }

    public final NotificationChannel getChannel() {
        return this.channel;
    }

    public final int getModificationType() {
        return this.modificationType;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final int hashCode() {
        return Integer.hashCode(this.modificationType) + ((this.channel.hashCode() + ((this.user.hashCode() + (this.pkgName.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "ChannelChangedEvent(pkgName=" + this.pkgName + ", user=" + this.user + ", channel=" + this.channel + ", modificationType=" + this.modificationType + ")";
    }
}
