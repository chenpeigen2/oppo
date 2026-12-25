package com.oplus.systemui.qs.base.res.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.res.util.QSConstant;
import com.oplus.systemui.qs.base.res.util.ViewTagUtils;
import com.oplus.systemui.qs.base.tile.QSLottieAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSIconViewProxy {
    public static final Companion Companion = new Companion();
    public boolean animationEnabled;
    private final Context context;
    public boolean disabledByPolicy;
    public long highestScheduledIconTransactionId;
    private Drawable iconDrawable;
    private final View iconHostView;
    public long iconTransactionId;
    private final QSLottieAnimationView iconView;
    public boolean isDetailTile;
    private String lottiePrefix;
    public long scheduledIconTransactionId;
    public int state;
    private String tileSpec;
    private ColorStateList tintList;

    public QSIconViewProxy(View view) {
        this.iconHostView = view;
        Context context = view.getContext();
        this.context = context;
        QSLottieAnimationView qSLottieAnimationView = new QSLottieAnimationView(context, null, 6, 0);
        qSLottieAnimationView.setId(R.id.qs_icon);
        qSLottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.iconView = qSLottieAnimationView;
        this.state = 1;
        this.animationEnabled = true;
        this.scheduledIconTransactionId = -1L;
        this.highestScheduledIconTransactionId = -1L;
        this.iconTransactionId = getNextIconTransactionId();
    }

    public static final String getLottieAnimAsset(Context context, int i, String str, int i2, int i3) {
        return Companion.getLottieAnimAsset(context, i, str, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getNextIconTransactionId() {
        long j = this.highestScheduledIconTransactionId + 1;
        this.highestScheduledIconTransactionId = j;
        return j;
    }

    private final boolean setDisabledByPolicy(boolean z) {
        if (this.disabledByPolicy == z) {
            return false;
        }
        this.disabledByPolicy = z;
        QSLottieAnimationView qSLottieAnimationView = this.iconView;
        if (z) {
            qSLottieAnimationView.setColorFilter(this.context.getColor(R.color.qs_tile_disabled_color));
            return true;
        }
        qSLottieAnimationView.clearColorFilter();
        return true;
    }

    public final ImageView getIconView() {
        return this.iconView;
    }

    public final void onRecycle() {
        this.scheduledIconTransactionId = -1L;
        this.iconView.cancelAnimation();
        this.iconView.setImageDrawable(null);
    }

    public final void setAnimationEnable(boolean z) {
        this.animationEnabled = z;
    }

    public final void setDetailTile(boolean z) {
        this.isDetailTile = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setIcon(com.android.systemui.plugins.qs.QSTile.State r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.res.widget.QSIconViewProxy.setIcon(com.android.systemui.plugins.qs.QSTile$State, boolean):void");
    }

    public final boolean setTintList(ColorStateList colorStateList) {
        if (Intrinsics.areEqual(this.tintList, colorStateList)) {
            return false;
        }
        this.tintList = colorStateList;
        if (this.scheduledIconTransactionId != -1) {
            this.iconView.cancelAnimation();
        }
        updateIconTint();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateIcon(QSTile.Icon icon, boolean z, boolean z2) {
        this.scheduledIconTransactionId = -1L;
        this.iconView.cancelAnimation();
        if (!Intrinsics.areEqual(icon, ViewTagUtils.getQSIconTag(this.iconView))) {
            ViewTagUtils.setQSIconTag(this.iconView, icon);
            Drawable invisibleDrawable = null;
            if (z2) {
                if (icon != null) {
                    invisibleDrawable = icon.getDrawable(this.context);
                }
            } else if (icon != null) {
                invisibleDrawable = icon.getInvisibleDrawable(this.context);
            }
            if (invisibleDrawable != null) {
                invisibleDrawable.setAutoMirrored(false);
                invisibleDrawable.setLayoutDirection(this.iconHostView.getLayoutDirection());
            }
            this.iconDrawable = invisibleDrawable;
            int padding = icon != null ? icon.getPadding() : 0;
            this.iconView.setPadding(0, padding, 0, padding);
        }
        final Drawable drawable = this.iconDrawable;
        this.iconView.setImageDrawable(drawable);
        if (drawable instanceof Animatable2) {
            Animatable animatable = (Animatable) drawable;
            animatable.start();
            if (!z2) {
                animatable.stop();
            } else if (z) {
                ((Animatable2) drawable).registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.oplus.systemui.qs.base.res.widget.QSIconViewProxy.updateIcon.1
                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public final void onAnimationEnd(Drawable drawable2) {
                        ((Animatable) drawable).start();
                    }
                });
            }
        }
        updateIconTint();
    }

    public final void updateIconTint() {
        if (this.scheduledIconTransactionId != -1) {
            return;
        }
        this.iconView.setAlpha(1.0f);
        QSLottieAnimationView qSLottieAnimationView = this.iconView;
        ColorStateList colorStateList = this.tintList;
        qSLottieAnimationView.setImageTintList(colorStateList != null ? ColorStateList.valueOf(colorStateList.getColorForState(this.iconHostView.getDrawableState(), colorStateList.getDefaultColor())) : null);
    }

    public static final String getLottieAnimAsset(Context context, QSTile.State state, int i) {
        return Companion.getLottieAnimAsset(context, state, i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getLottieAnimAsset(Context context, int i, String str, int i2, int i3) {
            if ((i3 == 1 || i3 == 2) && str != null && str.length() != 0) {
                if (i == 2 && (i2 & 16) == 16) {
                    return context.getString(R.string.lottie_qs_sep_dual_light_json_resource_suffix, str, QSConstant.ACTIVE_SUFFIX);
                }
                if (i == 1 && (i2 & 1) == 1) {
                    return context.getString(R.string.lottie_qs_sep_dual_light_json_resource_suffix, str, QSConstant.INACTIVE_SUFFIX);
                }
            }
            return null;
        }

        public final String getLottieAnimAsset(Context context, QSTile.State state, int i) {
            return getLottieAnimAsset(context, state.state, state.lottiePrefix, state.lottieSupport, i);
        }
    }
}
