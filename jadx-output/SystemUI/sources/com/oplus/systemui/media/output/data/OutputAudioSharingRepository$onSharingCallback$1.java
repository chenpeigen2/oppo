package com.oplus.systemui.media.output.data;

import java.lang.ref.WeakReference;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OutputAudioSharingRepository$onSharingCallback$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean $result;
    public /* synthetic */ OutputAudioSharingRepository this$0;

    public /* synthetic */ OutputAudioSharingRepository$onSharingCallback$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Consumer consumer;
        switch (this.$r8$classId) {
            case 0:
                WeakReference weakReference = this.this$0.sharingCallback;
                if (weakReference != null && (consumer = (Consumer) weakReference.get()) != null) {
                    consumer.accept(Boolean.valueOf(this.$result));
                }
                this.this$0.sharingCallback = null;
                break;
            default:
                OutputAudioSharingRepository.access$onSharingCallback(this.this$0, this.$result);
                break;
        }
    }
}
