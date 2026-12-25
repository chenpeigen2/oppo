package com.oplus.systemui.volume.appsettings;

import com.oplus.systemui.volume.manager.VolumeManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBlockVolumeUiAppSettingsHandler$volumeInterceptCallback$1 implements VolumeManager.CallBack {
    public /* synthetic */ OplusBlockVolumeUiAppSettingsHandler this$0;

    @Override // com.oplus.systemui.volume.manager.VolumeManager.CallBack
    public final boolean isAllowedVolumeShow() {
        return !this.this$0.effectiveBlock;
    }
}
