package com.oplus.systemui.aod.bitmoji.download;

import android.content.Context;
import android.os.PowerManager;
import android.util.Log;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.download.item.Avatar;
import com.oplus.systemui.aod.bitmoji.download.task.AvatarDownloadTask;
import com.oplus.systemui.aod.bitmoji.download.task.BaseDownloadTask;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusBitmojiDownloader {
    public final HashMap mDownloadMap;
    public final HashMap mForceMap;
    public final ExecutorService mPool;
    public final AnonymousClass1 mTaskListener;
    public int mTotalCount;
    public final PowerManager.WakeLock mWakeLock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloader$1, reason: invalid class name */
    public final class AnonymousClass1 implements BaseDownloadTask.OnTaskListener {
        public /* synthetic */ OplusBitmojiDownloader this$0;
    }

    public OplusBitmojiDownloader(Context context) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskListener = anonymousClass1;
        this.mPool = Executors.newSingleThreadExecutor();
        this.mDownloadMap = new HashMap();
        this.mForceMap = new HashMap();
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, getClass().getSimpleName().concat(":run"));
        this.mWakeLock = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    private int getRunningTaskCountInner() {
        int size;
        synchronized (this.mDownloadMap) {
            size = this.mDownloadMap.size();
        }
        return size;
    }

    public final void enqueue(BaseDownloadTask baseDownloadTask) {
        Log.d("OplusBitmojiDownloader", "enqueue: key= " + baseDownloadTask.key());
        baseDownloadTask.setTaskListener(this.mTaskListener);
        synchronized (this.mDownloadMap) {
            if (!this.mWakeLock.isHeld()) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloader", "wakeLockAcquire: reason= enqueue");
                }
                this.mWakeLock.acquire();
            }
            if (!(baseDownloadTask instanceof AvatarDownloadTask)) {
                this.mTotalCount++;
            }
            this.mDownloadMap.put(baseDownloadTask.key(), this.mPool.submit(baseDownloadTask));
            this.mForceMap.put(baseDownloadTask.key(), new Boolean(baseDownloadTask.mForce));
        }
        OplusBitmojiHelper.getInstance().shouldNotifyDownloadStatusChange();
    }

    public ArrayList<String> getDownloadingList() {
        ArrayList<String> arrayList = new ArrayList<>();
        synchronized (this.mDownloadMap) {
            try {
                for (Map.Entry entry : this.mDownloadMap.entrySet()) {
                    Future future = (Future) entry.getValue();
                    if (future != null && !future.isCancelled() && !future.isDone()) {
                        arrayList.add((String) entry.getKey());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public int getRunningTaskCount() {
        int size;
        synchronized (this.mDownloadMap) {
            size = this.mDownloadMap.size();
            if (this.mDownloadMap.containsKey(Avatar.KEY_AVATAR)) {
                size--;
            }
        }
        return size;
    }

    public int getTotalCount() {
        int i;
        synchronized (this.mDownloadMap) {
            i = this.mTotalCount;
        }
        return i;
    }

    public final boolean hasUndoneTask() {
        return getRunningTaskCountInner() > 0;
    }

    public final void wakeLockRelease(String str) {
        int size;
        synchronized (this.mDownloadMap) {
            size = this.mDownloadMap.size();
        }
        if (this.mWakeLock.isHeld() && size == 0) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloader", "wakeLockRelease: reason= ".concat(str));
            }
            this.mWakeLock.release();
        }
    }
}
