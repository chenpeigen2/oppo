package com.oplus.systemui.qs.base.res.model;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplusos.systemui.common.util.QSBlurConfigProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class QSDrawableBuilderKt {
    public static final Drawable dialogBuild(QSDrawableBuilder qSDrawableBuilder, View view, boolean z) {
        return qSDrawableBuilder.build(view, z, Integer.valueOf(QSBlurConfigProvider.getDefaultDialogBlurRadius()));
    }
}
