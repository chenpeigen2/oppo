package com.oplus.systemui.keyguard.tips.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockIconTipsView extends BaseKeyguardTipsView {
    private String languageTags;

    public LockIconTipsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.languageTags = context.getResources().getConfiguration().getLocales().toLanguageTags();
    }

    @Override // com.oplus.systemui.keyguard.view.GeneralFontVariationTextView, android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String languageTags = ((TextView) this).mContext.getResources().getConfiguration().getLocales().toLanguageTags();
        if (Intrinsics.areEqual(languageTags, this.languageTags)) {
            return;
        }
        this.languageTags = languageTags;
        updateDisplaySize();
    }

    @Override // com.oplus.systemui.keyguard.tips.view.BaseKeyguardTipsView
    public final void updateDisplaySize() {
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, ((TextView) this).mContext, true, 4);
        if (contextUpdateDisplayConfiguration$default == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            setLayoutParams(updateLayoutParams(contextUpdateDisplayConfiguration$default, layoutParams2));
        }
    }

    public final LinearLayout.LayoutParams updateLayoutParams(Context context, LinearLayout.LayoutParams layoutParams) {
        layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_height);
        layoutParams.gravity = 17;
        return layoutParams;
    }

    public LockIconTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ LockIconTipsView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public LockIconTipsView(Context context) {
        this(context, null, 6, 0);
    }
}
