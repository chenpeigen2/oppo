package com.oplus.systemui.shutdown;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;
import com.oplus.systemui.wallpaperblur.WallpaperBlurDrawable;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusGlobalActionsDialog.ActionsDialog f$0;

    public /* synthetic */ OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        OplusGlobalActionsDialog.ActionsDialog actionsDialog = this.f$0;
        switch (i) {
            case 0:
                if (actionsDialog.mBackgroundDrawable != null) {
                    float animatedFraction = 1.0f - valueAnimator.getAnimatedFraction();
                    Drawable drawable = actionsDialog.mBackgroundDrawable;
                    if (!(drawable instanceof AutoBlurDrawable)) {
                        if (!(drawable instanceof WallpaperBlurDrawable)) {
                            drawable.setAlpha((int) (animatedFraction * actionsDialog.mScrimAlpha * 255.0f));
                            break;
                        } else {
                            drawable.setAlpha(0);
                            break;
                        }
                    } else {
                        ((AutoBlurDrawable) drawable).getViewBlurProxy().setBlurAmount(animatedFraction);
                        break;
                    }
                }
                break;
            default:
                if (actionsDialog.mBackgroundDrawable != null) {
                    float animatedFraction2 = valueAnimator.getAnimatedFraction();
                    Drawable drawable2 = actionsDialog.mBackgroundDrawable;
                    if (!(drawable2 instanceof AutoBlurDrawable)) {
                        if (!(drawable2 instanceof WallpaperBlurDrawable)) {
                            drawable2.setAlpha((int) (animatedFraction2 * actionsDialog.mScrimAlpha * 255.0f));
                            break;
                        } else {
                            drawable2.setAlpha(255);
                            break;
                        }
                    } else {
                        ((AutoBlurDrawable) drawable2).getViewBlurProxy().setBlurAmount((animatedFraction2 * 0.39999998f) + 0.6f);
                        break;
                    }
                }
                break;
        }
    }
}
