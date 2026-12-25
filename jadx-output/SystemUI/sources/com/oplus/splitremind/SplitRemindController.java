package com.oplus.splitremind;

import android.app.AppGlobals;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemProperties;
import android.util.Slog;
import android.view.WindowManager;
import com.oplus.splitremind.SplitRemindView;
import com.oplus.splitscreen.ISplitRecommendationCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SplitRemindController {
    public static final boolean DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String TAG = "SplitRemindController";
    private static volatile SplitRemindController sInstance;
    private Context mContext;
    private Handler mHandler;
    private SplitRemindView mPendingSplitRemindView;
    private WindowManager mWindowManager;
    private boolean mInit = false;
    private SplitRemindView mSplitRemindView = null;
    private final SplitRemindView.OnDismissCallback mOnDismissCallback = new SplitRemindView.OnDismissCallback() { // from class: com.oplus.splitremind.SplitRemindController.1
        @Override // com.oplus.splitremind.SplitRemindView.OnDismissCallback
        public void onDismiss() {
            synchronized (SplitRemindController.class) {
                try {
                    SplitRemindController.this.mSplitRemindView = null;
                    if (SplitRemindController.this.mPendingSplitRemindView != null) {
                        SplitRemindController splitRemindController = SplitRemindController.this;
                        splitRemindController.mSplitRemindView = splitRemindController.mPendingSplitRemindView;
                        SplitRemindController.this.mPendingSplitRemindView = null;
                        SplitRemindController.this.mSplitRemindView.show();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    private SplitRemindController(Handler handler) {
        init(handler);
    }

    public static SplitRemindController getInstance(Handler handler) {
        if (sInstance == null) {
            synchronized (SplitRemindController.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SplitRemindController(handler);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private void init(Handler handler) {
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        Slog.d(TAG, "SplitRemindController init");
        Application initialApplication = AppGlobals.getInitialApplication();
        this.mContext = initialApplication;
        this.mWindowManager = (WindowManager) initialApplication.getSystemService("window");
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        this.mHandler = handler;
    }

    public synchronized void removeSplitRecommendation(IBinder iBinder, String str) {
        if (this.mSplitRemindView != null) {
            Slog.d(TAG, "removeSplitRecommendation reason = " + str + ", status = " + this.mSplitRemindView.getStatus());
            this.mPendingSplitRemindView = null;
            this.mSplitRemindView.dismiss(true, false);
        }
    }

    public synchronized void showSplitRecommendationIfNeed(String str, String str2, ISplitRecommendationCallback iSplitRecommendationCallback, Bundle bundle) {
        SplitRemindController splitRemindController;
        Throwable th;
        try {
            try {
                if (this.mSplitRemindView != null) {
                    try {
                        Slog.d(TAG, "showSplitRecommendationIfNeed status = " + this.mSplitRemindView.getStatus() + "\n left = " + str + "\n right = " + str2);
                    } catch (Throwable th2) {
                        th = th2;
                        splitRemindController = this;
                        throw th;
                    }
                }
                SplitRemindView splitRemindView = new SplitRemindView(this.mContext, this.mWindowManager, this, str, str2, iSplitRecommendationCallback, bundle, this.mHandler);
                splitRemindView.setOnDismissCallback(this.mOnDismissCallback);
                SplitRemindView splitRemindView2 = this.mSplitRemindView;
                if (splitRemindView2 != null) {
                    this.mPendingSplitRemindView = splitRemindView;
                    splitRemindView2.dismiss(true, false);
                } else {
                    this.mSplitRemindView = splitRemindView;
                    splitRemindView.show();
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            splitRemindController = this;
            th = th;
            throw th;
        }
    }
}
