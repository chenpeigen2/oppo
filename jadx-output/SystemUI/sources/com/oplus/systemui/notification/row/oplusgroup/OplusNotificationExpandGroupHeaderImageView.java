package com.oplus.systemui.notification.row.oplusgroup;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.android.systemui.statusbar.AlphaOptimizedImageView;
import com.oplus.systemui.notification.material.NotificationSpotLightDelegate;
import com.oplus.systemui.notification.material.NotificationSpotLightParamsKind;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationExpandGroupHeaderImageView extends AlphaOptimizedImageView {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy blurHelper$delegate;
    private final Configuration lastConfig;

    public OplusNotificationExpandGroupHeaderImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.blurHelper$delegate = LazyKt__LazyJVMKt.lazy(new OplusNotificationExpandGroupHeaderImageView$$ExternalSyntheticLambda0());
        this.lastConfig = new Configuration(context.getResources().getConfiguration());
        NotificationSpotLightDelegate.Companion.markLazyParamsKind(this, NotificationSpotLightParamsKind.EXPAND_GROUP_HEADER_BUTTON);
    }

    private final ExpandGroupHeaderButtonBlurHelper getBlurHelper() {
        return (ExpandGroupHeaderButtonBlurHelper) this.blurHelper$delegate.getValue();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ExpandGroupHeaderButtonBlurHelper blurHelper = getBlurHelper();
        if (blurHelper != null) {
            blurHelper.apply(getContext(), this);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if ((this.lastConfig.updateFrom(configuration) & 512) != 0) {
            refreshMaterialBackground();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        ExpandGroupHeaderButtonBlurHelper blurHelper = getBlurHelper();
        if (blurHelper != null) {
            blurHelper.release(this, "expand group header detach");
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        NotificationSpotLightDelegate.Companion.draw(this, canvas, null);
    }

    public final void refreshMaterialBackground() {
        ExpandGroupHeaderButtonBlurHelper blurHelper;
        if (isAttachedToWindow() && (blurHelper = getBlurHelper()) != null) {
            blurHelper.apply(getContext(), this);
        }
    }

    public OplusNotificationExpandGroupHeaderImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OplusNotificationExpandGroupHeaderImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ OplusNotificationExpandGroupHeaderImageView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public OplusNotificationExpandGroupHeaderImageView(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}
