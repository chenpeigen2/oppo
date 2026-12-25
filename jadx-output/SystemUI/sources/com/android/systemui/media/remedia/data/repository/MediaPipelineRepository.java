package com.android.systemui.media.remedia.data.repository;

import android.content.Context;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.data.model.MediaSortKeyModel;
import com.android.systemui.media.controls.shared.MediaProcessingHelperKt;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.model.UpdateArtInfoModel;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MediaPipelineRepository {
    private final StateFlow allMediaEntries;
    private final StateFlow allowMediaPlayerOnLockscreen;
    private final Context applicationContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Comparator<MediaSortKeyModel> comparator;
    private final StateFlow currentUserEntries;
    private final MutableStateFlow mutableAllEntries;
    private final MutableStateFlow mutableAllowMediaPlayerOnLockscreen;
    private final MutableStateFlow mutableUserEntries;
    private final SecureSettings secureSettings;

    public MediaPipelineRepository(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SecureSettings secureSettings) {
        this.applicationContext = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.secureSettings = secureSettings;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new LinkedHashMap());
        this.mutableUserEntries = MutableStateFlow;
        this.currentUserEntries = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(new LinkedHashMap());
        this.mutableAllEntries = MutableStateFlow2;
        this.allMediaEntries = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this.mutableAllowMediaPlayerOnLockscreen = MutableStateFlow3;
        this.allowMediaPlayerOnLockscreen = FlowKt.asStateFlow(MutableStateFlow3);
        MediaPipelineRepository$special$$inlined$compareByDescending$1 mediaPipelineRepository$special$$inlined$compareByDescending$1 = new MediaPipelineRepository$special$$inlined$compareByDescending$1();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$1 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(0);
        mediaPipelineRepository$special$$inlined$thenByDescending$1.$this_thenByDescending = mediaPipelineRepository$special$$inlined$compareByDescending$1;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$12 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(1);
        mediaPipelineRepository$special$$inlined$thenByDescending$12.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$1;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$13 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(2);
        mediaPipelineRepository$special$$inlined$thenByDescending$13.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$12;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$14 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(3);
        mediaPipelineRepository$special$$inlined$thenByDescending$14.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$13;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$15 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(4);
        mediaPipelineRepository$special$$inlined$thenByDescending$15.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$14;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$16 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(5);
        mediaPipelineRepository$special$$inlined$thenByDescending$16.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$15;
        VarHandle.storeStoreFence();
        MediaPipelineRepository$special$$inlined$thenByDescending$1 mediaPipelineRepository$special$$inlined$thenByDescending$17 = new MediaPipelineRepository$special$$inlined$thenByDescending$1(6);
        mediaPipelineRepository$special$$inlined$thenByDescending$17.$this_thenByDescending = mediaPipelineRepository$special$$inlined$thenByDescending$16;
        VarHandle.storeStoreFence();
        this.comparator = mediaPipelineRepository$special$$inlined$thenByDescending$17;
        BuildersKt.launch$default(coroutineScope, null, null, new MediaPipelineRepository$listenForLockscreenSettingChanges$1(this, null), 3);
    }

    public UpdateArtInfoModel addCurrentUserMediaEntry(MediaData mediaData) {
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) this.mutableUserEntries.getValue());
        MediaData mediaData2 = (MediaData) ((Map) this.mutableUserEntries.getValue()).get(mediaData.getInstanceId());
        linkedHashMap.put(mediaData.getInstanceId(), mediaData);
        this.mutableUserEntries.setValue(linkedHashMap);
        if (mediaData2 != null) {
            return new UpdateArtInfoModel(!MediaProcessingHelperKt.areIconsEqual(this.applicationContext, mediaData.getArtwork(), mediaData2.getArtwork()), !MediaProcessingHelperKt.areIconsEqual(this.applicationContext, mediaData.getAppIcon(), mediaData2.getAppIcon()));
        }
        return null;
    }

    public final void addMediaEntry(String str, MediaData mediaData) {
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) this.mutableAllEntries.getValue());
        linkedHashMap.put(str, mediaData);
        this.mutableAllEntries.setValue(linkedHashMap);
    }

    public abstract void clearCurrentUserMedia();

    public final StateFlow getAllMediaEntries() {
        return this.allMediaEntries;
    }

    public final StateFlow getAllowMediaPlayerOnLockscreen() {
        return this.allowMediaPlayerOnLockscreen;
    }

    public final Comparator<MediaSortKeyModel> getComparator() {
        return this.comparator;
    }

    public final StateFlow getCurrentUserEntries() {
        return this.currentUserEntries;
    }

    public final MutableStateFlow getMutableUserEntries() {
        return this.mutableUserEntries;
    }

    public final boolean hasActiveMedia() {
        Map map = (Map) this.mutableUserEntries.getValue();
        if (map.isEmpty()) {
            return false;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (((MediaData) ((Map.Entry) it.next()).getValue()).getActive()) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasAnyMedia() {
        return !((Map) this.mutableUserEntries.getValue()).entrySet().isEmpty();
    }

    public boolean removeCurrentUserMediaEntry(InstanceId instanceId, MediaData mediaData) {
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) this.mutableUserEntries.getValue());
        if (!linkedHashMap.remove(instanceId, mediaData)) {
            return false;
        }
        this.mutableUserEntries.setValue(linkedHashMap);
        return true;
    }

    public final MediaData removeMediaEntry(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) this.mutableAllEntries.getValue());
        MediaData mediaData = (MediaData) linkedHashMap.remove(str);
        this.mutableAllEntries.setValue(linkedHashMap);
        return mediaData;
    }

    public MediaData removeCurrentUserMediaEntry(InstanceId instanceId) {
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) this.mutableUserEntries.getValue());
        MediaData mediaData = (MediaData) linkedHashMap.remove(instanceId);
        this.mutableUserEntries.setValue(linkedHashMap);
        return mediaData;
    }
}
