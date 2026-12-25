package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.OplusPreviewInflater;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialPreloadView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppData;
import com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPictorailQuickAffordanceConfig extends OplusStartButtonAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusPictorailQuickAffordanceConfig";
    private final Flow lockScreenState;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusPictorailQuickAffordanceConfig(Context context, Lazy lazy) {
        super(context);
        this.oplusKeyguardBottomAreaControllerLazy = lazy;
        this.lockScreenState = FlowKt.combine(((OplusKeyguardBottomAreaController) lazy.get()).updateQuickAffordanceFlow(), brickModeFlow(), FlowConflatedKt.conflatedCallbackFlow(new OplusPictorailQuickAffordanceConfig$pictorialStateModeFlow$1(2, null)), new OplusPictorailQuickAffordanceConfig$lockScreenState$1(this, null));
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "pictorial";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ boolean getOnTriggeredWithKeyguardExit() {
        return super.getOnTriggeredWithKeyguardExit();
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_magazine_new;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ Object getPickerScreenState(Continuation continuation) {
        return super.getPickerScreenState(continuation);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public View getPreview(Context context) {
        return OplusPreviewInflater.Companion.getInstance(context).inflatePictorialPreview();
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        Object sliderLayout = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().getSliderLayout();
        if (sliderLayout != null && (sliderLayout instanceof KeyguardSliderLayout)) {
            KeyguardSliderLayout keyguardSliderLayout = (KeyguardSliderLayout) sliderLayout;
            if (keyguardSliderLayout.mPictorialPreloadViewOnRight != null) {
                keyguardSliderLayout.mPictorialMediator.getPictorialFactory().getPictorialPreloadHelper().onClickEntry();
                keyguardSliderLayout.mPictorialPreloadViewOnRight.startPictorialSlidePage("affordance");
            } else {
                PictorialPreloadView pictorialPreloadView = keyguardSliderLayout.mPictorialPreloadViewOnLeft;
                PictorialMediator pictorialMediator = keyguardSliderLayout.mPictorialMediator;
                if (pictorialPreloadView != null) {
                    pictorialMediator.getPictorialFactory().getPictorialPreloadHelper().onClickEntry();
                    keyguardSliderLayout.mPictorialPreloadViewOnLeft.startPictorialSlidePage("affordance");
                } else if (pictorialMediator.isPictorialEnable(false)) {
                    KgdLogUtil.i("KeyguardSliderLayout", "startPictorial from affordance without slide pager");
                    keyguardSliderLayout.mPictorialMediator.getPictorialFactory().getPictorialPreloadHelper().onClickEntry();
                    ((PictorialPreloadView) LayoutInflater.from(keyguardSliderLayout.getContext()).inflate(R.layout.kgd_pictoral_preload_view_layout, (ViewGroup) null)).startPictorialSlidePage("affordance");
                }
            }
        }
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        PictorialAppData pictorialAppData;
        String settingsTitle;
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        return (pictorialMediator == null || (pictorialAppData = pictorialMediator.getPictorialAppData()) == null || (settingsTitle = pictorialAppData.getSettingsTitle(getContext())) == null) ? getContext().getString(R.string.magazine_titles) : settingsTitle;
    }
}
