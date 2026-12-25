package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.view.View;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EditableBrightnessViewHolder$panelAlphaAnimator$2 implements Function {
    public static final EditableBrightnessViewHolder$panelAlphaAnimator$2 INSTANCE = new EditableBrightnessViewHolder$panelAlphaAnimator$2();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Float.valueOf(((View) obj).getTransitionAlpha() * 255.0f);
    }
}
