package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.view.View;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileContentDescriptionViewBinder {
    public static final MobileContentDescriptionViewBinder INSTANCE = new MobileContentDescriptionViewBinder();

    public final void bind(MobileContentDescription mobileContentDescription, View view) {
        view.setContentDescription(mobileContentDescription != null ? mobileContentDescription.loadContentDescription(view.getContext()) : null);
    }
}
