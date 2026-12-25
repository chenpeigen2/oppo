package com.oplus.systemui.statusbar.notification.power;

import android.media.SoundPool;
import android.os.Handler;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPowerUISoundUtil$ensureSoundPool$2 implements SoundPool.OnLoadCompleteListener {
    public /* synthetic */ OplusPowerUISoundUtil this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil$ensureSoundPool$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $sampleId;
        public /* synthetic */ int $status;
        public /* synthetic */ OplusPowerUISoundUtil this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.soundUtil == null) {
                return;
            }
            boolean z = this.$status == 0;
            this.this$0.soundPreparedMap.put(Integer.valueOf(this.$sampleId), Boolean.valueOf(z));
            if (this.this$0.preloadedSoundIds.contains(Integer.valueOf(this.$sampleId))) {
                return;
            }
            this.this$0.playSoundId(this.$sampleId, z);
        }
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
        Handler handler = this.this$0.bgHandler;
        if (handler != null) {
            OplusPowerUISoundUtil oplusPowerUISoundUtil = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = oplusPowerUISoundUtil;
            anonymousClass1.$status = i2;
            anonymousClass1.$sampleId = i;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
    }
}
