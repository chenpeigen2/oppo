package com.android.systemui.shade;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusShadeExpansionStateManagerEx {
    public ShadeExpansionChangeEvent getShadeExpansionChangeEvent() {
        return null;
    }

    public boolean isShadeClosed(PanelType panelType, int i) {
        return i == 0;
    }

    public boolean onPanelExpansionChanged(float f, boolean z, int i, boolean z2, String str, PanelType panelType, Function1 function1, Function1 function12, Function1 function13) {
        return false;
    }

    public boolean onShadeExpansionFullyChanged(boolean z, PanelType panelType, Function1 function1) {
        return false;
    }

    public boolean updateState(PanelType panelType, int i, Function1 function1, Function1 function12) {
        return false;
    }
}
