package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.content.res.ResourcesCompat;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationPopupMenuItemCreatorImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        return resources.getDrawable(iIntValue, theme);
    }
}
