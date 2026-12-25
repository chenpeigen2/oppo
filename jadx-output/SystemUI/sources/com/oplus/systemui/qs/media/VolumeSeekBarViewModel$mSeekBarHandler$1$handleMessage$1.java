package com.oplus.systemui.qs.media;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class VolumeSeekBarViewModel$mSeekBarHandler$1$handleMessage$1 implements Runnable {
    public /* synthetic */ int $curLevel;
    public /* synthetic */ VolumeSeekBarViewModel this$0;

    @Override // java.lang.Runnable
    public final void run() {
        VolumeSeekBarViewModel.access$applyInitCurrentVolume(this.this$0, this.$curLevel);
    }
}
