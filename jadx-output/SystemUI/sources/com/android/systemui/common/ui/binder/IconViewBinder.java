package com.android.systemui.common.ui.binder;

import android.content.res.Resources;
import android.widget.ImageView;
import com.android.systemui.common.shared.model.Icon;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class IconViewBinder {
    public static final IconViewBinder INSTANCE = new IconViewBinder();

    public final void bind(Icon icon, ImageView imageView) throws Resources.NotFoundException {
        ContentDescriptionViewBinder.INSTANCE.bind(icon.getContentDescription(), imageView);
        if (icon instanceof Icon.Loaded) {
            imageView.setImageDrawable(((Icon.Loaded) icon).getDrawable());
        } else if (icon instanceof Icon.Resource) {
            imageView.setImageResource(((Icon.Resource) icon).getResId().intValue());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }
}
