package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ModernStatusBarViewVisibilityHelper {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public final void setVisibilityState(int i, View view, View view2) {
            if (i == 0) {
                view.setVisibility(0);
                view2.setVisibility(8);
            } else if (i == 1) {
                view.setVisibility(4);
                view2.setVisibility(0);
            } else {
                if (i != 2) {
                    return;
                }
                view.setVisibility(4);
                view2.setVisibility(4);
            }
        }
    }
}
