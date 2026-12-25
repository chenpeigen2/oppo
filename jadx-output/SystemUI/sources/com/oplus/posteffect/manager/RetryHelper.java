package com.oplus.posteffect.manager;

import android.os.Handler;
import android.os.SystemClock;
import com.oplus.posteffect.util.Log;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RetryHelper {
    private final Handler callingThreadHandler;
    public long lastRequestTime;
    private final Function2 onRetry;
    public long pendingRetryDelayInMillions;
    public final long resetRetryTimeInMillions;
    public long retryDelayInMillions;
    private final Function2 retryDelayProvider;
    public boolean retryRequested;
    private final Runnable retryRunnable;
    public boolean retrySuccessful;
    public int retryTimes;

    /* renamed from: $r8$lambda$iOfICHI4RU-3gvow7caT833vj9Y, reason: not valid java name */
    public static void m10094$r8$lambda$iOfICHI4RU3gvow7caT833vj9Y(RetryHelper retryHelper) {
        if (!retryHelper.retryRequested) {
            Log.e("RetryHelper", "[doRetry] unexpected retry");
            return;
        }
        retryHelper.retryRequested = false;
        retryHelper.retryTimes++;
        retryHelper.retryDelayInMillions = retryHelper.pendingRetryDelayInMillions;
        if (Log.DEBUG) {
            Log.d("RetryHelper", "[doRetry] times=" + retryHelper.retryTimes + " delay=" + retryHelper.retryDelayInMillions + "ms");
        }
        retryHelper.onRetry.invoke(Long.valueOf(retryHelper.retryDelayInMillions), Integer.valueOf(retryHelper.retryTimes));
    }

    public RetryHelper(long j, Handler handler, Function2 function2, Function2 function22) {
        this.resetRetryTimeInMillions = j;
        this.callingThreadHandler = handler;
        this.retryDelayProvider = function2;
        this.onRetry = function22;
        RetryHelper$$ExternalSyntheticLambda0 retryHelper$$ExternalSyntheticLambda0 = new RetryHelper$$ExternalSyntheticLambda0();
        retryHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.retryRunnable = retryHelper$$ExternalSyntheticLambda0;
    }

    public final void requestRetry() {
        if (this.retryRequested) {
            Log.w("RetryHelper", "[requestRetry] already requested");
            return;
        }
        this.retryRequested = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.retrySuccessful) {
            long j = this.lastRequestTime;
            if (j != 0 && jUptimeMillis - j >= this.resetRetryTimeInMillions) {
                if (Log.DEBUG) {
                    Log.d("RetryHelper", "[resetRetry]");
                }
                this.retryTimes = 0;
                this.retryDelayInMillions = 0L;
            }
        }
        this.retrySuccessful = false;
        this.lastRequestTime = jUptimeMillis;
        long jLongValue = ((Number) this.retryDelayProvider.invoke(Long.valueOf(this.retryDelayInMillions), Integer.valueOf(this.retryTimes))).longValue();
        this.pendingRetryDelayInMillions = jLongValue;
        if (jLongValue < 0) {
            Log.e("RetryHelper", "[scheduleRetry] illegal delay=" + this.pendingRetryDelayInMillions);
        }
        if (Log.DEBUG) {
            Log.d("RetryHelper", "[scheduleRetry] times=" + (this.retryTimes + 1) + " delay=" + this.pendingRetryDelayInMillions + "ms");
        }
        this.callingThreadHandler.postDelayed(this.retryRunnable, this.pendingRetryDelayInMillions);
    }
}
