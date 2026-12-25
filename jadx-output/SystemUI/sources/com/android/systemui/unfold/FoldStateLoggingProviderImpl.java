package com.android.systemui.unfold;

import android.util.Log;
import com.android.systemui.unfold.FoldStateLoggingProvider;
import com.android.systemui.unfold.updates.DeviceFoldStateProvider;
import com.android.systemui.unfold.updates.FoldStateProvider;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FoldStateLoggingProviderImpl implements FoldStateLoggingProvider, FoldStateProvider.FoldUpdatesListener {
    private Long actionStartMillis;
    private final SystemClock clock;
    private final FoldStateProvider foldStateProvider;
    private Integer lastState;
    private final List<FoldStateLoggingProvider.FoldStateLoggingListener> outputListeners = new ArrayList();

    public FoldStateLoggingProviderImpl(FoldStateProvider foldStateProvider, SystemClock systemClock) {
        this.foldStateProvider = foldStateProvider;
        this.clock = systemClock;
    }

    private static /* synthetic */ void getLastState$annotations() {
    }

    public final void dispatchState(int i) {
        ((SystemClockImpl) this.clock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        Integer num = this.lastState;
        Long l = this.actionStartMillis;
        if (num != null && num.intValue() != i && l != null) {
            FoldStateChange foldStateChange = new FoldStateChange(num.intValue(), i, jElapsedRealtime - l.longValue());
            Iterator<T> it = this.outputListeners.iterator();
            while (it.hasNext()) {
                ((FoldStateLoggingProvider.FoldStateLoggingListener) it.next()).onFoldUpdate(foldStateChange);
            }
        }
        this.actionStartMillis = null;
        this.lastState = Integer.valueOf(i);
    }

    public final void init() {
        DeviceFoldStateProvider deviceFoldStateProvider = (DeviceFoldStateProvider) this.foldStateProvider;
        deviceFoldStateProvider.getClass();
        deviceFoldStateProvider.addCallback((FoldStateProvider.FoldUpdatesListener) this);
        ((DeviceFoldStateProvider) this.foldStateProvider).start();
    }

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onFoldUpdate(int i) {
        ((SystemClockImpl) this.clock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (i == 0) {
            this.lastState = 2;
            this.actionStartMillis = Long.valueOf(jElapsedRealtime);
            return;
        }
        if (i == 1) {
            this.actionStartMillis = Long.valueOf(jElapsedRealtime);
            return;
        }
        if (i == 2) {
            dispatchState(3);
        } else if (i == 3) {
            dispatchState(1);
        } else {
            if (i != 4) {
                return;
            }
            dispatchState(2);
        }
    }

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onUnfoldedScreenAvailable() {
        Log.d("FoldStateLoggingProviderImpl", "Unfolded screen available");
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(FoldStateLoggingProvider.FoldStateLoggingListener foldStateLoggingListener) {
        this.outputListeners.add(foldStateLoggingListener);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(FoldStateLoggingProvider.FoldStateLoggingListener foldStateLoggingListener) {
        this.outputListeners.remove(foldStateLoggingListener);
    }
}
