package com.oplus.systemui.notification.row;

import android.content.Context;
import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.systemui.notification.row.NotificationMenuRowParams;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuRowMetaBallController2 {
    private MetaBallBlurDrawable.MetaBall ballHelpToMainMenu;
    private MetaBallBlurDrawable.MetaBall ballMainToHelpMenu;
    private final Context context;
    public boolean hasMeta;
    private View helpView;
    private View mainView;

    public NotificationMenuRowMetaBallController2(Context context) {
        this.context = context;
    }

    private final int getBlendRange() {
        return DeviceUtil.dp2px(this.context, NotificationMenuRowParams.AnimateParamFour.INSTANCE.getBlendRange().get().floatValue());
    }

    private final float getBlendShape() {
        return getBlendRange();
    }

    private final float getBlurMenuCornerRadius() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.notification_corner_radius);
    }

    public static float[] getRelativePosition(View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        NotificationMenuRowLog.i("mainMenuItemLocation = " + ArraysKt___ArraysKt.toList(iArr));
        float width = (((float) view.getWidth()) / 2.0f) + ((float) iArr[0]);
        float height = (((float) view.getHeight()) / 2.0f) + ((float) iArr[1]);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        NotificationMenuRowLog.i("helpMenuItemLocation = " + ArraysKt___ArraysKt.toList(iArr2));
        return new float[]{((view2.getWidth() / 2.0f) + iArr2[0]) - width, ((view2.getHeight() / 2.0f) + iArr2[1]) - height};
    }

    public final boolean bindMeta(ViewGroup viewGroup) {
        if (this.hasMeta) {
            return true;
        }
        NotificationMenuRowLog.i("addMetaBallData");
        this.mainView = viewGroup.getChildAt(0);
        View childAt = viewGroup.getChildAt(1);
        this.helpView = childAt;
        View view = this.mainView;
        if (view != null && childAt != null) {
            MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(view.getBackground());
            MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable2 = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(childAt.getBackground());
            if (metaBallBlurDrawableTryGetMetaBallBlurDrawable != null && metaBallBlurDrawableTryGetMetaBallBlurDrawable2 != null) {
                float[] relativePosition = getRelativePosition(view, childAt);
                metaBallBlurDrawableTryGetMetaBallBlurDrawable.setMainBallIndex(2);
                MetaBallBlurDrawable.MetaBall metaBallAddMetaBall = metaBallBlurDrawableTryGetMetaBallBlurDrawable.addMetaBall(3, new PointF(relativePosition[0], relativePosition[1]), new PointF(childAt.getWidth(), childAt.getHeight()), getBlurMenuCornerRadius(), 1.1f, getBlendShape(), 1.2f, 2.0f);
                this.ballMainToHelpMenu = metaBallAddMetaBall;
                if (metaBallAddMetaBall == null) {
                    NotificationMenuRowLog.e("ballMainToHelpMenu create FAIL !");
                    return false;
                }
                metaBallBlurDrawableTryGetMetaBallBlurDrawable2.setMainBallIndex(3);
                MetaBallBlurDrawable.MetaBall metaBallAddMetaBall2 = metaBallBlurDrawableTryGetMetaBallBlurDrawable2.addMetaBall(2, new PointF(-relativePosition[0], -relativePosition[1]), new PointF(view.getWidth(), view.getHeight()), getBlurMenuCornerRadius(), 1.1f, getBlendShape(), 1.2f, 2.0f);
                this.ballHelpToMainMenu = metaBallAddMetaBall2;
                if (metaBallAddMetaBall2 == null) {
                    NotificationMenuRowLog.e("ballHelpToMainMenu create FAIL !");
                    return false;
                }
                this.hasMeta = true;
                NotificationMenuRowLog.i("addMetaBallData finish");
                return true;
            }
        }
        return false;
    }

    public final void clearMetaBall(ViewGroup viewGroup) {
        MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable;
        MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->menu clearMetaBallData");
        }
        this.mainView = viewGroup.getChildAt(0);
        View childAt = viewGroup.getChildAt(1);
        this.helpView = childAt;
        View view = this.mainView;
        if (view == null || childAt == null || (metaBallBlurDrawableTryGetMetaBallBlurDrawable = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(view.getBackground())) == null || (metaBallBlurDrawableTryGetMetaBallBlurDrawable2 = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(childAt.getBackground())) == null) {
            return;
        }
        MetaBallBlurDrawable.MetaBall metaBall = this.ballMainToHelpMenu;
        if (metaBall != null) {
            metaBallBlurDrawableTryGetMetaBallBlurDrawable.removeMetaBall(metaBall);
        }
        MetaBallBlurDrawable.MetaBall metaBall2 = this.ballHelpToMainMenu;
        if (metaBall2 != null) {
            metaBallBlurDrawableTryGetMetaBallBlurDrawable2.removeMetaBall(metaBall2);
        }
        this.ballMainToHelpMenu = null;
        this.ballHelpToMainMenu = null;
        this.hasMeta = false;
    }

    public final MetaBallBlurDrawable.MetaBall getBallHelpToMainMenu() {
        return this.ballHelpToMainMenu;
    }

    public final MetaBallBlurDrawable.MetaBall getBallMainToHelpMenu() {
        return this.ballMainToHelpMenu;
    }

    public final boolean getHasMeta() {
        return this.hasMeta;
    }

    public final void setBallHelpToMainMenu(MetaBallBlurDrawable.MetaBall metaBall) {
        this.ballHelpToMainMenu = metaBall;
    }

    public final void setBallMainToHelpMenu(MetaBallBlurDrawable.MetaBall metaBall) {
        this.ballMainToHelpMenu = metaBall;
    }

    public final void setHasMeta(boolean z) {
        this.hasMeta = z;
    }

    public final void updateMetaBallPosition(ViewGroup viewGroup, float f) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->menu updateMetaBallPosition");
        }
        if (this.ballMainToHelpMenu == null || this.ballHelpToMainMenu == null) {
            return;
        }
        this.mainView = viewGroup.getChildAt(0);
        View childAt = viewGroup.getChildAt(1);
        this.helpView = childAt;
        View view = this.mainView;
        if (view == null || childAt == null) {
            return;
        }
        float[] relativePosition = getRelativePosition(view, childAt);
        MetaBallBlurDrawable.MetaBall metaBall = this.ballMainToHelpMenu;
        if (metaBall != null) {
            metaBall.updatePosition(relativePosition[0], relativePosition[1]);
        }
        MetaBallBlurDrawable.MetaBall metaBall2 = this.ballHelpToMainMenu;
        if (metaBall2 != null) {
            metaBall2.updatePosition(-relativePosition[0], -relativePosition[1]);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("menu updateMetaBallPosition finish scale=", f, "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
        MetaBallBlurDrawable.MetaBall metaBall3 = this.ballMainToHelpMenu;
        if (metaBall3 != null) {
            metaBall3.updateSize(childAt.getWidth() * f, childAt.getHeight() * f);
        }
        MetaBallBlurDrawable.MetaBall metaBall4 = this.ballHelpToMainMenu;
        if (metaBall4 != null) {
            metaBall4.updateSize(view.getWidth(), view.getHeight());
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->menu updateMetaBallPosition finish");
        }
    }
}
