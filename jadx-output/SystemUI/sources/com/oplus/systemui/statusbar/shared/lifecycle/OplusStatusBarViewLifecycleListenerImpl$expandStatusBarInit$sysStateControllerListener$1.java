package com.oplus.systemui.statusbar.shared.lifecycle;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.window.SurfaceSyncGroup;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ViewRootSync;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.SysUiStateController;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.dagger.OplusHomeStatusBarComponent;
import com.oplus.systemui.statusbar.OplusStatusBarDependencyExImpl;
import com.oplus.systemui.statusbar.seeding.CapsulePluginContainerController;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusStatusBarViewLifecycleListenerImpl$expandStatusBarInit$sysStateControllerListener$1 implements SysUiStateController.ISysUiStateListener {
    public /* synthetic */ OplusHomeStatusBarComponent $component;
    public /* synthetic */ PhoneStatusBarView $phoneStatusBarView;
    public /* synthetic */ Ref$ObjectRef $phoneStatusBarViewShownAnimator;
    public boolean expanded;
    public SurfaceSyncGroup surfaceSyncGroup;
    public /* synthetic */ OplusStatusBarViewLifecycleListenerImpl this$0;

    public final boolean getExpanded() {
        return this.expanded;
    }

    public final SurfaceSyncGroup getSurfaceSyncGroup() {
        return this.surfaceSyncGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [T, android.animation.Animator, android.animation.ObjectAnimator] */
    @Override // com.android.systemui.plugins.statusbar.SysUiStateController.ISysUiStateListener
    public final void onPanelExpandedChanged(boolean z, View view) {
        PhoneStatusBarView phoneStatusBarView = this.$phoneStatusBarView;
        OplusStatusBarViewLifecycleListenerImpl oplusStatusBarViewLifecycleListenerImpl = this.this$0;
        boolean zIsFullscreen = ((OplusStatusBarDependencyExImpl) oplusStatusBarViewLifecycleListenerImpl.statusBarDependencyEx.get()).isFullscreen();
        boolean z2 = !zIsFullscreen;
        if (z != this.expanded) {
            if (((KeyguardStateControllerImpl) oplusStatusBarViewLifecycleListenerImpl.keyguardStateController).mKeyguardFadingAway && z) {
                return;
            }
            this.expanded = z;
            SurfaceSyncGroup surfaceSyncGroup = this.surfaceSyncGroup;
            final int i = 0;
            final int i2 = 1;
            boolean z3 = (surfaceSyncGroup == null || surfaceSyncGroup.isComplete()) ? false : true;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", isStatusBarVisible=", "OplusStatusBarViewLifecycleListenerImpl-->", TextFieldImplKt$$ExternalSyntheticOutline0.m("onPanelExpandedChanged isExpanded=", ", isInProgress=", " surfaceSyncGroup:", z, z3), this.surfaceSyncGroup == null, z2));
            }
            boolean z4 = (z3 || zIsFullscreen) ? false : true;
            phoneStatusBarView.getClass();
            if (view != null) {
                view.setVisibility(this.expanded ? 0 : 4);
                if (z4 && this.expanded) {
                    this.surfaceSyncGroup = ViewRootSync.INSTANCE.synchronizeNextDraw(phoneStatusBarView, view, new Function0() { // from class: com.oplus.systemui.statusbar.shared.lifecycle.OplusStatusBarViewLifecycleListenerImpl$expandStatusBarInit$sysStateControllerListener$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i) {
                                case 0:
                                    OplusSysUiSchedMgr.Companion.getInstance().schedForNotificationShadeExpand(false);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    });
                } else if (z4) {
                    this.surfaceSyncGroup = ViewRootSync.INSTANCE.synchronizeNextDraw(phoneStatusBarView, view, new Function0() { // from class: com.oplus.systemui.statusbar.shared.lifecycle.OplusStatusBarViewLifecycleListenerImpl$expandStatusBarInit$sysStateControllerListener$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i2) {
                                case 0:
                                    OplusSysUiSchedMgr.Companion.getInstance().schedForNotificationShadeExpand(false);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    });
                } else if (this.expanded) {
                    OplusSysUiSchedMgr.Companion.getInstance().schedForNotificationShadeExpand(false);
                }
            }
            CapsulePluginContainerController statusBarCapsuleContainerController = this.$component.getStatusBarCapsuleContainerController();
            if (z) {
                statusBarCapsuleContainerController.setCapsuleFakeContainerAlpha(1.0f);
                statusBarCapsuleContainerController.onSeamlessExpandStart();
            } else {
                statusBarCapsuleContainerController.setCapsuleFakeContainerAlpha(0.0f);
                statusBarCapsuleContainerController.onSeamlessCollapseEnd();
            }
            Ref$ObjectRef ref$ObjectRef = this.$phoneStatusBarViewShownAnimator;
            boolean zBooleanValue = ((Boolean) oplusStatusBarViewLifecycleListenerImpl.shadeAnimationInteractor.isQsLaunchingActivity().getValue()).booleanValue();
            ValueAnimator valueAnimator = (ValueAnimator) ref$ObjectRef.element;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = z ? 0.0f : 1.0f;
            if (!zBooleanValue || Math.abs(f - phoneStatusBarView.getAlpha()) < 0.05f) {
                phoneStatusBarView.setAlpha(f);
                return;
            }
            ?? OfFloat = ObjectAnimator.ofFloat(phoneStatusBarView, (Property<PhoneStatusBarView, Float>) View.ALPHA, f);
            OfFloat.setDuration(320L);
            OplusStatusBarViewLifecycleListenerImpl$expandStatusBarInit$updatePhoneStatusBarViewShownState$lambda$11$$inlined$doOnEnd$1 oplusStatusBarViewLifecycleListenerImpl$expandStatusBarInit$updatePhoneStatusBarViewShownState$lambda$11$$inlined$doOnEnd$1 = new OplusStatusBarViewLifecycleListenerImpl$expandStatusBarInit$updatePhoneStatusBarViewShownState$lambda$11$$inlined$doOnEnd$1();
            oplusStatusBarViewLifecycleListenerImpl$expandStatusBarInit$updatePhoneStatusBarViewShownState$lambda$11$$inlined$doOnEnd$1.$phoneStatusBarViewShownAnimator$inlined = ref$ObjectRef;
            VarHandle.storeStoreFence();
            OfFloat.addListener(oplusStatusBarViewLifecycleListenerImpl$expandStatusBarInit$updatePhoneStatusBarViewShownState$lambda$11$$inlined$doOnEnd$1);
            OfFloat.start();
            ref$ObjectRef.element = OfFloat;
        }
    }

    public final void setExpanded(boolean z) {
        this.expanded = z;
    }

    public final void setSurfaceSyncGroup(SurfaceSyncGroup surfaceSyncGroup) {
        this.surfaceSyncGroup = surfaceSyncGroup;
    }
}
