package com.oplus.systemui.plugins.qs.customize.view.viewholder.preview;

import android.content.Context;
import com.android.systemui.R;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PreViewBigTileViewHolder$bgViewInfoProvider$2$1 implements Function {
    public static final PreViewBigTileViewHolder$bgViewInfoProvider$2$1 INSTANCE = new PreViewBigTileViewHolder$bgViewInfoProvider$2$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Float.valueOf(((Context) obj).getResources().getDimension(R.dimen.qs_quick_cornerradius));
    }
}
