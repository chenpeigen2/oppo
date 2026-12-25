package com.oplus.systemui.qs.base.res.model;

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface QSDrawableBuilder {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Empty implements QSDrawableBuilder {
        public static final Empty INSTANCE = new Empty();

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableBuilder
        public /* bridge */ /* synthetic */ Drawable build(View view, boolean z, Integer num) {
            return super.build(view, z, num);
        }
    }

    static /* synthetic */ Drawable build$default(QSDrawableBuilder qSDrawableBuilder, View view, boolean z, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        return qSDrawableBuilder.build(view, z, null);
    }

    default Drawable build(View view, boolean z, Integer num) {
        return null;
    }
}
