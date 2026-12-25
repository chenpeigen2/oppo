package com.android.systemui.statusbar.notification.row;

import android.R;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.widget.ImageResolver;
import com.android.internal.widget.LocalImageResolver;
import com.android.systemui.statusbar.notification.row.NotificationInlineImageCache;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationInlineImageResolver implements ImageResolver {
    public Context mContext;
    public NotificationInlineImageCache mImageCache;

    @VisibleForTesting
    protected int mMaxImageHeight;

    @VisibleForTesting
    protected int mMaxImageWidth;
    public Set mWantedUriSet;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ImageCache {
        void setImageResolver(NotificationInlineImageResolver notificationInlineImageResolver);
    }

    @VisibleForTesting
    public Context getContext() {
        return this.mContext;
    }

    @VisibleForTesting
    public int getMaxImageHeight() {
        return this.mContext.getResources().getDimensionPixelSize(R.dimen.notification_messaging_spacing);
    }

    @VisibleForTesting
    public int getMaxImageWidth() {
        return this.mContext.getResources().getDimensionPixelSize(R.dimen.rounded_corner_content_padding);
    }

    public Set<Uri> getWantedUriSet() {
        return this.mWantedUriSet;
    }

    public final boolean hasCache() {
        return (ActivityManager.isLowRamDeviceStatic() || FeatureOption.isOplusConfigGo()) ? false : true;
    }

    public final Drawable loadImage(Uri uri) {
        return hasCache() ? loadImageFromCache(uri, 100L) : resolveImage(uri);
    }

    public final Drawable loadImageFromCache(Uri uri, long j) {
        if (!this.mImageCache.mCache.containsKey(uri)) {
            this.mImageCache.preload(uri);
        }
        try {
            return (Drawable) ((NotificationInlineImageCache.PreloadImageTask) this.mImageCache.mCache.get(uri)).get(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e) {
            Log.d("NotificationInlineImageCache", "get: Failed get image from " + uri + " " + e);
            return null;
        }
    }

    public final Drawable resolveImage(Uri uri) {
        try {
            return LocalImageResolver.resolveImage(uri, this.mContext, this.mMaxImageWidth, this.mMaxImageHeight);
        } catch (Exception e) {
            Log.d("NotificationInlineImageResolver", "resolveImage: Can't load image from " + uri, e);
            return null;
        }
    }
}
