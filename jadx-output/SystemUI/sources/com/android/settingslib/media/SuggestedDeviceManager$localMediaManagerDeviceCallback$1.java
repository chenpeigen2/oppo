package com.android.settingslib.media;

import android.media.SuggestedDeviceInfo;
import com.android.settingslib.media.LocalMediaManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SuggestedDeviceManager$localMediaManagerDeviceCallback$1 implements LocalMediaManager.DeviceCallback {
    public /* synthetic */ SuggestedDeviceManager this$0;

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        boolean zUpdateSuggestedDeviceStateLocked;
        Object obj = this.this$0.lock;
        SuggestedDeviceManager suggestedDeviceManager = this.this$0;
        synchronized (obj) {
            try {
                List list2 = CollectionsKt___CollectionsKt.toList(list);
                if (list2 == null) {
                    list2 = CollectionsKt__CollectionsKt.emptyList();
                }
                suggestedDeviceManager.mediaDevices = list2;
                zUpdateSuggestedDeviceStateLocked = suggestedDeviceManager.updateSuggestedDeviceStateLocked(suggestedDeviceManager.topSuggestion, suggestedDeviceManager.mediaDevices);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zUpdateSuggestedDeviceStateLocked) {
            this.this$0.dispatchOnSuggestedDeviceUpdated();
        }
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceSuggestionsUpdated(List list) {
        boolean zUpdateSuggestedDeviceStateLocked;
        Object obj = this.this$0.lock;
        SuggestedDeviceManager suggestedDeviceManager = this.this$0;
        synchronized (obj) {
            suggestedDeviceManager.topSuggestion = (SuggestedDeviceInfo) CollectionsKt___CollectionsKt.firstOrNull(list);
            zUpdateSuggestedDeviceStateLocked = suggestedDeviceManager.updateSuggestedDeviceStateLocked(suggestedDeviceManager.topSuggestion, suggestedDeviceManager.mediaDevices);
        }
        if (zUpdateSuggestedDeviceStateLocked) {
            this.this$0.dispatchOnSuggestedDeviceUpdated();
        }
    }
}
