package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import java.util.function.Consumer;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EditableBrightnessViewHolder$panelAlphaInPropertiesAnimation$1 implements Consumer {
    public /* synthetic */ EditableBrightnessViewHolder this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Function0 function0 = this.this$0.endAction;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
