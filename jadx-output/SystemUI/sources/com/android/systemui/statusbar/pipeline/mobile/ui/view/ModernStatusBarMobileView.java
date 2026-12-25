package com.android.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModelKairos;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ModernStatusBarMobileView extends ModernStatusBarView {
    public static final Companion Companion = new Companion();
    public int subId;

    public ModernStatusBarMobileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.subId = -1;
    }

    public static final Pair<ModernStatusBarMobileView, Job> constructAndBind(Context context, MobileViewLogger mobileViewLogger, String str, LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos, CoroutineScope coroutineScope, int i, StatusBarLocation statusBarLocation, KairosNetwork kairosNetwork) {
        return Companion.constructAndBind(context, mobileViewLogger, str, locationBasedMobileViewModelKairos, coroutineScope, i, statusBarLocation, kairosNetwork);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ int getSlotTag() {
        return super.getSlotTag();
    }

    public final int getSubId() {
        return this.subId;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
    }

    public final void setSubId(int i) {
        this.subId = i;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ void setVisibleState(int i) {
        super.setVisibleState(i);
    }

    @Override // android.view.View
    public String toString() {
        String slot = getSlot();
        int i = this.subId;
        boolean zIsCollecting = this.binding != null ? getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().isCollecting() : false;
        String visibleStateString = StatusBarIconView.getVisibleStateString(getVisibleState());
        String string = super.toString();
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "ModernStatusBarMobileView(slot='", slot, "', subId=", ", isCollecting=");
        DeviceItem$$ExternalSyntheticOutline0.m(", visibleState=", visibleStateString, "); viewString=", sbM4621m, zIsCollecting);
        sbM4621m.append(string);
        return sbM4621m.toString();
    }

    public static final ModernStatusBarMobileView constructAndBind(Context context, MobileViewLogger mobileViewLogger, String str, LocationBasedMobileViewModel locationBasedMobileViewModel) {
        return Companion.constructAndBind(context, mobileViewLogger, str, locationBasedMobileViewModel);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Pair<ModernStatusBarMobileView, Job> constructAndBind(Context context, MobileViewLogger mobileViewLogger, String str, LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos, CoroutineScope coroutineScope, int i, StatusBarLocation statusBarLocation, KairosNetwork kairosNetwork) {
            ModernStatusBarMobileView modernStatusBarMobileView = (ModernStatusBarMobileView) LayoutInflater.from(context).inflate(R.layout.status_bar_mobile_signal_group_new, (ViewGroup) null);
            modernStatusBarMobileView.getClass();
            modernStatusBarMobileView.setSubId(i);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ModernStatusBarMobileView$Companion$$ExternalSyntheticLambda0 modernStatusBarMobileView$Companion$$ExternalSyntheticLambda0 = new ModernStatusBarMobileView$Companion$$ExternalSyntheticLambda0();
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda0.f$0 = i;
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda0.f$1 = modernStatusBarMobileView;
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda0.f$2 = mobileViewLogger;
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda0.f$3 = coroutineScope;
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda0.f$4 = kairosNetwork;
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda0.f$5 = ref$ObjectRef;
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda0.f$6 = locationBasedMobileViewModelKairos;
            VarHandle.storeStoreFence();
            modernStatusBarMobileView.initView(str, modernStatusBarMobileView$Companion$$ExternalSyntheticLambda0);
            mobileViewLogger.logNewViewBinding(modernStatusBarMobileView, locationBasedMobileViewModelKairos, statusBarLocation.name());
            T t = ref$ObjectRef.element;
            return TuplesKt.to(modernStatusBarMobileView, t != 0 ? (Job) t : null);
        }

        public final ModernStatusBarMobileView constructAndBind(Context context, MobileViewLogger mobileViewLogger, String str, LocationBasedMobileViewModel locationBasedMobileViewModel) {
            ModernStatusBarMobileView modernStatusBarMobileViewInflateMobileView = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().inflateMobileView(context, locationBasedMobileViewModel.getLocation());
            modernStatusBarMobileViewInflateMobileView.getClass();
            modernStatusBarMobileViewInflateMobileView.setSubId(locationBasedMobileViewModel.getSubscriptionId());
            ModernStatusBarMobileView$Companion$$ExternalSyntheticLambda1 modernStatusBarMobileView$Companion$$ExternalSyntheticLambda1 = new ModernStatusBarMobileView$Companion$$ExternalSyntheticLambda1();
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda1.f$0 = modernStatusBarMobileViewInflateMobileView;
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda1.f$1 = locationBasedMobileViewModel;
            modernStatusBarMobileView$Companion$$ExternalSyntheticLambda1.f$2 = mobileViewLogger;
            VarHandle.storeStoreFence();
            modernStatusBarMobileViewInflateMobileView.initView(str, modernStatusBarMobileView$Companion$$ExternalSyntheticLambda1);
            mobileViewLogger.logNewViewBinding(modernStatusBarMobileViewInflateMobileView, locationBasedMobileViewModel);
            return modernStatusBarMobileViewInflateMobileView;
        }
    }
}
