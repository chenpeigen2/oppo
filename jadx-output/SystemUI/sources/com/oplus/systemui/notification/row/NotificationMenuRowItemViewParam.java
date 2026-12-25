package com.oplus.systemui.notification.row;

import android.content.Context;
import android.content.res.Resources;
import android.util.Size;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMenuRowItemViewParam implements MenuViewInfoProvider {
    private final Context context;
    private final Function0 getParentHeight;
    private final Lazy scaleMin$delegate;
    private final Lazy scaleRef$delegate;
    private Size sIconSize = new Size(0, 0);
    public float sIconScale = 1.0f;

    public NotificationMenuRowItemViewParam(Context context, Function0 function0) {
        this.context = context;
        this.getParentHeight = function0;
        NotificationMenuRowItemViewParam$$ExternalSyntheticLambda0 notificationMenuRowItemViewParam$$ExternalSyntheticLambda0 = new NotificationMenuRowItemViewParam$$ExternalSyntheticLambda0(0);
        notificationMenuRowItemViewParam$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.scaleMin$delegate = LazyKt__LazyJVMKt.lazy(notificationMenuRowItemViewParam$$ExternalSyntheticLambda0);
        NotificationMenuRowItemViewParam$$ExternalSyntheticLambda0 notificationMenuRowItemViewParam$$ExternalSyntheticLambda02 = new NotificationMenuRowItemViewParam$$ExternalSyntheticLambda0(1);
        notificationMenuRowItemViewParam$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.scaleRef$delegate = LazyKt__LazyJVMKt.lazy(notificationMenuRowItemViewParam$$ExternalSyntheticLambda02);
    }

    private final int getScaleMin() {
        return ((Number) this.scaleMin$delegate.getValue()).intValue();
    }

    private final int getScaleRef() {
        return ((Number) this.scaleRef$delegate.getValue()).intValue();
    }

    @Override // com.oplus.systemui.notification.row.MenuViewInfoProvider
    public int getIconMargin() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.notification_menu_icon_margin);
    }

    @Override // com.oplus.systemui.notification.row.MenuViewInfoProvider
    public int getIconMarginExtra() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.notification_menu_icon_margin_extra);
    }

    @Override // com.oplus.systemui.notification.row.MenuViewInfoProvider
    public float getIconScale() {
        return this.sIconScale;
    }

    @Override // com.oplus.systemui.notification.row.MenuViewInfoProvider
    public Size getIconSize(boolean z) throws Resources.NotFoundException {
        Resources resources = this.context.getResources();
        if (this.sIconSize.getWidth() == 0 || this.sIconSize.getHeight() == 0 || z) {
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_menu_icon_with_background_parent_standard_height);
            Integer num = (Integer) this.getParentHeight.invoke();
            int iIntValue = num != null ? num.intValue() : dimensionPixelSize;
            int dimensionPixelSize2 = iIntValue > dimensionPixelSize ? resources.getDimensionPixelSize(R.dimen.notification_menu_icon_with_background_standard_height) : iIntValue - (resources.getDimensionPixelSize(R.dimen.notification_menu_icon_with_background_standard_height_diff) * 2);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.notification_menu_icon_with_background_width);
            this.sIconScale = (iIntValue > getScaleRef() || getScaleMin() > iIntValue) ? 1.0f : iIntValue / getScaleRef();
            Size size = new Size(dimensionPixelSize3, dimensionPixelSize2);
            this.sIconSize = size;
            NotificationMenuRowLog.i("recalculate sIconSize = " + size + " scale=" + this.sIconScale);
        }
        return this.sIconSize;
    }
}
