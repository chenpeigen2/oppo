package com.android.systemui.controls.management;

import android.content.ComponentName;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.util.PluralMessageFormaterKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FavoritesRenderer {
    private final Function1 favoriteFunction;
    private final Resources resources;

    public FavoritesRenderer(Resources resources, Function1 function1) {
        this.resources = resources;
        this.favoriteFunction = function1;
    }

    public final String renderFavoritesForComponent(ComponentName componentName) {
        int iIntValue = ((Number) this.favoriteFunction.invoke(componentName)).intValue();
        if (iIntValue != 0) {
            return PluralMessageFormaterKt.icuMessageFormat(this.resources, R.string.controls_number_of_favorites, iIntValue);
        }
        return null;
    }
}
