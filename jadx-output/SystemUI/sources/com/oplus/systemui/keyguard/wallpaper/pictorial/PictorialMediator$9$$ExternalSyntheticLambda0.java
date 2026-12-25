package com.oplus.systemui.keyguard.wallpaper.pictorial;

import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PictorialMediator$9$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PictorialMediator.AnonymousClass9 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PictorialMediator.AnonymousClass9 anonymousClass9 = this.f$0;
        switch (i) {
            case 0:
                PictorialMediator pictorialMediator = anonymousClass9.this$0;
                AtomicBoolean atomicBoolean = PictorialMediator.sPictorialFestivalWallpaperUsed;
                pictorialMediator.doLiveCheck();
                break;
            default:
                PictorialMediator pictorialMediator2 = anonymousClass9.this$0;
                AtomicBoolean atomicBoolean2 = PictorialMediator.sPictorialFestivalWallpaperUsed;
                pictorialMediator2.doLiveCheck();
                break;
        }
    }
}
