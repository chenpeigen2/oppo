package com.oplus.systemui.keyguard.wallpaper.pictorial;

import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PictorialMediator$3$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((PictorialMediator.IPictorialMediatorCallback) obj).onMessageViewInfoChanged((PictorialMessageViewInfo) obj2);
                break;
            default:
                ((PictorialMediator.IPictorialMediatorCallback) obj).onPictorialGuideInfoChanged((PictorialGuideEntity) obj2);
                break;
        }
    }
}
