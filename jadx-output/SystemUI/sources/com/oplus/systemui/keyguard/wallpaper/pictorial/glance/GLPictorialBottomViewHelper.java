package com.oplus.systemui.keyguard.wallpaper.pictorial.glance;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.helper.ScreenSizeHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialFunctionContainer;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialBottomViewHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.view.PictorialGuideView;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GLPictorialBottomViewHelper extends RmPictorialBottomViewHelper {
    public WeakReference mContainerWeak;
    public PictorialGuideEntity mGuideEntity;
    public WeakReference mPictorialGuideViewWeak;

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final PictorialMessageView createPictorialMessageView(Context context) {
        updatePictorialBottomView(context);
        return createBottomView(R.layout.kgd_pictorial_vertical_message_view, R.layout.kgd_pictorial_gl_tagline_message_view, context);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final void destory() {
        WeakReference weakReference = this.mContainerWeak;
        PictorialFunctionContainer pictorialFunctionContainer = weakReference != null ? (PictorialFunctionContainer) weakReference.get() : null;
        WeakReference weakReference2 = this.mPictorialGuideViewWeak;
        PictorialGuideView pictorialGuideView = weakReference2 != null ? (PictorialGuideView) weakReference2.get() : null;
        if (pictorialFunctionContainer == null || pictorialGuideView == null) {
            return;
        }
        pictorialFunctionContainer.removeView(pictorialGuideView);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final void onPictorialGuideInfoChanged(Context context, PictorialGuideEntity pictorialGuideEntity, PictorialFunctionContainer pictorialFunctionContainer) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        PictorialGuideView pictorialGuideView;
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        if (pictorialGuideEntity == null || !pictorialGuideEntity.shouldShow() || !pictorialMediator.mEnablePlaySwitchOn || pictorialMediator.isAutoPlaySwitchOn()) {
            WeakReference weakReference = this.mPictorialGuideViewWeak;
            pictorialGuideView = weakReference != null ? (PictorialGuideView) weakReference.get() : null;
            if (pictorialGuideView != null) {
                pictorialFunctionContainer.removeView(pictorialGuideView);
                pictorialMediator.getPictorialBuriedHelper().uploadState("nudge_show_end");
            }
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("GLPictorialBottomViewHelper", "delete Guide info ");
                return;
            }
            return;
        }
        this.mGuideEntity = pictorialGuideEntity;
        WeakReference weakReference2 = this.mPictorialGuideViewWeak;
        pictorialGuideView = weakReference2 != null ? (PictorialGuideView) weakReference2.get() : null;
        if (pictorialGuideView == null) {
            pictorialGuideView = new PictorialGuideView(context);
            this.mPictorialGuideViewWeak = new WeakReference(pictorialGuideView);
            updatePictorialGuideView(context, pictorialFunctionContainer);
            pictorialFunctionContainer.addView(pictorialGuideView);
            pictorialMediator.getPictorialBuriedHelper().uploadState("nudge_show_start");
        }
        pictorialGuideView.applyChange(pictorialGuideEntity);
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("GLPictorialBottomViewHelper", "add Guide info " + pictorialGuideEntity);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final void updatePictorialGuideView(Context context, PictorialFunctionContainer pictorialFunctionContainer) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i;
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        WeakReference weakReference = this.mPictorialGuideViewWeak;
        PictorialGuideView pictorialGuideView = weakReference != null ? (PictorialGuideView) weakReference.get() : null;
        WeakReference weakReference2 = this.mContainerWeak;
        if (weakReference2 == null || weakReference2.get() != pictorialFunctionContainer) {
            this.mContainerWeak = new WeakReference(pictorialFunctionContainer);
        }
        PictorialGuideEntity pictorialGuideEntity = this.mGuideEntity;
        if (pictorialGuideEntity == null || !pictorialGuideEntity.shouldShow() || pictorialGuideView == null || !pictorialMediator.mEnablePlaySwitchOn || pictorialMediator.isAutoPlaySwitchOn()) {
            return;
        }
        Context contextUpdateDisplayConfiguration = KeyguardUtils.Companion.updateDisplayConfiguration(context);
        int baseDisplayWidthSize = ScreenSizeHelper.getInstance(context).getBaseDisplayWidthSize();
        Resources resources = contextUpdateDisplayConfiguration.getResources();
        int dimension = (baseDisplayWidthSize - ((int) resources.getDimension(R.dimen.kgd_pictorial_nudge_margin_start))) - ((int) resources.getDimension(R.dimen.kgd_pictorial_nudge_margin_end));
        int dimension2 = (int) resources.getDimension(R.dimen.kgd_pictorial_message_view_height_for_screen_print);
        int dimension3 = (int) resources.getDimension(R.dimen.kgd_pictorial_nudge_margin_start);
        int dimension4 = (int) resources.getDimension(R.dimen.kgd_pictorial_nudge_margin_start);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.kgd_pictorial_glance_tip_view_margin_bottom);
        if (isFingeprintShow() && dimension2 >= (i = this.mIconLocation)) {
            dimension2 = i;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension, dimension2);
        layoutParams.setMargins(dimension3, 0, dimension4, dimensionPixelSize);
        layoutParams.gravity = 81;
        pictorialGuideView.setLayoutParams(layoutParams);
        PictorialFunctionContainer.setMessageViewWidth(pictorialGuideView, dimension, dimension2);
    }
}
