package com.android.systemui.statusbar.notification.row;

import android.net.Uri;
import android.os.AsyncTask;
import com.android.systemui.statusbar.notification.row.NotificationInlineImageResolver;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationInlineImageCache implements NotificationInlineImageResolver.ImageCache {
    public ConcurrentHashMap mCache;
    public NotificationInlineImageResolver mResolver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class PreloadImageTask extends AsyncTask {
        public NotificationInlineImageResolver mResolver;

        @Override // android.os.AsyncTask
        public final Object doInBackground(Object[] objArr) {
            return this.mResolver.resolveImage(((Uri[]) objArr)[0]);
        }
    }

    public final void preload(Uri uri) {
        NotificationInlineImageResolver notificationInlineImageResolver = this.mResolver;
        PreloadImageTask preloadImageTask = new PreloadImageTask();
        preloadImageTask.mResolver = notificationInlineImageResolver;
        VarHandle.storeStoreFence();
        preloadImageTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri);
        this.mCache.put(uri, preloadImageTask);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInlineImageResolver.ImageCache
    public void setImageResolver(NotificationInlineImageResolver notificationInlineImageResolver) {
        this.mResolver = notificationInlineImageResolver;
    }
}
