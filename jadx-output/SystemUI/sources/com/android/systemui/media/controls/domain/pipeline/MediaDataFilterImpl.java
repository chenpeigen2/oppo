package com.android.systemui.media.controls.domain.pipeline;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.annotations.KeepForWeakReference;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.repository.MediaPipelineRepository;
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
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDataFilterImpl implements MediaDataManager.Listener {
    private final Set<MediaDataProcessor.Listener> _listeners = new LinkedHashSet();
    private final Executor executor;
    private final NotificationLockscreenUserManager lockscreenUserManager;
    public MediaDataProcessor mediaDataProcessor;
    private final MediaLogger mediaLogger;
    private final MediaPipelineRepository mediaPipelineRepository;

    @KeepForWeakReference
    private final MediaDataFilterImpl$userTrackerCallback$1 userTrackerCallback;

    public MediaDataFilterImpl(UserTracker userTracker, NotificationLockscreenUserManager notificationLockscreenUserManager, Executor executor, MediaPipelineRepository mediaPipelineRepository, MediaLogger mediaLogger) {
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.executor = executor;
        this.mediaPipelineRepository = mediaPipelineRepository;
        this.mediaLogger = mediaLogger;
        MediaDataFilterImpl$userTrackerCallback$1 mediaDataFilterImpl$userTrackerCallback$1 = new MediaDataFilterImpl$userTrackerCallback$1();
        mediaDataFilterImpl$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = mediaDataFilterImpl$userTrackerCallback$1;
        userTracker.addCallback(mediaDataFilterImpl$userTrackerCallback$1, executor);
    }

    public final boolean addListener(MediaDataProcessor.Listener listener) {
        return this._listeners.add(listener);
    }

    public final Set<MediaDataProcessor.Listener> getListeners() {
        return CollectionsKt___CollectionsKt.toSet(this._listeners);
    }

    public final MediaDataProcessor getMediaDataProcessor() {
        MediaDataProcessor mediaDataProcessor = this.mediaDataProcessor;
        if (mediaDataProcessor != null) {
            return mediaDataProcessor;
        }
        return null;
    }

    @VisibleForTesting
    public final void handleProfileChanged$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        boolean zIsUserRunning;
        for (Map.Entry entry : ((Map) this.mediaPipelineRepository.getAllMediaEntries().getValue()).entrySet()) {
            String str = (String) entry.getKey();
            MediaData mediaData = (MediaData) entry.getValue();
            NotificationLockscreenUserManager notificationLockscreenUserManager = this.lockscreenUserManager;
            int userId = mediaData.getUserId();
            NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = (NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager;
            synchronized (notificationLockscreenUserManagerImpl.mLock) {
                zIsUserRunning = notificationLockscreenUserManagerImpl.mUserManager.isUserRunning(userId);
            }
            if (!zIsUserRunning) {
                this.mediaPipelineRepository.removeCurrentUserMediaEntry(mediaData.getInstanceId(), mediaData);
                this.mediaLogger.logMediaRemoved(mediaData.getInstanceId(), "Removing " + str + " after profile change");
                Iterator<T> it = getListeners().iterator();
                while (it.hasNext()) {
                    ((MediaDataProcessor.Listener) it.next()).onMediaDataRemoved(str, false);
                }
            }
        }
    }

    @VisibleForTesting
    public final void handleUserSwitched$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        Set<MediaDataProcessor.Listener> listeners = getListeners();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((Map) this.mediaPipelineRepository.getCurrentUserEntries().getValue()).keySet());
        this.mediaPipelineRepository.clearCurrentUserMedia();
        Iterator it = mutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InstanceId instanceId = (InstanceId) it.next();
            this.mediaLogger.logMediaRemoved(instanceId, "Removing media after user change");
            Map map = (Map) this.mediaPipelineRepository.getAllMediaEntries().getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (Intrinsics.areEqual(((MediaData) entry.getValue()).getInstanceId(), instanceId)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            String str = linkedHashMap.isEmpty() ? null : (String) CollectionsKt___CollectionsKt.first(linkedHashMap.keySet());
            if (str != null) {
                Iterator<T> it2 = listeners.iterator();
                while (it2.hasNext()) {
                    ((MediaDataProcessor.Listener) it2.next()).onMediaDataRemoved(str, false);
                }
            }
        }
        for (Map.Entry entry2 : ((Map) this.mediaPipelineRepository.getAllMediaEntries().getValue()).entrySet()) {
            String str2 = (String) entry2.getKey();
            MediaData mediaData = (MediaData) entry2.getValue();
            if (((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).isCurrentProfile(mediaData.getUserId())) {
                this.mediaPipelineRepository.addCurrentUserMediaEntry(mediaData);
                this.mediaLogger.logMediaLoaded(mediaData.getInstanceId(), mediaData.getActive(), Bundler$$ExternalSyntheticOutline0.m("Re-adding ", str2, " after user change"));
                Iterator<T> it3 = listeners.iterator();
                while (it3.hasNext()) {
                    ((MediaDataProcessor.Listener) it3.next()).onMediaDataLoaded(str2, null, mediaData, true);
                }
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        if (str2 != null && !str2.equals(str)) {
            this.mediaPipelineRepository.removeMediaEntry(str2);
        }
        this.mediaPipelineRepository.addMediaEntry(str, mediaData);
        if (!((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).isCurrentProfile(mediaData.getUserId()) || (OsBinderCacheUtils.getCurrentUserId() != mediaData.getUserId() && !OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(mediaData.getUserId())))) {
            OplusNotificationLogger.logMediaPanelNotShow("MediaDataFilter", "isCurrentProfile fail,userId=" + mediaData.getUserId());
            return;
        }
        this.mediaPipelineRepository.addCurrentUserMediaEntry(mediaData);
        this.mediaLogger.logMediaLoaded(mediaData.getInstanceId(), mediaData.getActive(), "loading media");
        this.mediaLogger.logMediaNotificationExitedPipeline(mediaData.getPackageName(), mediaData.getSong());
        Iterator<T> it = getListeners().iterator();
        while (it.hasNext()) {
            ((MediaDataProcessor.Listener) it.next()).onMediaDataLoaded(str, str2, mediaData, true);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        MediaData mediaDataRemoveMediaEntry = this.mediaPipelineRepository.removeMediaEntry(str);
        if (mediaDataRemoveMediaEntry != null) {
            InstanceId instanceId = mediaDataRemoveMediaEntry.getInstanceId();
            if (this.mediaPipelineRepository.removeCurrentUserMediaEntry(instanceId) != null) {
                this.mediaLogger.logMediaRemoved(instanceId, "removing media card");
                Iterator<T> it = getListeners().iterator();
                while (it.hasNext()) {
                    ((MediaDataProcessor.Listener) it.next()).onMediaDataRemoved(str, z);
                }
            }
        }
    }

    public final void onSwipeToDismiss() {
        Log.d("MediaDataFilter", "Media carousel swiped away");
        for (Map.Entry entry : ((Map) this.mediaPipelineRepository.getAllMediaEntries().getValue()).entrySet()) {
            String str = (String) entry.getKey();
            if (((Map) this.mediaPipelineRepository.getCurrentUserEntries().getValue()).containsKey(((MediaData) entry.getValue()).getInstanceId())) {
                getMediaDataProcessor().setInactive(str, true, true);
            }
        }
    }

    public final boolean removeListener(MediaDataProcessor.Listener listener) {
        return this._listeners.remove(listener);
    }

    public final void setMediaDataProcessor(MediaDataProcessor mediaDataProcessor) {
        this.mediaDataProcessor = mediaDataProcessor;
    }
}
