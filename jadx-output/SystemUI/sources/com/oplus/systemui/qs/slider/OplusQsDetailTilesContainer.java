package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailTilesContainer extends FrameLayout {
    public OplusQsDetailLayoutHelper locationHelper;

    public OplusQsDetailTilesContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final OplusQsDetailLayoutHelper getLocationHelper() {
        OplusQsDetailLayoutHelper oplusQsDetailLayoutHelper = this.locationHelper;
        if (oplusQsDetailLayoutHelper != null) {
            return oplusQsDetailLayoutHelper;
        }
        return null;
    }

    public final List<Integer> locationLayout(int i) {
        return getLocationHelper().isLandscapeLayout ? getLocationHelper().landscapeCalculateTilesLayout(i) : getLocationHelper().portraitCalculateTilesLayout(i);
    }

    public final void setLocationHelper(OplusQsDetailLayoutHelper oplusQsDetailLayoutHelper) {
        this.locationHelper = oplusQsDetailLayoutHelper;
    }
}
