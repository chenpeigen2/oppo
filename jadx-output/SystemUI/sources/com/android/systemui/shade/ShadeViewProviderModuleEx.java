package com.android.systemui.shade;

import android.view.View;
import android.view.ViewStub;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShadeViewProviderModuleEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final View providesShadeHeaderView(NotificationShadeWindowView notificationShadeWindowView) {
            ViewStub viewStub = (ViewStub) notificationShadeWindowView.requireViewById(R.id.qs_header_stub);
            viewStub.setLayoutResource(R.layout.combined_qs_header);
            return viewStub.inflate();
        }
    }
}
