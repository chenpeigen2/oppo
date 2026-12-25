package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceManager$Entry$configListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ MediaDeviceManager.Entry this$0;
    public /* synthetic */ MediaDeviceManager this$1;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        MediaDeviceManager.Entry entry = this.this$0;
        int i = MediaDeviceManager.Entry.$r8$clinit;
        entry.updateCurrent(true);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        MediaDeviceManager.Entry entry = this.this$0;
        entry.isThemeChange = true;
        Executor executor = this.this$1.bgExecutor;
        MediaDeviceManager$Entry$onDeviceListUpdate$1 mediaDeviceManager$Entry$onDeviceListUpdate$1 = new MediaDeviceManager$Entry$onDeviceListUpdate$1(1);
        mediaDeviceManager$Entry$onDeviceListUpdate$1.this$0 = entry;
        VarHandle.storeStoreFence();
        executor.execute(mediaDeviceManager$Entry$onDeviceListUpdate$1);
    }
}
