package com.oplus.systemui.subdisplay.security;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import com.coui.appcompat.button.COUIButton;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AutoConfigCOUIButton extends COUIButton {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy configChangeHelper$delegate;

    public AutoConfigCOUIButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AutoConfigCOUIButton$$ExternalSyntheticLambda0 autoConfigCOUIButton$$ExternalSyntheticLambda0 = new AutoConfigCOUIButton$$ExternalSyntheticLambda0();
        autoConfigCOUIButton$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.configChangeHelper$delegate = LazyKt__LazyJVMKt.lazy(autoConfigCOUIButton$$ExternalSyntheticLambda0);
    }

    private final ConfigChangeHelper getConfigChangeHelper() {
        return (ConfigChangeHelper) this.configChangeHelper$delegate.getValue();
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getConfigChangeHelper().onAttachedToWindow();
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getConfigChangeHelper().onConfigurationChanged(configuration);
    }

    public AutoConfigCOUIButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ AutoConfigCOUIButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public AutoConfigCOUIButton(Context context) {
        this(context, null, 0, 6, null);
    }
}
