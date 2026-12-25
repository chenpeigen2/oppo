package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusNotificationTemplateViewWrapperExImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusNotificationTemplateViewWrapperExImpl oplusNotificationTemplateViewWrapperExImpl = this.f$0;
        switch (i) {
            case 0:
                Context context = oplusNotificationTemplateViewWrapperExImpl.getContext();
                Configuration configuration = new Configuration();
                configuration.fontScale = 1.0f;
                configuration.densityDpi = DisplayMetrics.DENSITY_DEVICE_STABLE;
                return Float.valueOf(context.createConfigurationContext(configuration).getResources().getDimension(R.dimen.notification_action_text_size));
            case 1:
                Resources resources = oplusNotificationTemplateViewWrapperExImpl.getContext().getResources();
                return Integer.valueOf(resources != null ? resources.getDimensionPixelOffset(R.dimen.notification_group_collapsed_margin_start) : 0);
            default:
                Resources resources2 = oplusNotificationTemplateViewWrapperExImpl.getContext().getResources();
                return Integer.valueOf(resources2 != null ? resources2.getDimensionPixelOffset(R.dimen.notification_expand_button_margin_top) : 0);
        }
    }
}
