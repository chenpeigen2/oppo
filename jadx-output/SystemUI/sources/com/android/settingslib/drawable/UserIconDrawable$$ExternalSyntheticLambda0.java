package com.android.settingslib.drawable;

import android.content.Context;
import com.android.settingslib.internal.resource.InternalResourceLoadImpl;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class UserIconDrawable$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ Context f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        Context context = this.f$0;
        return context.getResources().getDrawableForDensity(InternalResourceLoadImpl.getIdentifier(context, "ic_corp_badge_case", PresentationLockIconView.DRAWABLE_DEF_TYPE), context.getResources().getDisplayMetrics().densityDpi, context.getTheme());
    }
}
