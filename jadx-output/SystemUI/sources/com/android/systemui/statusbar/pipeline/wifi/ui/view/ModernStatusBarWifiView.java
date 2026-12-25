package com.android.systemui.statusbar.pipeline.wifi.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.LocationBasedWifiViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ModernStatusBarWifiView extends ModernStatusBarView {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @SuppressLint({"InflateParams"})
        public final ModernStatusBarWifiView constructAndBind(Context context, String str, LocationBasedWifiViewModel locationBasedWifiViewModel, StatusBarLocation statusBarLocation) {
            ModernStatusBarWifiView modernStatusBarWifiViewInflateWifiView = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusWifiSignalEx().inflateWifiView(context, statusBarLocation);
            Companion companion = ModernStatusBarWifiView.Companion;
            modernStatusBarWifiViewInflateWifiView.getClass();
            ModernStatusBarWifiView$Companion$$ExternalSyntheticLambda0 modernStatusBarWifiView$Companion$$ExternalSyntheticLambda0 = new ModernStatusBarWifiView$Companion$$ExternalSyntheticLambda0();
            modernStatusBarWifiView$Companion$$ExternalSyntheticLambda0.f$0 = modernStatusBarWifiViewInflateWifiView;
            modernStatusBarWifiView$Companion$$ExternalSyntheticLambda0.f$1 = locationBasedWifiViewModel;
            VarHandle.storeStoreFence();
            modernStatusBarWifiViewInflateWifiView.initView(str, modernStatusBarWifiView$Companion$$ExternalSyntheticLambda0);
            return modernStatusBarWifiViewInflateWifiView;
        }
    }

    public ModernStatusBarWifiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @SuppressLint({"InflateParams"})
    public static final ModernStatusBarWifiView constructAndBind(Context context, String str, LocationBasedWifiViewModel locationBasedWifiViewModel, StatusBarLocation statusBarLocation) {
        return Companion.constructAndBind(context, str, locationBasedWifiViewModel, statusBarLocation);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ int getSlotTag() {
        return super.getSlotTag();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView, com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ void setVisibleState(int i) {
        super.setVisibleState(i);
    }

    @Override // android.view.View
    public String toString() {
        return Fragment$5$$ExternalSyntheticOutline0.m(StatusBarIconView.getVisibleStateString(getVisibleState()), "); viewString=", super.toString(), KeyguardLogger$$ExternalSyntheticOutline0.m("ModernStatusBarWifiView(slot='", getSlot(), "', isCollecting=", getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().isCollecting(), ", visibleState="));
    }
}
