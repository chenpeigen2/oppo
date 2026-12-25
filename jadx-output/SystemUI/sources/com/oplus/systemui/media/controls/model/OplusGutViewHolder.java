package com.oplus.systemui.media.controls.model;

import android.view.View;
import com.android.systemui.media.controls.ui.view.GutsViewHolder;
import com.android.systemui.monet.ColorScheme;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGutViewHolder extends GutsViewHolder {
    public static final Companion Companion = new Companion();
    private static final Set<Integer> ids = new LinkedHashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Set<Integer> getIds() {
            return OplusGutViewHolder.ids;
        }
    }

    public OplusGutViewHolder(View view) {
        super(view);
    }

    @Override // com.android.systemui.media.controls.ui.view.GutsViewHolder
    public void marquee(boolean z, long j, String str) {
    }

    @Override // com.android.systemui.media.controls.ui.view.GutsViewHolder
    public void setColors(ColorScheme colorScheme) {
    }

    @Override // com.android.systemui.media.controls.ui.view.GutsViewHolder
    public void setDismissible(boolean z) {
    }
}
