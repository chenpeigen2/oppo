package com.oplus.systemui.statusbar.notification.stack;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import com.android.systemui.statusbar.AlphaOptimizedImageView;
import com.oplus.systemui.notification.row.oplusgroup.ExpandGroupHeaderButtonBlurHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SectionHeaderClearButtonImageView extends AlphaOptimizedImageView {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy blurHelper$delegate;
    private final Configuration lastConfig;

    public SectionHeaderClearButtonImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.blurHelper$delegate = LazyKt__LazyJVMKt.lazy(new SectionHeaderClearButtonImageView$$ExternalSyntheticLambda0());
        this.lastConfig = new Configuration(context.getResources().getConfiguration());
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
            blurHelper.release(this, "section header clear detach");
        }
        super.onDetachedFromWindow();
    }

    public final void refreshMaterialBackground() {
        ExpandGroupHeaderButtonBlurHelper blurHelper;
        if (isAttachedToWindow() && (blurHelper = getBlurHelper()) != null) {
            blurHelper.apply(getContext(), this);
        }
    }

    public SectionHeaderClearButtonImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public SectionHeaderClearButtonImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ SectionHeaderClearButtonImageView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public SectionHeaderClearButtonImageView(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}
