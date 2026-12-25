package com.oplus.systemui.keyguard.wallpaper.pictorial;

import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PictorialMediator$$ExternalSyntheticLambda3 implements IObserverListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PictorialMediator f$0;

    public /* synthetic */ PictorialMediator$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        int i = this.$r8$classId;
        PictorialMediator pictorialMediator = this.f$0;
        switch (i) {
            case 0:
                AtomicBoolean atomicBoolean = PictorialMediator.sPictorialFestivalWallpaperUsed;
                PictorialMediator$$ExternalSyntheticLambda1 pictorialMediator$$ExternalSyntheticLambda1 = new PictorialMediator$$ExternalSyntheticLambda1(1);
                pictorialMediator$$ExternalSyntheticLambda1.f$0 = pictorialMediator;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(pictorialMediator$$ExternalSyntheticLambda1);
                break;
            default:
                pictorialMediator.setChildModeOplusGLStatus(ChildrenModeObserver.getInstance().mIsChildrenMode);
                break;
        }
    }
}
