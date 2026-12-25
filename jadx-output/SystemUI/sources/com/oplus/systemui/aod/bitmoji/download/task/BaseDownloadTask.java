package com.oplus.systemui.aod.bitmoji.download.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloader;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class BaseDownloadTask implements Callable {
    public final Context mContext;
    public boolean mForce;
    public final Handler mHandler;
    public final OplusBitmojiDownloadManager mListener;
    public final String mTag = getClass().getSimpleName();
    public OnTaskListener mTaskListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnTaskListener {
    }

    public BaseDownloadTask(Context context, Handler handler, OplusBitmojiDownloadManager oplusBitmojiDownloadManager) {
        this.mContext = context;
        this.mHandler = handler;
        this.mListener = oplusBitmojiDownloadManager;
    }

    public OplusBitmojiHelper getBitmojiHelper() {
        return OplusBitmojiHelper.getInstance();
    }

    public abstract String key();

    public final void onDownloadDone(boolean z) {
        BaseDownloadTask$$ExternalSyntheticLambda0 baseDownloadTask$$ExternalSyntheticLambda0 = new BaseDownloadTask$$ExternalSyntheticLambda0();
        baseDownloadTask$$ExternalSyntheticLambda0.f$0 = this;
        baseDownloadTask$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        this.mHandler.post(baseDownloadTask$$ExternalSyntheticLambda0);
    }

    public final void onTaskDone() {
        OnTaskListener onTaskListener = this.mTaskListener;
        if (onTaskListener != null) {
            String strKey = key();
            OplusBitmojiDownloader.AnonymousClass1 anonymousClass1 = (OplusBitmojiDownloader.AnonymousClass1) onTaskListener;
            Fragment$5$$ExternalSyntheticOutline0.m("onTaskFinished: key= ", strKey, "OplusBitmojiDownloader");
            synchronized (anonymousClass1.this$0.mDownloadMap) {
                anonymousClass1.this$0.mDownloadMap.remove(strKey);
                anonymousClass1.this$0.mForceMap.remove(strKey);
            }
            if (!anonymousClass1.this$0.hasUndoneTask()) {
                anonymousClass1.this$0.wakeLockRelease("all task finished");
                OplusBitmojiHelper.getInstance().shouldNotifyDownloadStatusChange();
                OplusBitmojiDownloader oplusBitmojiDownloader = anonymousClass1.this$0;
                synchronized (oplusBitmojiDownloader.mDownloadMap) {
                    oplusBitmojiDownloader.mTotalCount = 0;
                }
            }
            this.mTaskListener = null;
        }
    }

    public final boolean saveImageToFile(Uri uri, File file) throws Throwable {
        Bitmap bitmapDecodeBitmap;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(this.mContext.getContentResolver(), uri));
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            bitmapDecodeBitmap.compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream);
            try {
                fileOutputStream.close();
            } catch (Exception unused) {
            }
            return true;
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            Log.e(this.mTag, "saveImageToFile: occur error", e);
            if (fileOutputStream2 == null) {
                return false;
            }
            try {
                fileOutputStream2.close();
                return false;
            } catch (Exception unused2) {
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
    }

    public void setForce(boolean z) {
        this.mForce = z;
    }

    public void setTaskListener(OnTaskListener onTaskListener) {
        this.mTaskListener = onTaskListener;
    }
}
