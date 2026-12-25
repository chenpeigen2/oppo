package com.android.settingslib.media;

import android.media.MediaRoute2Info;
import android.media.RoutingChangeInfo;
import android.media.SuggestedDeviceInfo;
import android.os.Handler;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SuggestedDeviceManager {
    private final Handler handler;
    public boolean hideSuggestedDeviceState;
    private final LocalMediaManager localMediaManager;
    private final SuggestedDeviceManager$localMediaManagerDeviceCallback$1 localMediaManagerDeviceCallback;
    private final Runnable onSuggestedStateOverrideExpiredRunnable;
    private final SuggestedDeviceConnectionManager suggestedDeviceConnectionManager;
    private SuggestedDeviceState suggestedDeviceState;
    private SuggestedDeviceState suggestedStateOverride;
    private SuggestedDeviceInfo topSuggestion;
    private final Object lock = new Object();
    private final CopyOnWriteArraySet<Listener> listeners = new CopyOnWriteArraySet<>();
    private List<? extends MediaDevice> mediaDevices = CollectionsKt__CollectionsKt.emptyList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        void onSuggestedDeviceStateUpdated(SuggestedDeviceState suggestedDeviceState);
    }

    public static void $r8$lambda$378VTCbx9BNT7hblqruxT0o_SY4(SuggestedDeviceManager suggestedDeviceManager) {
        synchronized (suggestedDeviceManager.lock) {
            try {
                SuggestedDeviceState suggestedDeviceState = suggestedDeviceManager.suggestedStateOverride;
                if (suggestedDeviceState != null && suggestedDeviceState.getConnectionState() == 3) {
                    suggestedDeviceManager.hideSuggestedDeviceState = true;
                }
                suggestedDeviceManager.suggestedStateOverride = null;
                suggestedDeviceManager.updateSuggestedDeviceStateLocked(suggestedDeviceManager.topSuggestion, suggestedDeviceManager.mediaDevices);
            } catch (Throwable th) {
                throw th;
            }
        }
        suggestedDeviceManager.dispatchOnSuggestedDeviceUpdated();
    }

    public SuggestedDeviceManager(LocalMediaManager localMediaManager, Handler handler, SuggestedDeviceConnectionManager suggestedDeviceConnectionManager) {
        this.localMediaManager = localMediaManager;
        this.handler = handler;
        this.suggestedDeviceConnectionManager = suggestedDeviceConnectionManager;
        SuggestedDeviceManager$$ExternalSyntheticLambda1 suggestedDeviceManager$$ExternalSyntheticLambda1 = new SuggestedDeviceManager$$ExternalSyntheticLambda1();
        suggestedDeviceManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.onSuggestedStateOverrideExpiredRunnable = suggestedDeviceManager$$ExternalSyntheticLambda1;
        SuggestedDeviceManager$localMediaManagerDeviceCallback$1 suggestedDeviceManager$localMediaManagerDeviceCallback$1 = new SuggestedDeviceManager$localMediaManagerDeviceCallback$1();
        suggestedDeviceManager$localMediaManagerDeviceCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.localMediaManagerDeviceCallback = suggestedDeviceManager$localMediaManagerDeviceCallback$1;
    }

    public static int getConnectionStateFromMatchedDeviceLocked(SuggestedDeviceInfo suggestedDeviceInfo, List list) {
        Object obj;
        String routeId = suggestedDeviceInfo.getRouteId();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            MediaRoute2Info routeInfo = ((MediaDevice) next).getRouteInfo();
            if (Intrinsics.areEqual(routeInfo != null ? routeInfo.getId() : null, routeId)) {
                obj = next;
                break;
            }
        }
        MediaDevice mediaDevice = (MediaDevice) obj;
        if (mediaDevice != null && mediaDevice.isSelected()) {
            return 4;
        }
        if (mediaDevice != null) {
            return mediaDevice.getState();
        }
        return 2;
    }

    public final void addListener(Listener listener) {
        boolean zIsEmpty;
        synchronized (this.lock) {
            zIsEmpty = this.listeners.isEmpty();
            this.listeners.add(listener);
        }
        if (zIsEmpty) {
            eagerlyUpdateState();
            this.localMediaManager.registerCallback(this.localMediaManagerDeviceCallback);
        }
    }

    public final void cancelAllRequests() {
        this.suggestedDeviceConnectionManager.cancel();
    }

    public final void connectSuggestedDevice(SuggestedDeviceState suggestedDeviceState, RoutingChangeInfo routingChangeInfo) {
        if (!isCurrentSuggestion(suggestedDeviceState.getSuggestedDeviceInfo())) {
            Log.w("SuggestedDeviceManager", "Suggestion got changed, aborting connection.");
            return;
        }
        try {
            SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = this.suggestedDeviceConnectionManager;
            SuggestedDeviceManager$$ExternalSyntheticLambda0 suggestedDeviceManager$$ExternalSyntheticLambda0 = new SuggestedDeviceManager$$ExternalSyntheticLambda0();
            suggestedDeviceManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            suggestedDeviceConnectionManager.connect(suggestedDeviceState, routingChangeInfo, suggestedDeviceManager$$ExternalSyntheticLambda0);
            overrideSuggestedStateWithExpiration(1, 30000L);
        } catch (IllegalStateException e) {
            Log.e("SuggestedDeviceManager", "Connection already in progress", e);
        }
    }

    public final void dispatchOnSuggestedDeviceUpdated() {
        SuggestedDeviceState suggestedDeviceState;
        synchronized (this.lock) {
            suggestedDeviceState = this.suggestedDeviceState;
        }
        Log.i("SuggestedDeviceManager", "dispatchOnSuggestedDeviceUpdated(), state: " + suggestedDeviceState);
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onSuggestedDeviceStateUpdated(suggestedDeviceState);
        }
    }

    public final void eagerlyUpdateState() {
        synchronized (this.lock) {
            this.mediaDevices = this.localMediaManager.getMediaDevices();
            SuggestedDeviceInfo suggestedDeviceInfo = (SuggestedDeviceInfo) CollectionsKt___CollectionsKt.firstOrNull((List) this.localMediaManager.getSuggestions());
            this.topSuggestion = suggestedDeviceInfo;
            updateSuggestedDeviceStateLocked(suggestedDeviceInfo, this.mediaDevices);
        }
    }

    public final SuggestedDeviceState getSuggestedDevice() {
        if (this.listeners.isEmpty()) {
            eagerlyUpdateState();
        }
        return this.suggestedDeviceState;
    }

    public final boolean isCurrentSuggestion(SuggestedDeviceInfo suggestedDeviceInfo) {
        boolean zAreEqual;
        SuggestedDeviceInfo suggestedDeviceInfo2;
        synchronized (this.lock) {
            try {
                SuggestedDeviceState suggestedDeviceState = this.suggestedDeviceState;
                zAreEqual = Intrinsics.areEqual((suggestedDeviceState == null || (suggestedDeviceInfo2 = suggestedDeviceState.getSuggestedDeviceInfo()) == null) ? null : suggestedDeviceInfo2.getRouteId(), suggestedDeviceInfo.getRouteId());
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAreEqual;
    }

    public final void overrideSuggestedStateWithExpiration(int i, long j) {
        synchronized (this.lock) {
            try {
                SuggestedDeviceState suggestedDeviceState = this.suggestedDeviceState;
                SuggestedDeviceState suggestedDeviceStateCopy = suggestedDeviceState != null ? suggestedDeviceState.copy(suggestedDeviceState.suggestedDeviceInfo, i) : null;
                this.suggestedStateOverride = suggestedDeviceStateCopy;
                this.suggestedDeviceState = suggestedDeviceStateCopy;
                this.handler.removeCallbacks(this.onSuggestedStateOverrideExpiredRunnable);
                this.handler.postDelayed(this.onSuggestedStateOverrideExpiredRunnable, j);
            } catch (Throwable th) {
                throw th;
            }
        }
        dispatchOnSuggestedDeviceUpdated();
    }

    public final void removeListener(Listener listener) {
        boolean zIsEmpty;
        synchronized (this.lock) {
            this.listeners.remove(listener);
            zIsEmpty = this.listeners.isEmpty();
        }
        if (zIsEmpty) {
            this.localMediaManager.unregisterCallback(this.localMediaManagerDeviceCallback);
        }
    }

    public final void requestDeviceSuggestion() {
        boolean zUpdateSuggestedDeviceStateLocked;
        SuggestedDeviceState suggestedDeviceState = this.suggestedDeviceState;
        if (suggestedDeviceState != null && suggestedDeviceState.getConnectionState() == 1) {
            Log.i("SuggestedDeviceManager", "Connection in progress, aborting request for a new suggestion.");
            return;
        }
        LocalMediaManager localMediaManager = this.localMediaManager;
        localMediaManager.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - localMediaManager.mLastSuggestionRequestTime > 5000) {
            Log.i("LocalMediaManager", "requesting device suggestion");
            localMediaManager.mLastSuggestionRequestTime = jCurrentTimeMillis;
            localMediaManager.mInfoMediaManager.requestDeviceSuggestion();
        } else {
            Log.d("LocalMediaManager", "requesting device suggestion throttled, elapsed time: " + (jCurrentTimeMillis - localMediaManager.mLastSuggestionRequestTime));
        }
        synchronized (this.lock) {
            zUpdateSuggestedDeviceStateLocked = false;
            if (this.hideSuggestedDeviceState) {
                this.hideSuggestedDeviceState = false;
                zUpdateSuggestedDeviceStateLocked = updateSuggestedDeviceStateLocked(this.topSuggestion, this.mediaDevices);
            }
        }
        if (zUpdateSuggestedDeviceStateLocked) {
            dispatchOnSuggestedDeviceUpdated();
        }
    }

    public final boolean updateSuggestedDeviceStateLocked(SuggestedDeviceInfo suggestedDeviceInfo, List list) {
        int connectionStateFromMatchedDeviceLocked;
        SuggestedDeviceState suggestedDeviceState = this.suggestedStateOverride;
        SuggestedDeviceState suggestedDeviceState2 = null;
        if (suggestedDeviceState != null) {
            if (!SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, Integer.valueOf(suggestedDeviceState.getConnectionState())}).contains(Integer.valueOf(getConnectionStateFromMatchedDeviceLocked(suggestedDeviceState.getSuggestedDeviceInfo(), list)))) {
                this.suggestedStateOverride = null;
                this.handler.removeCallbacks(this.onSuggestedStateOverrideExpiredRunnable);
            }
        }
        SuggestedDeviceState suggestedDeviceState3 = this.suggestedStateOverride;
        if (suggestedDeviceState3 == null) {
            if (!this.hideSuggestedDeviceState && suggestedDeviceInfo != null && (connectionStateFromMatchedDeviceLocked = getConnectionStateFromMatchedDeviceLocked(suggestedDeviceInfo, list)) != 0 && connectionStateFromMatchedDeviceLocked != 4) {
                suggestedDeviceState2 = new SuggestedDeviceState(suggestedDeviceInfo, connectionStateFromMatchedDeviceLocked);
            }
            suggestedDeviceState3 = suggestedDeviceState2;
        }
        if (Intrinsics.areEqual(suggestedDeviceState3, this.suggestedDeviceState)) {
            return false;
        }
        this.suggestedDeviceState = suggestedDeviceState3;
        return true;
    }
}
