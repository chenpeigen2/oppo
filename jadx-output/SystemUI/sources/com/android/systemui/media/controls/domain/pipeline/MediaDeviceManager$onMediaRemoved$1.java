package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceManager$onMediaRemoved$1 implements Runnable {
    public /* synthetic */ String $key;
    public /* synthetic */ MediaDeviceManager.Entry $token;
    public /* synthetic */ boolean $userInitiated;
    public /* synthetic */ MediaDeviceManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$token != null) {
            MediaDeviceManager mediaDeviceManager = this.this$0;
            String str = this.$key;
            boolean z = this.$userInitiated;
            Iterator it = mediaDeviceManager.listeners.iterator();
            while (it.hasNext()) {
                ((MediaDeviceManager.Listener) it.next()).onKeyRemoved(str, z);
            }
        }
    }
}
