package com.oplus.systemui.plugins.qs.customize.view.deformation;

import com.oplusos.systemui.common.model.SpanSize;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IDeformationCallback extends IDeformStateChanged {
    List<SpanSize> getActualSupportSize(List<SpanSize> list);

    void onSizeUpdated(SpanSize spanSize);
}
