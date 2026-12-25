package com.oplus.systemui.shade;

import android.view.View;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationPanelViewControllerExImp$doOnPerDraw$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ BiConsumer $action$inlined;
    public /* synthetic */ float $newHeight$inlined;
    public /* synthetic */ View $view$inlined;

    @Override // java.lang.Runnable
    public final void run() {
        this.$action$inlined.accept(this.$view$inlined, Float.valueOf(this.$newHeight$inlined));
    }
}
