package com.oplus.systemui.keyguard.tips.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.TextView;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.view.GeneralFontVariationTextView;
import com.oplus.systemui.keyguard.wallpaper.ShadowController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BaseKeyguardTipsView extends GeneralFontVariationTextView implements ConfigurationController.ConfigurationListener {
    public boolean mIsSimpleMode;
    private final KeyguardUpdateMonitorCallback mMonitorCallback;

    public BaseKeyguardTipsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        BaseKeyguardTipsView$mMonitorCallback$1 baseKeyguardTipsView$mMonitorCallback$1 = new BaseKeyguardTipsView$mMonitorCallback$1();
        baseKeyguardTipsView$mMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMonitorCallback = baseKeyguardTipsView$mMonitorCallback$1;
    }

    public final boolean getMIsSimpleMode() {
        return this.mIsSimpleMode;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsSimpleMode = KeyguardUtils.Companion.isSimpleMode(getContext());
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.mMonitorCallback);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getConfigurationController().addCallback(this);
        updateDisplaySize();
        updateTextSize();
        updateTextColor();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback(this.mMonitorCallback);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getConfigurationController().removeCallback(this);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onMovedToDisplay(int i, Configuration configuration) {
        super.onMovedToDisplay(i, configuration);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        updateTextColor();
    }

    public final void setMIsSimpleMode(boolean z) {
        this.mIsSimpleMode = z;
    }

    public void updateDisplaySize() {
    }

    public final void updateTextColor() {
        Context context = ((TextView) this).mContext;
        TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(context, context.getThemeResId()).getTheme().obtainStyledAttributes(null, new int[]{R.attr.wallpaperTextColor}, 0, 0);
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        setTextColor(color);
        ShadowController.INSTANCE.setShadowLayer(this);
    }

    public final void updateTextSize() {
        if (KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, ((TextView) this).mContext, false, 6) == null) {
            return;
        }
        setTextSize(0, r0.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_default_textsize));
    }

    public BaseKeyguardTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ BaseKeyguardTipsView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public BaseKeyguardTipsView(Context context) {
        this(context, null, 6, 0);
    }
}
