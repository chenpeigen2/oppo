package com.coui.appcompat.rippleutil;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUIRippleDrawableUtil {
    public static void setIconPressRippleDrawable(int i, View view) {
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(view.getContext());
        cOUIMaskRippleDrawable.setCircleRippleMask(i);
        view.setBackground(new COUIStateEffectDrawable(new Drawable[]{cOUIMaskRippleDrawable}));
        view.setForceDarkAllowed(false);
    }
}
