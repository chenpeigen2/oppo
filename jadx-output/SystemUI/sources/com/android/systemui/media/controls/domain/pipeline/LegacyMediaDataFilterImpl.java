package com.android.systemui.media.controls.domain.pipeline;

import android.util.Log;
import com.android.internal.annotations.KeepForWeakReference;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.pipeline.OplusMediaDataFilterEx;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LegacyMediaDataFilterImpl implements MediaDataManager.Listener {
    private final Executor executor;
    private final NotificationLockscreenUserManager lockscreenUserManager;
    public MediaDataManager mediaDataManager;
    private final MediaLogger mediaLogger;
    private OplusMediaDataFilterEx oplusMediaDataFilterEx;
    private final UserTracker userTracker;

    @KeepForWeakReference
    private final LegacyMediaDataFilterImpl$userTrackerCallback$1 userTrackerCallback;
    private final Set<MediaDataManager.Listener> _listeners = new LinkedHashSet();
    private final LinkedHashMap<String, MediaData> allEntries = new LinkedHashMap<>();
    private final LinkedHashMap<String, MediaData> userEntries = new LinkedHashMap<>();

    public LegacyMediaDataFilterImpl(UserTracker userTracker, NotificationLockscreenUserManager notificationLockscreenUserManager, Executor executor, MediaLogger mediaLogger) {
        this.userTracker = userTracker;
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.executor = executor;
        this.mediaLogger = mediaLogger;
        LegacyMediaDataFilterImpl$userTrackerCallback$1 legacyMediaDataFilterImpl$userTrackerCallback$1 = new LegacyMediaDataFilterImpl$userTrackerCallback$1();
        legacyMediaDataFilterImpl$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = legacyMediaDataFilterImpl$userTrackerCallback$1;
        userTracker.addCallback(legacyMediaDataFilterImpl$userTrackerCallback$1, executor);
        this.oplusMediaDataFilterEx = (OplusMediaDataFilterEx) DependencyEx.sDependency.getDependency(OplusMediaDataFilterEx.class);
    }

    public final void addListener(MediaDataManager.Listener listener) {
        this._listeners.add(listener);
        OplusMediaDataFilterEx oplusMediaDataFilterEx = this.oplusMediaDataFilterEx;
        if (oplusMediaDataFilterEx != null) {
            oplusMediaDataFilterEx.loadCurrentMediaData(listener);
        }
    }

    public final Set<MediaDataManager.Listener> getListeners() {
        return CollectionsKt___CollectionsKt.toSet(this._listeners);
    }

    public final MediaDataManager getMediaDataManager() {
        MediaDataManager mediaDataManager = this.mediaDataManager;
        if (mediaDataManager != null) {
            return mediaDataManager;
        }
        return null;
    }

    @VisibleForTesting
    public final void handleProfileChanged$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        boolean zIsUserRunning;
        for (Map.Entry<String, MediaData> entry : this.allEntries.entrySet()) {
            String key = entry.getKey();
            MediaData value = entry.getValue();
            NotificationLockscreenUserManager notificationLockscreenUserManager = this.lockscreenUserManager;
            int userId = value.getUserId();
            NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = (NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager;
            synchronized (notificationLockscreenUserManagerImpl.mLock) {
                zIsUserRunning = notificationLockscreenUserManagerImpl.mUserManager.isUserRunning(userId);
            }
            if (!zIsUserRunning) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("Removing ", key, " after profile change", "MediaDataFilter");
                this.userEntries.remove(key, value);
                OplusMediaDataFilterEx oplusMediaDataFilterEx = this.oplusMediaDataFilterEx;
                if (oplusMediaDataFilterEx != null) {
                    oplusMediaDataFilterEx.onMediaDataRemoved(key, false, getListeners());
                }
            }
        }
    }

    @VisibleForTesting
    public final void handleUserSwitched$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        Set<MediaDataManager.Listener> listeners = getListeners();
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.userEntries.keySet());
        this.userEntries.clear();
        for (String str : mutableList) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("Removing ", str, " after user change", "MediaDataFilter");
            OplusMediaDataFilterEx oplusMediaDataFilterEx = this.oplusMediaDataFilterEx;
            if (oplusMediaDataFilterEx != null) {
                str.getClass();
                oplusMediaDataFilterEx.onMediaDataRemoved(str, false, listeners);
            }
        }
        for (Map.Entry<String, MediaData> entry : this.allEntries.entrySet()) {
            String key = entry.getKey();
            MediaData value = entry.getValue();
            if (((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).isCurrentProfile(value.getUserId())) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("Re-adding ", key, " after user change", "MediaDataFilter");
                this.userEntries.put(key, value);
                OplusMediaDataFilterEx oplusMediaDataFilterEx2 = this.oplusMediaDataFilterEx;
                if (oplusMediaDataFilterEx2 != null) {
                    oplusMediaDataFilterEx2.dispatchMediaDataOnLoaded(key, null, value, listeners);
                }
            }
        }
    }

    public final boolean hasActiveMedia() {
        LinkedHashMap<String, MediaData> linkedHashMap = this.userEntries;
        if (linkedHashMap.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<String, MediaData>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getActive()) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasAnyMedia() {
        return !this.userEntries.isEmpty();
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        if (str2 != null && !str2.equals(str)) {
            this.allEntries.remove(str2);
        }
        this.allEntries.put(str, mediaData);
        if (!((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).isCurrentProfile(mediaData.getUserId()) || (OsBinderCacheUtils.getCurrentUserId() != mediaData.getUserId() && !OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(mediaData.getUserId())))) {
            OplusNotificationLogger.logMediaPanelNotShow("MediaDataFilter", "isCurrentProfile fail,userId=" + mediaData.getUserId());
            return;
        }
        if (str2 != null && !str2.equals(str)) {
            this.userEntries.remove(str2);
        }
        this.userEntries.put(str, mediaData);
        this.mediaLogger.logMediaNotificationExitedPipeline(mediaData.getPackageName(), mediaData.getSong());
        OplusMediaDataFilterEx oplusMediaDataFilterEx = this.oplusMediaDataFilterEx;
        if (oplusMediaDataFilterEx != null) {
            oplusMediaDataFilterEx.dispatchMediaDataOnLoaded(str, str2, mediaData, getListeners());
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        OplusMediaDataFilterEx oplusMediaDataFilterEx;
        this.allEntries.remove(str);
        if (this.userEntries.remove(str) == null || (oplusMediaDataFilterEx = this.oplusMediaDataFilterEx) == null) {
            return;
        }
        oplusMediaDataFilterEx.onMediaDataRemoved(str, z, getListeners());
    }

    public final void onSwipeToDismiss() {
        Log.d("MediaDataFilter", "Media carousel swiped away");
        for (String str : CollectionsKt___CollectionsKt.toSet(this.userEntries.keySet())) {
            MediaDataManager mediaDataManager = getMediaDataManager();
            str.getClass();
            mediaDataManager.mo6089setInactive(str, true, true);
        }
    }

    public final boolean removeListener(MediaDataManager.Listener listener) {
        return this._listeners.remove(listener);
    }

    public final void setMediaDataManager(MediaDataManager mediaDataManager) {
        this.mediaDataManager = mediaDataManager;
    }
}
