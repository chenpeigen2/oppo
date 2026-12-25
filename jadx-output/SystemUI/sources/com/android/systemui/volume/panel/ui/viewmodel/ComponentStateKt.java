package com.android.systemui.volume.panel.ui.viewmodel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ComponentStateKt {
    public static final String toLogString(ComponentState componentState) {
        return componentState.getKey() + ":visible=" + componentState.isVisible;
    }
}
