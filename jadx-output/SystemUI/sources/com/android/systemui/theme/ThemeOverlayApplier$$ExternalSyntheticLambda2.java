package com.android.systemui.theme;

import android.os.UserHandle;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ThemeOverlayApplier$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ ThemeOverlayApplier f$0;
    public /* synthetic */ List f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ThemeOverlayApplier themeOverlayApplier = this.f$0;
        this.f$1.addAll(themeOverlayApplier.mOverlayManager.getOverlayInfosForTarget((String) obj, UserHandle.SYSTEM));
    }
}
