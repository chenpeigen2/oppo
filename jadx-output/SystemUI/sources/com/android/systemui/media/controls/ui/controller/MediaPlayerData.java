package com.android.systemui.media.controls.ui.controller;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaPlayerData {
    public static final MediaPlayerData INSTANCE = new MediaPlayerData();
    private static final Comparator<MediaSortKey> comparator;
    public static boolean isSwipedAway;
    private static final Map<String, MediaSortKey> mediaData;
    private static final TreeMap<MediaSortKey, MediaControlPanel> mediaPlayers;
    private static final LinkedHashMap<String, MediaSortKey> visibleMediaPlayers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class MediaSortKey {
        private final MediaData data;
        private final String key;
        public final long updateTime;

        public MediaSortKey(MediaData mediaData, String str, long j) {
            this.data = mediaData;
            this.key = str;
            this.updateTime = j;
        }

        public final MediaData component1() {
            return this.data;
        }

        public final String component2() {
            return this.key;
        }

        public final MediaSortKey copy(MediaData mediaData, String str, long j) {
            return new MediaSortKey(mediaData, str, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaSortKey)) {
                return false;
            }
            MediaSortKey mediaSortKey = (MediaSortKey) obj;
            return Intrinsics.areEqual(this.data, mediaSortKey.data) && Intrinsics.areEqual(this.key, mediaSortKey.key) && this.updateTime == mediaSortKey.updateTime;
        }

        public final MediaData getData() {
            return this.data;
        }

        public final String getKey() {
            return this.key;
        }

        public final long getUpdateTime() {
            return this.updateTime;
        }

        public final int hashCode() {
            return Long.hashCode(this.updateTime) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.data.hashCode() * 31, 31, this.key);
        }

        public String toString() {
            MediaData mediaData = this.data;
            String str = this.key;
            StringBuilder sb = new StringBuilder("MediaSortKey(data=");
            sb.append(mediaData);
            sb.append(", key=");
            sb.append(str);
            sb.append(", updateTime=");
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.updateTime, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaPlayerData$moveIfExists$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Callable {
        public /* synthetic */ String $newKey;
        public /* synthetic */ String $oldKey;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            switch (this.$r8$classId) {
                case 0:
                    String str = this.$oldKey;
                    String str2 = this.$newKey;
                    Set setKeySet = MediaPlayerData.mediaData.keySet();
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("normal: remove failed, oldKey = ", str, ", newKey = ", str2, ", MediaDataMap = ");
                    sbM.append(setKeySet);
                    return sbM.toString();
                default:
                    String str3 = this.$oldKey;
                    String str4 = this.$newKey;
                    Set setKeySet2 = MediaPlayerData.mediaData.keySet();
                    StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("normal: remove success, oldKey = ", str3, ", newKey = ", str4, ", MediaDataMap = ");
                    sbM2.append(setKeySet2);
                    return sbM2.toString();
            }
        }
    }

    static {
        MediaPlayerData$special$$inlined$compareByDescending$1 mediaPlayerData$special$$inlined$compareByDescending$1 = new MediaPlayerData$special$$inlined$compareByDescending$1();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$1 = new MediaPlayerData$special$$inlined$thenByDescending$1(0);
        mediaPlayerData$special$$inlined$thenByDescending$1.$this_thenByDescending = mediaPlayerData$special$$inlined$compareByDescending$1;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$12 = new MediaPlayerData$special$$inlined$thenByDescending$1(1);
        mediaPlayerData$special$$inlined$thenByDescending$12.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$1;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$13 = new MediaPlayerData$special$$inlined$thenByDescending$1(2);
        mediaPlayerData$special$$inlined$thenByDescending$13.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$12;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$14 = new MediaPlayerData$special$$inlined$thenByDescending$1(3);
        mediaPlayerData$special$$inlined$thenByDescending$14.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$13;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$15 = new MediaPlayerData$special$$inlined$thenByDescending$1(4);
        mediaPlayerData$special$$inlined$thenByDescending$15.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$14;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$16 = new MediaPlayerData$special$$inlined$thenByDescending$1(5);
        mediaPlayerData$special$$inlined$thenByDescending$16.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$15;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$17 = new MediaPlayerData$special$$inlined$thenByDescending$1(6);
        mediaPlayerData$special$$inlined$thenByDescending$17.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$16;
        VarHandle.storeStoreFence();
        comparator = mediaPlayerData$special$$inlined$thenByDescending$17;
        mediaPlayers = new TreeMap<>(mediaPlayerData$special$$inlined$thenByDescending$17);
        mediaData = new LinkedHashMap();
        visibleMediaPlayers = new LinkedHashMap<>();
    }

    private MediaPlayerData() {
    }

    public final void addMediaPlayer(String str, MediaData mediaData2, MediaControlPanel mediaControlPanel, SystemClock systemClock, MediaCarouselControllerLogger mediaCarouselControllerLogger) {
        long jCurrentTimeMillis;
        Map<String, MediaSortKey> map = mediaData;
        MediaSortKey mediaSortKey = map.get(str);
        if (mediaSortKey == null || !mediaData2.getMediaDataEx().getNoUpdateTime()) {
            ((SystemClockImpl) systemClock).getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = mediaSortKey.getUpdateTime();
        }
        MediaControlPanel mediaControlPanelRemoveMediaPlayer = removeMediaPlayer(str, false);
        if (mediaControlPanelRemoveMediaPlayer != null && !mediaControlPanelRemoveMediaPlayer.equals(mediaControlPanel)) {
            if (mediaCarouselControllerLogger != null) {
                mediaCarouselControllerLogger.logPotentialMemoryLeak(str);
            }
            mediaControlPanelRemoveMediaPlayer.onDestroy();
        }
        MediaSortKey mediaSortKey2 = new MediaSortKey(mediaData2, str, jCurrentTimeMillis);
        map.put(str, mediaSortKey2);
        mediaPlayers.put(mediaSortKey2, mediaControlPanel);
        visibleMediaPlayers.put(str, mediaSortKey2);
    }

    public final void clear() {
        mediaData.clear();
        mediaPlayers.clear();
        visibleMediaPlayers.clear();
    }

    public final Set<String> dataKeys() {
        return mediaData.keySet();
    }

    public final MediaData getFirstActiveMediaData() {
        Iterator<T> it = mediaPlayers.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((MediaSortKey) entry.getKey()).getData().getActive()) {
                return ((MediaSortKey) entry.getKey()).getData();
            }
        }
        return null;
    }

    public final MediaControlPanel getMediaControlPanel(int i) {
        return mediaPlayers.get(CollectionsKt___CollectionsKt.elementAt(visiblePlayerKeys(), i));
    }

    public final MediaControlPanel getMediaPlayer(String str) {
        MediaSortKey mediaSortKey = mediaData.get(str);
        if (mediaSortKey != null) {
            return mediaPlayers.get(mediaSortKey);
        }
        return null;
    }

    public final int getMediaPlayerIndex(String str) {
        MediaSortKey mediaSortKey = mediaData.get(str);
        int i = 0;
        for (Object obj : mediaPlayers.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            if (Intrinsics.areEqual(((Map.Entry) obj).getKey(), mediaSortKey)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public final List<Pair<String, MediaData>> mediaData() {
        Set<Map.Entry<String, MediaSortKey>> setEntrySet = mediaData.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new Pair(entry.getKey(), ((MediaSortKey) entry.getValue()).getData()));
        }
        return arrayList;
    }

    public final void moveIfExists(String str, String str2, MediaCarouselControllerLogger mediaCarouselControllerLogger) {
        if (str == null || str.equals(str2)) {
            return;
        }
        LinkedHashMap<String, MediaSortKey> linkedHashMap = visibleMediaPlayers;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        Iterator<T> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            if (Intrinsics.areEqual(str3, str)) {
                str3 = str2;
            }
            linkedHashMap2.put(str3, entry.getValue());
        }
        LinkedHashMap<String, MediaSortKey> linkedHashMap3 = visibleMediaPlayers;
        linkedHashMap3.clear();
        linkedHashMap3.putAll(linkedHashMap2);
        Map<String, MediaSortKey> map = mediaData;
        MediaSortKey mediaSortKeyRemove = map.remove(str);
        int i = 0;
        if (mediaSortKeyRemove == null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
            anonymousClass2.$oldKey = str;
            anonymousClass2.$newKey = str2;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug("MediaCarouselController", anonymousClass2);
            return;
        }
        MediaControlPanel mediaControlPanelRemoveMediaPlayer = INSTANCE.removeMediaPlayer(str2, false);
        if (mediaControlPanelRemoveMediaPlayer != null) {
            if (mediaCarouselControllerLogger != null) {
                mediaCarouselControllerLogger.logPotentialMemoryLeak(str2);
            }
            mediaControlPanelRemoveMediaPlayer.onDestroy();
        }
        map.put(str2, mediaSortKeyRemove);
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.$oldKey = str;
        anonymousClass22.$newKey = str2;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug("MediaCarouselController", anonymousClass22);
    }

    public final List<Pair<MediaSortKey, MediaControlPanel>> playerEntries() {
        List<Map.Entry> listTake = CollectionsKt___CollectionsKt.take(mediaPlayers.entrySet(), 3);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
        for (Map.Entry entry : listTake) {
            arrayList.add(TuplesKt.to(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    public final Set<MediaSortKey> playerKeys() {
        return mediaPlayers.keySet();
    }

    public final List<MediaControlPanel> players() {
        return CollectionsKt___CollectionsKt.take(mediaPlayers.values(), 3);
    }

    public final MediaControlPanel removeMediaPlayer(String str, boolean z) {
        MediaSortKey mediaSortKeyRemove = mediaData.remove(str);
        if (mediaSortKeyRemove == null) {
            return null;
        }
        if (z) {
            visibleMediaPlayers.remove(str);
        }
        return mediaPlayers.remove(mediaSortKeyRemove);
    }

    public final void setSwipedAway$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(boolean z) {
        isSwipedAway = z;
    }

    public final void updateVisibleMediaPlayers() {
        visibleMediaPlayers.clear();
        for (MediaSortKey mediaSortKey : playerKeys()) {
            visibleMediaPlayers.put(mediaSortKey.getKey(), mediaSortKey);
        }
    }

    public final Collection<MediaSortKey> visiblePlayerKeys() {
        return visibleMediaPlayers.values();
    }
}
