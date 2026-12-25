package com.android.systemui.media.controls.data.repository;

import com.android.systemui.Dumpable;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDataRepository implements Dumpable {
    private final MutableStateFlow _mediaEntries;
    private final StateFlow mediaEntries;

    public MediaDataRepository(DumpManager dumpManager) {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new LinkedHashMap());
        this._mediaEntries = MutableStateFlow;
        this.mediaEntries = FlowKt.asStateFlow(MutableStateFlow);
        dumpManager.registerNormalDumpable("MediaDataRepository", this);
    }

    public final MediaData addMediaEntry(String str, MediaData mediaData) {
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) this._mediaEntries.getValue());
        MediaData mediaData2 = (MediaData) linkedHashMap.put(str, mediaData);
        this._mediaEntries.setValue(linkedHashMap);
        return mediaData2;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("mediaEntries: ", this.mediaEntries.getValue(), printWriter);
    }

    public final StateFlow getMediaEntries() {
        return this.mediaEntries;
    }

    public final MediaData removeMediaEntry(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) this._mediaEntries.getValue());
        MediaData mediaData = (MediaData) linkedHashMap.remove(str);
        this._mediaEntries.setValue(linkedHashMap);
        return mediaData;
    }
}
