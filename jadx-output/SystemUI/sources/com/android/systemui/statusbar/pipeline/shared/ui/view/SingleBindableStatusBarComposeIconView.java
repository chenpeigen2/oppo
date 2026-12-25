package com.android.systemui.statusbar.pipeline.shared.ui.view;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.font.FontWeight;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class SingleBindableStatusBarComposeIconView extends ModernStatusBarView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "SingleBindableStatusBarComposeIconView";
    public ComposeView composeView;
    public StatusBarIconView dotView;
    public volatile int lastBoundIconTint;
    public volatile int lastComposeTint;
    public SystemTypefaceHelper typefaceHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SingleBindableStatusBarComposeIconView createView(Context context) {
            return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusSingleBindableStatusBarComposeIconEx().inflateSingleBindableStatusBarComposeIconView(context);
        }

        public final ModernStatusBarViewBinding withDefaultBinding(SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, Flow flow, Function5 function5) {
            MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(2);
            MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(-1);
            MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(-1);
            MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(new SystemTypefaceHelper.NativeTypefaceInfo(Typeface.DEFAULT, FontWeight.Companion.getBold().getWeight()));
            Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1(singleBindableStatusBarComposeIconView, null));
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            RepeatWhenAttachedKt.repeatWhenAttached$default(singleBindableStatusBarComposeIconView, null, new SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1(function5, singleBindableStatusBarComposeIconView, MutableStateFlow2, MutableStateFlow4, flow, ref$BooleanRef, ref$BooleanRef2, MutableStateFlow, MutableStateFlow3, flowConflatedCallbackFlow, null), 3);
            SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2 singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2 = new SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2();
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$shouldBeVisibleLatestVal = ref$BooleanRef;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$visibilityState = MutableStateFlow;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$view = singleBindableStatusBarComposeIconView;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$isCollecting = ref$BooleanRef2;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$iconTint = MutableStateFlow2;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$decorTint = MutableStateFlow3;
            VarHandle.storeStoreFence();
            return singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2;
        }
    }

    public SingleBindableStatusBarComposeIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final ComposeView getComposeView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        ComposeView composeView = this.composeView;
        if (composeView != null) {
            return composeView;
        }
        return null;
    }

    public final StatusBarIconView getDotView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        StatusBarIconView statusBarIconView = this.dotView;
        if (statusBarIconView != null) {
            return statusBarIconView;
        }
        return null;
    }

    public final int getLastBoundIconTint() {
        return this.lastBoundIconTint;
    }

    public final int getLastComposeTint() {
        return this.lastComposeTint;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ int getSlotTag() {
        return super.getSlotTag();
    }

    public final SystemTypefaceHelper getTypefaceHelper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        SystemTypefaceHelper systemTypefaceHelper = this.typefaceHelper;
        if (systemTypefaceHelper != null) {
            return systemTypefaceHelper;
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView
    public void initView(String str, Function0 function0) {
        super.initView(str, function0);
        setComposeView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core((ComposeView) requireViewById(R.id.compose_view));
        setDotView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core((StatusBarIconView) requireViewById(R.id.status_bar_dot));
        setTypefaceHelper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(SystemTypefaceHelper.Companion.getInstance(getContext()));
    }

    public final void setComposeView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ComposeView composeView) {
        this.composeView = composeView;
    }

    public final void setDotView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(StatusBarIconView statusBarIconView) {
        this.dotView = statusBarIconView;
    }

    public final void setLastBoundIconTint(int i) {
        this.lastBoundIconTint = i;
    }

    public final void setLastComposeTint(int i) {
        this.lastComposeTint = i;
    }

    public final void setTypefaceHelper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(SystemTypefaceHelper systemTypefaceHelper) {
        this.typefaceHelper = systemTypefaceHelper;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ void setVisibleState(int i) {
        super.setVisibleState(i);
    }

    @Override // android.view.View
    public String toString() {
        return Fragment$5$$ExternalSyntheticOutline0.m(StatusBarIconView.getVisibleStateString(getVisibleState()), "); viewString=", super.toString(), KeyguardLogger$$ExternalSyntheticOutline0.m("SingleBindableStatusBarComposeIcon(slot='", getSlot(), "', isCollecting=", getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().isCollecting(), ", visibleState="));
    }
}
