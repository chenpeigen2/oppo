package com.android.settingslib.notification.modes;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.android.settingslib.notification.modes.ZenIcon;
import com.google.common.util.concurrent.AbstractCatchingFuture;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.dispatch.DispatchQueue;
import com.oplus.dispatch.OCDExecutorService;
import com.oplus.dispatch.QueueAttr;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ZenIconLoader {
    public static final Drawable MISSING = new ColorDrawable();
    public static ZenIconLoader sInstance;
    public final ListeningExecutorService mBackgroundExecutor;
    public final LruCache mCache = new LruCache(50);

    public ZenIconLoader(ExecutorService executorService) {
        ListeningExecutorService scheduledListeningDecorator;
        if (executorService instanceof ListeningExecutorService) {
            scheduledListeningDecorator = (ListeningExecutorService) executorService;
        } else {
            scheduledListeningDecorator = executorService instanceof ScheduledExecutorService ? new MoreExecutors.ScheduledListeningDecorator((ScheduledExecutorService) executorService) : new MoreExecutors.ListeningDecorator(executorService);
        }
        this.mBackgroundExecutor = scheduledListeningDecorator;
    }

    public static ZenIconLoader getInstance() {
        if (sInstance == null) {
            sInstance = new ZenIconLoader(new OCDExecutorService("SettingsLibZenIconLoaderBgService", QueueAttr.QUEUE_CONCURRENT_BG, (DispatchQueue) null));
        }
        return sInstance;
    }

    public final ListenableFuture loadIcon(Context context, ZenIcon.Key key, boolean z) {
        synchronized (this.mCache) {
            try {
                Drawable drawable = (Drawable) this.mCache.get(key);
                if (drawable != null) {
                    if (drawable == MISSING) {
                        drawable = null;
                    }
                    return Futures.immediateFuture(drawable);
                }
                ListeningExecutorService listeningExecutorService = this.mBackgroundExecutor;
                ZenIconLoader$$ExternalSyntheticLambda2 zenIconLoader$$ExternalSyntheticLambda2 = new ZenIconLoader$$ExternalSyntheticLambda2();
                zenIconLoader$$ExternalSyntheticLambda2.f$0 = key;
                zenIconLoader$$ExternalSyntheticLambda2.f$1 = context;
                zenIconLoader$$ExternalSyntheticLambda2.f$2 = z;
                VarHandle.storeStoreFence();
                FluentFuture fluentFutureFrom = FluentFuture.from(((MoreExecutors.ListeningDecorator) listeningExecutorService).submit((Callable) zenIconLoader$$ExternalSyntheticLambda2));
                ZenIconLoader$$ExternalSyntheticLambda1 zenIconLoader$$ExternalSyntheticLambda1 = new ZenIconLoader$$ExternalSyntheticLambda1(1);
                zenIconLoader$$ExternalSyntheticLambda1.f$1 = key;
                VarHandle.storeStoreFence();
                Executor executorDirectExecutor = MoreExecutors.directExecutor();
                AbstractCatchingFuture.CatchingFuture catchingFuture = new AbstractCatchingFuture.CatchingFuture();
                catchingFuture.inputFuture = fluentFutureFrom;
                catchingFuture.exceptionType = Exception.class;
                catchingFuture.fallback = zenIconLoader$$ExternalSyntheticLambda1;
                fluentFutureFrom.addListener(MoreExecutors.rejectionPropagatingExecutor(executorDirectExecutor, catchingFuture), catchingFuture);
                ZenIconLoader$$ExternalSyntheticLambda4 zenIconLoader$$ExternalSyntheticLambda4 = new ZenIconLoader$$ExternalSyntheticLambda4();
                zenIconLoader$$ExternalSyntheticLambda4.f$0 = this;
                zenIconLoader$$ExternalSyntheticLambda4.f$1 = key;
                VarHandle.storeStoreFence();
                return Futures.transform(catchingFuture, zenIconLoader$$ExternalSyntheticLambda4, MoreExecutors.directExecutor());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
