package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.binder;

import com.oplus.systemui.statusbar.phone.dynamic.DynamicIcon;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.SysIconModel;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.TipModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class DynamicIconGroupViewBinderKt {
    public static final DynamicIcon toDynamicIcon(SysIconModel sysIconModel) {
        return new DynamicIcon(sysIconModel.getIconSource(), sysIconModel.getSlotDesc(), true);
    }

    public static final DynamicIcon toDynamicIcon(TipModel tipModel) {
        return new DynamicIcon(tipModel.getIconSource(), tipModel.getText(), true);
    }
}
