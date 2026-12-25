package com.oplus.systemui.keyguard.wallpaper.pictorial;

import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PictorialMediator$$ExternalSyntheticLambda11 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PictorialMediator.IPictorialMediatorCallback iPictorialMediatorCallback = (PictorialMediator.IPictorialMediatorCallback) obj;
        switch (this.$r8$classId) {
            case 0:
                AtomicBoolean atomicBoolean = PictorialMediator.sPictorialFestivalWallpaperUsed;
                iPictorialMediatorCallback.onSwitchPictorialApp();
                break;
            case 1:
                AtomicBoolean atomicBoolean2 = PictorialMediator.sPictorialFestivalWallpaperUsed;
                iPictorialMediatorCallback.getClass();
                break;
            default:
                iPictorialMediatorCallback.onFingerPrintIconChanged();
                break;
        }
    }
}
