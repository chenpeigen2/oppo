package com.android.systemui.common.ui.binder;

import android.content.res.Resources;
import android.widget.ImageView;
import com.android.systemui.common.shared.model.TintedIcon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TintedIconViewBinder {
    public static final TintedIconViewBinder INSTANCE = new TintedIconViewBinder();

    public final void bind(TintedIcon tintedIcon, ImageView imageView) throws Resources.NotFoundException {
        IconViewBinder.INSTANCE.bind(tintedIcon.getIcon(), imageView);
        Integer tint = tintedIcon.getTint();
        imageView.setImageTintList(tint != null ? imageView.getContext().getColorStateList(tint.intValue()) : null);
    }
}
