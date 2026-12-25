package com.oplus.drs.statistics.comm.provider;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.oplus.drs.statistics.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ContentProviderClientPool {
    public static volatile ContentProviderClientPool sInstance;
    public final Context context;
    public final Handler evictHandler;
    public final ConcurrentHashMap pool = new ConcurrentHashMap();
    public final Set pendingEvict = Collections.newSetFromMap(new ConcurrentHashMap());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.comm.provider.ContentProviderClientPool$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ContentProviderClientPool this$0;
        public /* synthetic */ ContentProviderClient val$candidate;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.drs.statistics.comm.provider.ContentProviderClientPool$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC06521 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$1;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.this$1.val$candidate.close();
                } catch (Throwable th) {
                    LogUtil.e("DRS_SDK_COMM_CPClientPool", "close client failed: " + th.getMessage());
                }
                this.this$1.this$0.pendingEvict.remove("com.oplus.framework.network.drs.sdk.track");
                LogUtil.i("DRS_SDK_COMM_CPClientPool", "evict: delayed close done for authority=com.oplus.framework.network.drs.sdk.track");
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ContentProviderClient contentProviderClient = this.val$candidate;
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = false;
            try {
                Bundle bundleCall = contentProviderClient.call("support", null, null);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                boolean z2 = bundleCall != null;
                LogUtil.d("DRS_SDK_COMM_CPClientPool", "evict ping: authority=com.oplus.framework.network.drs.sdk.track, alive=" + z2 + ", costMs=" + jCurrentTimeMillis2);
                z = z2;
            } catch (Throwable th) {
                LogUtil.d("DRS_SDK_COMM_CPClientPool", "evict ping: authority=com.oplus.framework.network.drs.sdk.track, dead (" + th.getMessage() + "), costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            ContentProviderClientPool contentProviderClientPool = this.this$0;
            if (z) {
                contentProviderClientPool.pendingEvict.remove("com.oplus.framework.network.drs.sdk.track");
                LogUtil.i("DRS_SDK_COMM_CPClientPool", "evict cancelled: ping ok, client retained for authority=com.oplus.framework.network.drs.sdk.track");
                return;
            }
            contentProviderClientPool.pool.remove("com.oplus.framework.network.drs.sdk.track", this.val$candidate);
            LogUtil.w("DRS_SDK_COMM_CPClientPool", "evict confirmed: ping failed, removed from pool, close in 30000ms, authority=com.oplus.framework.network.drs.sdk.track");
            Handler handler = this.this$0.evictHandler;
            RunnableC06521 runnableC06521 = new RunnableC06521();
            runnableC06521.this$1 = this;
            VarHandle.storeStoreFence();
            handler.postDelayed(runnableC06521, 30000L);
        }
    }

    public ContentProviderClientPool(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext != null ? applicationContext : context;
        HandlerThread handlerThread = new HandlerThread("DRS-CPPool-Evict");
        handlerThread.start();
        this.evictHandler = new Handler(handlerThread.getLooper());
    }

    public static ContentProviderClientPool getInstance(Context context) {
        ContentProviderClientPool contentProviderClientPool;
        ContentProviderClientPool contentProviderClientPool2 = sInstance;
        if (contentProviderClientPool2 != null) {
            return contentProviderClientPool2;
        }
        synchronized (ContentProviderClientPool.class) {
            try {
                contentProviderClientPool = sInstance;
                if (contentProviderClientPool == null) {
                    contentProviderClientPool = new ContentProviderClientPool(context);
                    sInstance = contentProviderClientPool;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return contentProviderClientPool;
    }

    public final void evict() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.pool.get("com.oplus.framework.network.drs.sdk.track");
        if (contentProviderClient == null) {
            LogUtil.d("DRS_SDK_COMM_CPClientPool", "evict: no cached client for authority=com.oplus.framework.network.drs.sdk.track");
            return;
        }
        if (!this.pendingEvict.add("com.oplus.framework.network.drs.sdk.track")) {
            LogUtil.d("DRS_SDK_COMM_CPClientPool", "evict: ping already in-flight for authority=com.oplus.framework.network.drs.sdk.track");
            return;
        }
        LogUtil.w("DRS_SDK_COMM_CPClientPool", "evict: ping-verifying before evict, authority=com.oplus.framework.network.drs.sdk.track");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$candidate = contentProviderClient;
        VarHandle.storeStoreFence();
        this.evictHandler.post(anonymousClass1);
    }

    public final ContentProviderClient get() {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.pool.get("com.oplus.framework.network.drs.sdk.track");
        if (contentProviderClient != null) {
            return contentProviderClient;
        }
        synchronized (this.pool) {
            try {
                ContentProviderClient contentProviderClient2 = (ContentProviderClient) this.pool.get("com.oplus.framework.network.drs.sdk.track");
                if (contentProviderClient2 != null) {
                    return contentProviderClient2;
                }
                LogUtil.i("DRS_SDK_COMM_CPClientPool", "acquiring new ContentProviderClient, authority=com.oplus.framework.network.drs.sdk.track");
                ContentResolver contentResolver = this.context.getContentResolver();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient("com.oplus.framework.network.drs.sdk.track");
                } catch (Throwable unused) {
                    LogUtil.e("DRS_SDK_COMM_CPClientPool", "acquire failed, authority=com.oplus.framework.network.drs.sdk.track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    contentProviderClientAcquireUnstableContentProviderClient = null;
                }
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    LogUtil.w("DRS_SDK_COMM_CPClientPool", "acquire returned null, authority=com.oplus.framework.network.drs.sdk.track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return null;
                }
                this.pool.put("com.oplus.framework.network.drs.sdk.track", contentProviderClientAcquireUnstableContentProviderClient);
                LogUtil.i("DRS_SDK_COMM_CPClientPool", "acquired and cached ContentProviderClient, authority=com.oplus.framework.network.drs.sdk.track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return contentProviderClientAcquireUnstableContentProviderClient;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
