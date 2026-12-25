package com.oplus.systemui.notification.row;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.R;
import com.oplus.systemui.notification.material.NotificationSpotLightDelegate;
import com.oplus.systemui.notification.material.NotificationSpotLightParamsKind;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMenuRowItemLottieView extends FrameLayout implements IOplusMenuRowItemView {
    private final LottieAnimationView lottieView;

    public NotificationMenuRowItemLottieView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        FrameLayout.inflate(context, R.layout.oplus_notification_menu_item_lottie, this);
        this.lottieView = (LottieAnimationView) findViewById(R.id.lottie_view);
        NotificationSpotLightDelegate.Companion.markLazyParamsKind(this, NotificationSpotLightParamsKind.NOTIFICATION_MENU);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        NotificationSpotLightDelegate.Companion.draw(this, canvas, null);
    }

    public final LottieAnimationView getLottieView() {
        return this.lottieView;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // com.oplus.systemui.notification.row.IOplusMenuRowItemView
    public final void resetState() {
        updateAlpha(1.0f);
        updateBlurRatio(0.0f);
        updateLottieProgress(0.0f);
    }

    @Override // com.oplus.systemui.notification.row.IOplusMenuRowItemView
    public final void updateAlpha(float f) {
        Drawable drawable = this.lottieView.getDrawable();
        if (drawable != null) {
            drawable.setAlpha(MathKt.roundToInt(f * 255.0f));
        }
    }

    @Override // com.oplus.systemui.notification.row.IOplusMenuRowItemView
    public final void updateBlurRatio(float f) {
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (f <= 0.0f) {
            lottieAnimationView.setRenderEffect(null);
        } else {
            lottieAnimationView.setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP));
        }
    }

    public final void updateLottieProgress(float f) {
        if (this.lottieView.getProgress() == f) {
            return;
        }
        this.lottieView.setProgress(f);
    }

    @Override // com.oplus.systemui.notification.row.IOplusMenuRowItemView
    public final void updateScale(float f) {
        this.lottieView.setScaleX(f);
        this.lottieView.setScaleY(f);
    }

    public NotificationMenuRowItemLottieView(Context context) {
        this(context, null);
    }
}
