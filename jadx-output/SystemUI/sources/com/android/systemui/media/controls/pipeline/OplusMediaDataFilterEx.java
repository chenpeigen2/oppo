package com.android.systemui.media.controls.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusMediaDataFilterEx {
    public void dispatchMediaDataOnLoaded(String str, String str2, MediaData mediaData, Set<? extends MediaDataManager.Listener> set) {
    }

    public void dispatchMediaDataOnRemove(String str, boolean z, Set<? extends MediaDataManager.Listener> set) {
    }

    public boolean filterMediaData(String str, String str2, MediaData mediaData, Set<? extends MediaDataManager.Listener> set) {
        return true;
    }

    public MediaData getCurData() {
        return null;
    }

    public String getCurKeyHandling() {
        return null;
    }

    public String getCurOldKey() {
        return null;
    }

    public void loadCurrentMediaData(MediaDataManager.Listener listener) {
    }

    public void onMediaDataRemoved(String str, boolean z, Set<? extends MediaDataManager.Listener> set) {
    }

    public void removePlayer(String str, boolean z, Set<? extends MediaDataManager.Listener> set) {
    }
}
