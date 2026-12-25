package com.android.systemui.qs;

import android.graphics.drawable.Drawable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class QSTileIconKt {
    public static final QSTile.Icon asQSTileIcon(Icon icon) {
        if (!(icon instanceof Icon.Loaded)) {
            if (icon instanceof Icon.Resource) {
                return QSTileImpl.ResourceIcon.get(((Icon.Resource) icon).getResId().intValue());
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Icon.Loaded loaded = (Icon.Loaded) icon;
        if (loaded.getResId() == null) {
            return new QSTileImpl.DrawableIcon(loaded.getDrawable());
        }
        Drawable drawable = loaded.getDrawable();
        Integer resId = loaded.getResId();
        resId.getClass();
        return new QSTileImpl.DrawableIconWithRes(drawable, resId.intValue());
    }
}
