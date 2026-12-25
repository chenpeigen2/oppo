package com.oplus.systemui.separate;

import android.view.View;
import com.coui.animatekit.progressive.HorizontalProgressiveAnimHelper;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HorizontalProgressiveAnimController$resetHelper$1$1 implements Consumer {
    public /* synthetic */ HorizontalProgressiveAnimHelper $tmp0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.$tmp0.unregister((View) obj);
    }
}
