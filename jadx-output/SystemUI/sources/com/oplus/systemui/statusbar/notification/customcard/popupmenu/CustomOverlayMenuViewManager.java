package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.framerate.BoostFrameRateManager;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuAnchorHelper;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPanelView;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.motion.BlurUtils;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CustomOverlayMenuViewManager extends OverlayMenuViewManagerBase {
    public static final Companion Companion = new Companion();
    private static final String WINDOW_NAME = "OplusCustomPopupMenuPanelWindow";
    private final BoostFrameRateManager boostFrameRateManager;
    private final Lazy fluidBannerAdapter$delegate;
    private final Lazy shadeAdapter$delegate;
    private final ViewBlurManager viewBlurManager;
    private final Lazy viewCloner$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static CustomShadePlacementAdapter $r8$lambda$13YiGf_0ePWowu9bdGLOglJ_JUc(Context context, CustomOverlayMenuViewManager customOverlayMenuViewManager) {
        return new CustomShadePlacementAdapter(context, customOverlayMenuViewManager.getViewCloner());
    }

    public static FluidBannerPlacementAdapter $r8$lambda$agxm_iEuaX6no64Z2c_DFV568f0(Context context, CustomOverlayMenuViewManager customOverlayMenuViewManager) {
        return new FluidBannerPlacementAdapter(context, customOverlayMenuViewManager.getViewCloner());
    }

    public CustomOverlayMenuViewManager(Context context, ViewBlurManager viewBlurManager, BoostFrameRateManager boostFrameRateManager, ConfigurationController configurationController) {
        super(context, configurationController);
        this.viewBlurManager = viewBlurManager;
        this.boostFrameRateManager = boostFrameRateManager;
        CustomOverlayMenuViewManager$$ExternalSyntheticLambda0 customOverlayMenuViewManager$$ExternalSyntheticLambda0 = new CustomOverlayMenuViewManager$$ExternalSyntheticLambda0(0);
        customOverlayMenuViewManager$$ExternalSyntheticLambda0.f$0 = context;
        customOverlayMenuViewManager$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.viewCloner$delegate = LazyKt__LazyJVMKt.lazy(customOverlayMenuViewManager$$ExternalSyntheticLambda0);
        CustomOverlayMenuViewManager$$ExternalSyntheticLambda0 customOverlayMenuViewManager$$ExternalSyntheticLambda02 = new CustomOverlayMenuViewManager$$ExternalSyntheticLambda0(1);
        customOverlayMenuViewManager$$ExternalSyntheticLambda02.f$0 = context;
        customOverlayMenuViewManager$$ExternalSyntheticLambda02.f$1 = this;
        VarHandle.storeStoreFence();
        this.shadeAdapter$delegate = LazyKt__LazyJVMKt.lazy(customOverlayMenuViewManager$$ExternalSyntheticLambda02);
        CustomOverlayMenuViewManager$$ExternalSyntheticLambda0 customOverlayMenuViewManager$$ExternalSyntheticLambda03 = new CustomOverlayMenuViewManager$$ExternalSyntheticLambda0(2);
        customOverlayMenuViewManager$$ExternalSyntheticLambda03.f$0 = context;
        customOverlayMenuViewManager$$ExternalSyntheticLambda03.f$1 = this;
        VarHandle.storeStoreFence();
        this.fluidBannerAdapter$delegate = LazyKt__LazyJVMKt.lazy(customOverlayMenuViewManager$$ExternalSyntheticLambda03);
    }

    private final FluidBannerPlacementAdapter getFluidBannerAdapter() {
        return (FluidBannerPlacementAdapter) this.fluidBannerAdapter$delegate.getValue();
    }

    private final CustomShadePlacementAdapter getShadeAdapter() {
        return (CustomShadePlacementAdapter) this.shadeAdapter$delegate.getValue();
    }

    private final OplusCustomViewCloner getViewCloner() {
        return (OplusCustomViewCloner) this.viewCloner$delegate.getValue();
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public ViewBlurProxy blurProxyFor(View view) {
        NotificationBackgroundView mBackgroundNormal;
        if (!(view instanceof OplusCustomRow)) {
            return null;
        }
        BlurUtils.Companion.getClass();
        if (!BlurUtils.Companion.supportsBlursOnWindows() || (mBackgroundNormal = ((OplusCustomRow) view).getMBackgroundNormal()) == null) {
            return null;
        }
        return this.viewBlurManager.getBlurProxyForView(mBackgroundNormal);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public OverlayMenuAnchorHelper createAnchorHelper() {
        return new OverlayMenuAnchorHelper(getContext(), false);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public ViewGroup createPanel() {
        return new OverlayMenuPanelView(getContext(), true);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public void onOverlayDismissAnimationEnd(View view) {
        this.boostFrameRateManager.boostFrameRate(view, false);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public void onOverlayDismissAnimationStart(View view) {
        this.boostFrameRateManager.boostFrameRate(view, true);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public void onOverlayResourcesChanged(Configuration configuration) {
        getViewCloner().onConfigChanged(configuration);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public void onOverlayShowAnimationEnd(View view) {
        this.boostFrameRateManager.boostFrameRate(view, false);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public void onShown(View view, OverlayMenuPlacement overlayMenuPlacement, boolean z) {
        this.boostFrameRateManager.boostFrameRate(view, true);
        if (overlayMenuPlacement == OverlayMenuPlacement.FLUID_BANNER && z) {
            view.performHapticFeedback(0, 1);
        }
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public OverlayMenuPlacementAdapter placementAdapter(OverlayMenuPlacement overlayMenuPlacement) {
        int iOrdinal = overlayMenuPlacement.ordinal();
        if (iOrdinal == 0) {
            JobSupport$$ExternalSyntheticBUOutline0.m(overlayMenuPlacement, "CustomOverlayMenuViewManager does not support ");
            return null;
        }
        if (iOrdinal == 1) {
            return getShadeAdapter();
        }
        if (iOrdinal == 2) {
            return getFluidBannerAdapter();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public int popupAboveThresholdHeight(ViewGroup viewGroup) {
        return viewGroup.getHeight() / 2;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public void runWhenPanelReady(View view, Function0 function0) {
        if (view.isLaidOut() && !view.isLayoutRequested()) {
            function0.invoke();
            return;
        }
        CustomOverlayMenuViewManager$runWhenPanelReady$$inlined$doOnLayout$1 customOverlayMenuViewManager$runWhenPanelReady$$inlined$doOnLayout$1 = new CustomOverlayMenuViewManager$runWhenPanelReady$$inlined$doOnLayout$1();
        customOverlayMenuViewManager$runWhenPanelReady$$inlined$doOnLayout$1.$action$inlined$1 = function0;
        VarHandle.storeStoreFence();
        view.addOnLayoutChangeListener(customOverlayMenuViewManager$runWhenPanelReady$$inlined$doOnLayout$1);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuViewManagerBase
    public String windowTitle() {
        return WINDOW_NAME;
    }
}
