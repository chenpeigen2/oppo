package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaDataCombineLatest implements MediaDataManager.Listener, MediaDeviceManager.Listener {
    private final Set<MediaDataManager.Listener> listeners = new LinkedHashSet();
    private final Map<String, Triple<MediaData, MediaDeviceData, SuggestionData>> entries = new LinkedHashMap();

    public final boolean addListener(MediaDataManager.Listener listener) {
        return this.listeners.add(listener);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager.Listener
    public void onKeyRemoved(String str, boolean z) {
        remove(str, z);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        if (str2 == null || str2.equals(str) || !this.entries.containsKey(str2)) {
            Triple<MediaData, MediaDeviceData, SuggestionData> triple = this.entries.get(str);
            Pair pair = TuplesKt.to(triple != null ? triple.getSecond() : null, triple != null ? triple.getThird() : null);
            this.entries.put(str, new Triple<>(mediaData, (MediaDeviceData) pair.component1(), (SuggestionData) pair.component2()));
            update(str, str);
            return;
        }
        Triple<MediaData, MediaDeviceData, SuggestionData> tripleRemove = this.entries.remove(str2);
        Pair pair2 = TuplesKt.to(tripleRemove != null ? tripleRemove.getSecond() : null, tripleRemove != null ? tripleRemove.getThird() : null);
        this.entries.put(str, new Triple<>(mediaData, (MediaDeviceData) pair2.component1(), (SuggestionData) pair2.component2()));
        update(str, str2);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        remove(str, z);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager.Listener
    public void onMediaDeviceAndSuggestionDataChanged(String str, String str2, MediaDeviceData mediaDeviceData, SuggestionData suggestionData) {
        if (str2 == null || str2.equals(str) || !this.entries.containsKey(str2)) {
            Triple<MediaData, MediaDeviceData, SuggestionData> triple = this.entries.get(str);
            this.entries.put(str, new Triple<>(triple != null ? triple.getFirst() : null, mediaDeviceData, suggestionData));
            update(str, str);
        } else {
            Triple<MediaData, MediaDeviceData, SuggestionData> tripleRemove = this.entries.remove(str2);
            this.entries.put(str, new Triple<>(tripleRemove != null ? tripleRemove.getFirst() : null, mediaDeviceData, suggestionData));
            update(str, str2);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager.Listener
    public void onMediaDeviceChanged(String str, String str2, MediaDeviceData mediaDeviceData) {
        if (str2 == null || str2.equals(str) || !this.entries.containsKey(str2)) {
            Triple<MediaData, MediaDeviceData, SuggestionData> triple = this.entries.get(str);
            Pair pair = TuplesKt.to(triple != null ? triple.getFirst() : null, triple != null ? triple.getThird() : null);
            this.entries.put(str, new Triple<>((MediaData) pair.component1(), mediaDeviceData, (SuggestionData) pair.component2()));
            update(str, str);
            return;
        }
        Triple<MediaData, MediaDeviceData, SuggestionData> tripleRemove = this.entries.remove(str2);
        Pair pair2 = TuplesKt.to(tripleRemove != null ? tripleRemove.getFirst() : null, tripleRemove != null ? tripleRemove.getThird() : null);
        this.entries.put(str, new Triple<>((MediaData) pair2.component1(), mediaDeviceData, (SuggestionData) pair2.component2()));
        update(str, str2);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager.Listener
    public void onSuggestionDataChanged(String str, String str2, SuggestionData suggestionData) {
        if (str2 == null || str2.equals(str) || !this.entries.containsKey(str2)) {
            Triple<MediaData, MediaDeviceData, SuggestionData> triple = this.entries.get(str);
            Pair pair = TuplesKt.to(triple != null ? triple.getFirst() : null, triple != null ? triple.getSecond() : null);
            this.entries.put(str, new Triple<>((MediaData) pair.component1(), (MediaDeviceData) pair.component2(), suggestionData));
            update(str, str);
            return;
        }
        Triple<MediaData, MediaDeviceData, SuggestionData> tripleRemove = this.entries.remove(str2);
        Pair pair2 = TuplesKt.to(tripleRemove != null ? tripleRemove.getFirst() : null, tripleRemove != null ? tripleRemove.getSecond() : null);
        this.entries.put(str, new Triple<>((MediaData) pair2.component1(), (MediaDeviceData) pair2.component2(), suggestionData));
        update(str, str2);
    }

    public final void remove(String str, boolean z) {
        if (this.entries.remove(str) != null) {
            Iterator it = CollectionsKt___CollectionsKt.toSet(this.listeners).iterator();
            while (it.hasNext()) {
                ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, z);
            }
        }
    }

    public final boolean removeListener(MediaDataManager.Listener listener) {
        return this.listeners.remove(listener);
    }

    public final void update(String str, String str2) {
        Triple<MediaData, MediaDeviceData, SuggestionData> triple = this.entries.get(str);
        MediaData first = triple != null ? triple.getFirst() : null;
        Triple<MediaData, MediaDeviceData, SuggestionData> triple2 = this.entries.get(str);
        MediaDeviceData second = triple2 != null ? triple2.getSecond() : null;
        Triple<MediaData, MediaDeviceData, SuggestionData> triple3 = this.entries.get(str);
        SuggestionData third = triple3 != null ? triple3.getThird() : null;
        if (first == null || second == null) {
            return;
        }
        MediaData mediaDataCopy$default = MediaData.copy$default(first, 0, null, null, null, null, null, null, null, null, second, third, null, null, null, 0L, 0L, null, 0, null, 2147459071);
        Iterator it = CollectionsKt___CollectionsKt.toSet(this.listeners).iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataLoaded(str, str2, mediaDataCopy$default, true);
        }
    }
}
