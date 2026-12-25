package com.oplusos.systemui.common.blurability.screenshot;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StaticBlurManager$copyViewAndBlur$3$2$1 implements Runnable {
    public /* synthetic */ Function1 $it;
    public /* synthetic */ StaticBlurManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$it.invoke(this.this$0.getScreenBlurredBitmap());
    }
}
