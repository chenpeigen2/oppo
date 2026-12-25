package com.oplus.systemui.plugins.qs.customize.view.animation.deform.callback;

import android.view.View;
import com.oplusos.systemui.common.model.SpanSize;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IFixedResizeHelperCallback {
    View getInnerViewAttachedData(SpanSize spanSize);

    void recycle(View view);

    void setDeforming(boolean z);

    void setRemoveIconTranslationX(float f);
}
