package com.android.systemui.controls.management;

import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ControlsManagementActivityKt {
    public static final void applyInsets(ControlsManagementActivity controlsManagementActivity, int i) {
        ((ViewGroup) controlsManagementActivity.getActivity().requireViewById(i)).setOnApplyWindowInsetsListener(ControlsManagementActivityKt$applyInsets$1$1.INSTANCE);
    }
}
