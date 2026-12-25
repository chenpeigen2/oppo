package com.oplus.systemui.subdisplay.security;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.systemui.R$styleable;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AutoConfigTextView extends COUITextView {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy configChangeHelper$delegate;
    public int translateTextId;

    public AutoConfigTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AutoConfigTextView$$ExternalSyntheticLambda0 autoConfigTextView$$ExternalSyntheticLambda0 = new AutoConfigTextView$$ExternalSyntheticLambda0();
        autoConfigTextView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.configChangeHelper$delegate = LazyKt__LazyJVMKt.lazy(autoConfigTextView$$ExternalSyntheticLambda0);
        setTranslateTextId(context.obtainStyledAttributes(attributeSet, R$styleable.AutoConfigTextView).getResourceId(0, 0));
    }

    private final ConfigChangeHelper getConfigChangeHelper() {
        return (ConfigChangeHelper) this.configChangeHelper$delegate.getValue();
    }

    public final int getTranslateTextId() {
        return this.translateTextId;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getConfigChangeHelper().onAttachedToWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = this.translateTextId;
        if (i != 0) {
            setText(i);
        }
        getConfigChangeHelper().onConfigurationChanged(configuration);
    }

    public final void setTranslateTextId(int i) {
        this.translateTextId = i;
        if (i != 0) {
            setText(i);
        }
    }

    public AutoConfigTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ AutoConfigTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public AutoConfigTextView(Context context) {
        this(context, null, 0, 6, null);
    }
}
