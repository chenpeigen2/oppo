package com.android.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinding;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModelKairos;
import com.android.systemui.util.AutoMarqueeTextView;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ModernShadeCarrierGroupMobileView extends LinearLayout {
    public static final Companion Companion = new Companion();
    public ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 binding;
    public int subId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ModernShadeCarrierGroupMobileView constructAndBind(Context context, MobileViewLogger mobileViewLogger, String str, ShadeCarrierGroupMobileIconViewModel shadeCarrierGroupMobileIconViewModel) {
            ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileView = (ModernShadeCarrierGroupMobileView) LayoutInflater.from(context).inflate(R.layout.shade_carrier_new, (ViewGroup) null);
            modernShadeCarrierGroupMobileView.setSubId(shadeCarrierGroupMobileIconViewModel.getSubscriptionId());
            ModernStatusBarMobileView modernStatusBarMobileView = (ModernStatusBarMobileView) modernShadeCarrierGroupMobileView.requireViewById(R.id.mobile_combo);
            modernStatusBarMobileView.getClass();
            ModernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0 modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0 = new ModernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0();
            modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0.f$0 = modernStatusBarMobileView;
            modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0.f$1 = shadeCarrierGroupMobileIconViewModel;
            modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0.f$2 = mobileViewLogger;
            VarHandle.storeStoreFence();
            modernStatusBarMobileView.initView(str, modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0);
            mobileViewLogger.logNewViewBinding(modernShadeCarrierGroupMobileView, shadeCarrierGroupMobileIconViewModel);
            ShadeCarrierBinding shadeCarrierBindingBind = ShadeCarrierBinder.bind((AutoMarqueeTextView) modernShadeCarrierGroupMobileView.requireViewById(R.id.mobile_carrier_text), shadeCarrierGroupMobileIconViewModel);
            ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 = new ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2(0);
            modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$iconView = modernStatusBarMobileView;
            modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$shadeCarrierBinding = shadeCarrierBindingBind;
            VarHandle.storeStoreFence();
            modernShadeCarrierGroupMobileView.binding = modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2;
            return modernShadeCarrierGroupMobileView;
        }

        public final Pair<ModernShadeCarrierGroupMobileView, Job> constructAndBindKairos(Context context, MobileViewLogger mobileViewLogger, String str, ShadeCarrierGroupMobileIconViewModelKairos shadeCarrierGroupMobileIconViewModelKairos, CoroutineScope coroutineScope, int i, StatusBarLocation statusBarLocation, KairosNetwork kairosNetwork) {
            ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileView = (ModernShadeCarrierGroupMobileView) LayoutInflater.from(context).inflate(R.layout.shade_carrier_new, (ViewGroup) null);
            modernShadeCarrierGroupMobileView.setSubId(i);
            ((ModernStatusBarMobileView) modernShadeCarrierGroupMobileView.requireViewById(R.id.mobile_combo)).getClass();
            return TuplesKt.to(modernShadeCarrierGroupMobileView, BuildersKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new ModernShadeCarrierGroupMobileView$Companion$constructAndBindKairos$1(modernShadeCarrierGroupMobileView, str, mobileViewLogger, shadeCarrierGroupMobileIconViewModelKairos, statusBarLocation, i, kairosNetwork, null), 1));
        }
    }

    public ModernShadeCarrierGroupMobileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.subId = -1;
    }

    public static final ModernShadeCarrierGroupMobileView constructAndBind(Context context, MobileViewLogger mobileViewLogger, String str, ShadeCarrierGroupMobileIconViewModel shadeCarrierGroupMobileIconViewModel) {
        return Companion.constructAndBind(context, mobileViewLogger, str, shadeCarrierGroupMobileIconViewModel);
    }

    public static final Pair<ModernShadeCarrierGroupMobileView, Job> constructAndBindKairos(Context context, MobileViewLogger mobileViewLogger, String str, ShadeCarrierGroupMobileIconViewModelKairos shadeCarrierGroupMobileIconViewModelKairos, CoroutineScope coroutineScope, int i, StatusBarLocation statusBarLocation, KairosNetwork kairosNetwork) {
        return Companion.constructAndBindKairos(context, mobileViewLogger, str, shadeCarrierGroupMobileIconViewModelKairos, coroutineScope, i, statusBarLocation, kairosNetwork);
    }

    public final int getSubId() {
        return this.subId;
    }

    public final void setSubId(int i) {
        this.subId = i;
    }

    @Override // android.view.View
    public String toString() {
        return KeyguardLogger$$ExternalSyntheticOutline0.m("ModernShadeCarrierGroupMobileView(subId=", this.subId, ", viewString=", super.toString());
    }
}
