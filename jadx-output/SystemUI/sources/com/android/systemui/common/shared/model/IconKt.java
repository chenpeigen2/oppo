package com.android.systemui.common.shared.model;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.core.graphics.drawable.DrawableKt;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class IconKt {
    public static final Icon.Loaded asIcon(Drawable drawable, ContentDescription contentDescription, Integer num, String str) {
        return new Icon.Loaded(drawable, contentDescription, num, str);
    }

    public static /* synthetic */ Icon.Loaded asIcon$default(Drawable drawable, ContentDescription.Loaded loaded, Integer num, String str, int i) {
        if ((i & 1) != 0) {
            loaded = null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return asIcon(drawable, loaded, num, str);
    }

    public static final ImageBitmap asImageBitmap(Icon.Loaded loaded) {
        Drawable drawable = loaded.getDrawable();
        if (drawable instanceof BitmapDrawable) {
            return AndroidImageBitmap_androidKt.asImageBitmap(((BitmapDrawable) drawable).getBitmap());
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        Integer numValueOf = Integer.valueOf(intrinsicWidth);
        if (intrinsicWidth <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 1;
        int intrinsicWidth2 = drawable.getIntrinsicWidth();
        Integer numValueOf2 = intrinsicWidth2 > 0 ? Integer.valueOf(intrinsicWidth2) : null;
        return AndroidImageBitmap_androidKt.asImageBitmap(DrawableKt.toBitmap$default(drawable, iIntValue, numValueOf2 != null ? numValueOf2.intValue() : 1, 4));
    }

    public static final Icon copy(Icon icon, ContentDescription contentDescription) {
        if (icon instanceof Icon.Loaded) {
            return Icon.Loaded.copy$default((Icon.Loaded) icon, null, contentDescription, 13);
        }
        if (icon instanceof Icon.Resource) {
            Icon.Resource resource = (Icon.Resource) icon;
            return resource.copy(resource.resId, contentDescription);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
