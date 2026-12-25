package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.view.View;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EditableBrightnessViewHolder$panelAlphaAnimator$1 implements BiConsumer {
    public static final EditableBrightnessViewHolder$panelAlphaAnimator$1 INSTANCE = new EditableBrightnessViewHolder$panelAlphaAnimator$1();

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ((View) obj).setTransitionAlpha(((Float) obj2).floatValue() / 255.0f);
    }
}
