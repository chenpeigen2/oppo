package com.oplus.flashback.settings.base;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.android.systemui.R;
import com.coui.appcompat.preference.COUIPreferenceCategory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BaseSupportPreferenceCategory extends COUIPreferenceCategory {
    public BaseSupportPreferenceCategory(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        context.getResources().getDimensionPixelSize(R.dimen.support_preference_category_padding_top);
    }
}
