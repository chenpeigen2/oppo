package com.android.systemui.statusbar.pipeline.shared.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.StatusBarIconView;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SingleBindableStatusBarIconView extends ModernStatusBarView {
    public static final Companion Companion = new Companion();
    public StatusBarIconView dotView;
    public ImageView iconView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final SingleBindableStatusBarIconView createView(Context context) {
            return (SingleBindableStatusBarIconView) LayoutInflater.from(context).inflate(R.layout.bindable_status_bar_icon, (ViewGroup) null);
        }

        public final SingleBindableStatusBarIconViewBinding withDefaultBinding(SingleBindableStatusBarIconView singleBindableStatusBarIconView, Function0 function0, Function3 function3) {
            MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(2);
            MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(-1);
            MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(-1);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            RepeatWhenAttachedKt.repeatWhenAttached$default(singleBindableStatusBarIconView, null, new SingleBindableStatusBarIconView$Companion$withDefaultBinding$1(function3, singleBindableStatusBarIconView, ref$BooleanRef, MutableStateFlow, MutableStateFlow2, MutableStateFlow3, null), 3);
            SingleBindableStatusBarIconView$Companion$withDefaultBinding$2 singleBindableStatusBarIconView$Companion$withDefaultBinding$2 = new SingleBindableStatusBarIconView$Companion$withDefaultBinding$2();
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$decorTint = MutableStateFlow3;
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$iconTint = MutableStateFlow2;
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$shouldBeVisible = function0;
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$visibilityState = MutableStateFlow;
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$isCollecting = ref$BooleanRef;
            VarHandle.storeStoreFence();
            return singleBindableStatusBarIconView$Companion$withDefaultBinding$2;
        }
    }

    public SingleBindableStatusBarIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final StatusBarIconView getDotView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        StatusBarIconView statusBarIconView = this.dotView;
        if (statusBarIconView != null) {
            return statusBarIconView;
        }
        return null;
    }

    public final ImageView getIconView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        ImageView imageView = this.iconView;
        if (imageView != null) {
            return imageView;
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ int getSlotTag() {
        return super.getSlotTag();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView
    public void initView(String str, Function0 function0) {
        super.initView(str, function0);
        setIconView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core((ImageView) requireViewById(R.id.icon_view));
        setDotView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core((StatusBarIconView) requireViewById(R.id.status_bar_dot));
    }

    public final void setDotView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(StatusBarIconView statusBarIconView) {
        this.dotView = statusBarIconView;
    }

    public final void setIconView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ImageView imageView) {
        this.iconView = imageView;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ void setVisibleState(int i) {
        super.setVisibleState(i);
    }

    @Override // android.view.View
    public String toString() {
        return Fragment$5$$ExternalSyntheticOutline0.m(StatusBarIconView.getVisibleStateString(getVisibleState()), "); viewString=", super.toString(), KeyguardLogger$$ExternalSyntheticOutline0.m("SingleBindableStatusBarIcon(slot='", getSlot(), "', isCollecting=", getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().isCollecting(), ", visibleState="));
    }
}
