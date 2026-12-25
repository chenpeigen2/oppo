package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $view;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                ((View) this.$view).setAlpha(((Number) obj).floatValue());
                return Unit.INSTANCE;
            default:
                KeyguardQuickAffordanceViewBinder.ConfigurationBasedDimensions configurationBasedDimensions = (KeyguardQuickAffordanceViewBinder.ConfigurationBasedDimensions) obj;
                ImageView imageView = (ImageView) this.$view;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return null;
                }
                layoutParams.width = configurationBasedDimensions.getButtonSizePx().getWidth();
                layoutParams.height = configurationBasedDimensions.getButtonSizePx().getHeight();
                imageView.setLayoutParams(layoutParams);
                return Unit.INSTANCE;
        }
    }
}
