package com.android.systemui.statusbar.notification.row.shared;

import android.widget.RemoteViews;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NewRemoteViews {
    private final RemoteViews contracted;
    private final RemoteViews expanded;
    private final RemoteViews headsUp;
    private final RemoteViews minimizedGroupHeader;
    private final RemoteViews normalGroupHeader;

    /* renamed from: public, reason: not valid java name */
    private final RemoteViews f110public;

    public NewRemoteViews(RemoteViews remoteViews, RemoteViews remoteViews2, RemoteViews remoteViews3, RemoteViews remoteViews4, RemoteViews remoteViews5, RemoteViews remoteViews6) {
        this.contracted = remoteViews;
        this.headsUp = remoteViews2;
        this.expanded = remoteViews3;
        this.f110public = remoteViews4;
        this.normalGroupHeader = remoteViews5;
        this.minimizedGroupHeader = remoteViews6;
    }

    public final RemoteViews getContracted() {
        return this.contracted;
    }

    public final RemoteViews getExpanded() {
        return this.expanded;
    }

    public final RemoteViews getHeadsUp() {
        return this.headsUp;
    }

    public final RemoteViews getMinimizedGroupHeader() {
        return this.minimizedGroupHeader;
    }

    public final RemoteViews getNormalGroupHeader() {
        return this.normalGroupHeader;
    }

    public final RemoteViews getPublic() {
        return this.f110public;
    }
}
