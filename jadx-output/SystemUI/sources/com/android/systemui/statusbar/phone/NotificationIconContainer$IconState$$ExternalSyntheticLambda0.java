package com.android.systemui.statusbar.phone;

import android.util.Property;
import android.view.View;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationIconContainer$IconState$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationIconContainer.IconState f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationIconContainer.IconState iconState = this.f$0;
        if (((Property) obj) == View.TRANSLATION_Y && iconState.iconAppearAmount == 0.0f && iconState.mView.getVisibility() == 0) {
            iconState.mView.setVisibility(4);
        }
    }
}
