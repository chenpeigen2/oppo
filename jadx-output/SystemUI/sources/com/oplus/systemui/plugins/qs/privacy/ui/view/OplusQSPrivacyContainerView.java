package com.oplus.systemui.plugins.qs.privacy.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSPrivacyContainerView extends LaunchableFrameLayout {
    public /* synthetic */ OplusQSPrivacyContainerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.android.systemui.animation.view.LaunchableFrameLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public OplusQSPrivacyContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public OplusQSPrivacyContainerView(Context context) {
        this(context, null, 0, 6, null);
    }

    public OplusQSPrivacyContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
