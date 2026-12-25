package com.oplus.systemui.volume.repository;

import com.oplus.systemui.volume.observer.MultiMediaSettingsObserver;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiMediaRepository$mMultiMediaSettingObserverListener$1 implements IObserverListener {
    public /* synthetic */ MultiMediaRepository this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        boolean z2 = MultiMediaSettingsObserver.Companion.getInstance().isMultiMediaSettingsEnabled;
        MultiMediaRepository multiMediaRepository = this.this$0;
        if (!z2) {
            multiMediaRepository.stop();
            return;
        }
        boolean zIsScreenInteractive = multiMediaRepository.isScreenInteractive();
        MultiMediaRepository multiMediaRepository2 = this.this$0;
        if (zIsScreenInteractive) {
            multiMediaRepository2.start();
        } else {
            multiMediaRepository2.stop();
        }
    }
}
