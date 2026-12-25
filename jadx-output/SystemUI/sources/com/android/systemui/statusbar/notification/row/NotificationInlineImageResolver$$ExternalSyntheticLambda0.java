package com.android.systemui.statusbar.notification.row;

import android.net.Uri;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationInlineImageResolver$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationInlineImageResolver f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationInlineImageResolver notificationInlineImageResolver = this.f$0;
        Uri uri = (Uri) obj;
        if (notificationInlineImageResolver.mImageCache.mCache.containsKey(uri)) {
            return;
        }
        notificationInlineImageResolver.mImageCache.preload(uri);
    }
}
