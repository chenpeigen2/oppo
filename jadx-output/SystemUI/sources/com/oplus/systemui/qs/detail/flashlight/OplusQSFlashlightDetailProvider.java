package com.oplus.systemui.qs.detail.flashlight;

import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.GhostedViewTransitionAnimatorController;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.oplus.systemui.common.dialog.detail.FlashLightTargetAnimatorController;
import com.oplus.systemui.flashlight.effect.FlashlightThreeFlashCardSwipeTouchHelper;
import com.oplus.systemui.flashlight.feature.FlashlightThreeFlashFeature;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.detail.flashlight.FlashlightCardInteractionListener;
import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView;
import com.oplus.systemui.qs.detail.flashlight.binder.FlashlightDetailBinder;
import com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel;
import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSFlashlightDetailProvider implements ViewDialogAdapter, DetailAnimationManager.AnimationCallBack {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSFlashlightDetailProvider";
    private final Context context;
    private final FlashlightDetailViewModel.Factory viewModelFactory;
    private WeakReference<OplusQSFlashlightDetailView> detailView = new WeakReference<>(null);
    private final AtomicReference<Boolean> showingState = new AtomicReference<>(Boolean.FALSE);
    private final DisposableHandles disposableHandles = new DisposableHandles();
    private WeakReference<View> expandableViewRef = new WeakReference<>(null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQSFlashlightDetailProvider(Context context, FlashlightDetailViewModel.Factory factory) {
        this.context = context;
        this.viewModelFactory = factory;
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public /* bridge */ /* synthetic */ ViewDialogAnimationManager createAnimationManager(View view) {
        return super.createAnimationManager(view);
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public View createDialogView(Context context) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, OpaqueKey$$ExternalSyntheticOutline0.m(this.detailView.get(), "createDialogView detailView="), null, 8);
        OplusQSFlashlightDetailView oplusQSFlashlightDetailViewPrepareFlashLightDetailView = prepareFlashLightDetailView();
        oplusQSFlashlightDetailViewPrepareFlashLightDetailView.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSFlashlightDetailView-->bindForShow()");
        }
        boolean zIsLandscape = DeviceUtil.isLandscape(oplusQSFlashlightDetailViewPrepareFlashLightDetailView.getContext());
        if (oplusQSFlashlightDetailViewPrepareFlashLightDetailView.mIsLandscape != zIsLandscape) {
            oplusQSFlashlightDetailViewPrepareFlashLightDetailView.mIsLandscape = zIsLandscape;
            oplusQSFlashlightDetailViewPrepareFlashLightDetailView.rebuildStructureForOrientation(false);
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("ensureLayoutMatchesOrientation() isLandscape = ", "OplusQSFlashlightDetailView-->", "SystemUi--QuickSettings", oplusQSFlashlightDetailViewPrepareFlashLightDetailView.mIsLandscape);
        }
        oplusQSFlashlightDetailViewPrepareFlashLightDetailView.onThreeFlashConfigure();
        oplusQSFlashlightDetailViewPrepareFlashLightDetailView.onThreeFlashSecondaryViewShowed();
        oplusQSFlashlightDetailViewPrepareFlashLightDetailView.refreshAppearance();
        oplusQSFlashlightDetailViewPrepareFlashLightDetailView.attachFlashlightEffectsInternal();
        this.disposableHandles.plusAssign(FlashlightDetailBinder.INSTANCE.bind(oplusQSFlashlightDetailViewPrepareFlashLightDetailView, this.viewModelFactory));
        return oplusQSFlashlightDetailViewPrepareFlashLightDetailView;
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager.AnimationCallBack
    public TransitionAnimator.Controller createEndController(Pair<? extends View, Float> pair, Triple<? extends View, Integer, ? extends Function0> triple, boolean z) {
        OplusQSFlashlightDetailView oplusQSFlashlightDetailView;
        View first = pair.getFirst();
        if (first == null || (oplusQSFlashlightDetailView = this.detailView.get()) == null) {
            return null;
        }
        return !z ? new GhostedViewTransitionAnimatorController(first, (Integer) null, (ActivityTransitionAnimator.TransitionCookie) null, (ComponentName) null, (Integer) null, false, (InteractionJankMonitor) null, pair.getSecond(), true, (Float) null, 1662) : new FlashLightTargetAnimatorController(oplusQSFlashlightDetailView, z);
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager.AnimationCallBack
    public TransitionAnimator.Controller createStartController(Pair<? extends View, Float> pair, Triple<? extends View, Integer, ? extends Function0> triple, boolean z) {
        OplusQSFlashlightDetailView oplusQSFlashlightDetailView;
        View first = pair.getFirst();
        if (first == null || (oplusQSFlashlightDetailView = this.detailView.get()) == null) {
            return null;
        }
        return z ? new GhostedViewTransitionAnimatorController(first, (Integer) null, (ActivityTransitionAnimator.TransitionCookie) null, (ComponentName) null, (Integer) null, false, (InteractionJankMonitor) null, pair.getSecond(), true, (Float) null, 1662) : new FlashLightTargetAnimatorController(oplusQSFlashlightDetailView, z);
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public int getContentViewId() {
        return ScrimUtil.isBAnimLevel(false) ? super.getContentViewId() : R.id.flashlight_card;
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public View getExpandableView() {
        return this.expandableViewRef.get();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public /* bridge */ /* synthetic */ int getHideContentViewId() {
        return super.getHideContentViewId();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public String getViewTag() {
        return "flashlight";
    }

    public final boolean isShowing() {
        return this.showingState.get().booleanValue();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public final void onAnimationStart(boolean z) {
        OplusQSFlashlightDetailView oplusQSFlashlightDetailView = this.detailView.get();
        if (oplusQSFlashlightDetailView != null) {
            oplusQSFlashlightDetailView.setCardEnabled(z);
        }
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public final void onDismiss() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onDismiss.", null, 8);
        this.showingState.set(Boolean.FALSE);
        releaseFlashLightDetailView();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public final void onIntercept() {
        releaseFlashLightDetailView();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public final void onShow() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onShow.", null, 8);
        this.showingState.set(Boolean.TRUE);
    }

    public final OplusQSFlashlightDetailView prepareFlashLightDetailView() {
        OplusQSFlashlightDetailView oplusQSFlashlightDetailView = this.detailView.get();
        if (oplusQSFlashlightDetailView != null) {
            return oplusQSFlashlightDetailView;
        }
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        if (!FlashlightThreeFlashFeature.factoriesInstalled) {
            final int i = 0;
            OplusQSFlashlightDetailView.Companion.installFactory(new Function1() { // from class: com.oplus.systemui.flashlight.feature.FlashlightThreeFlashFeature$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i) {
                        case 0:
                            return new FlashlightThreeFlashDetailView((Context) obj);
                        default:
                            return new FlashlightThreeFlashCardSwipeTouchHelper((FlashlightCardInteractionListener) obj);
                    }
                }
            });
            final int i2 = 1;
            FlashlightCardSwipeTouchHelper.Companion.installFactory(new Function1() { // from class: com.oplus.systemui.flashlight.feature.FlashlightThreeFlashFeature$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i2) {
                        case 0:
                            return new FlashlightThreeFlashDetailView((Context) obj);
                        default:
                            return new FlashlightThreeFlashCardSwipeTouchHelper((FlashlightCardInteractionListener) obj);
                    }
                }
            });
            FlashlightThreeFlashFeature.factoriesInstalled = true;
        }
        OplusQSFlashlightDetailView.Companion companion = OplusQSFlashlightDetailView.Companion;
        Context context = this.context;
        OplusQSFlashlightDetailView oplusQSFlashlightDetailViewCreate = companion.create(QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false)));
        this.detailView = new WeakReference<>(oplusQSFlashlightDetailViewCreate);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "prepareFlashLightDetailView: detailView=" + oplusQSFlashlightDetailViewCreate, null, 8);
        return oplusQSFlashlightDetailViewCreate;
    }

    public final void releaseFlashLightDetailView() {
        if (this.showingState.get().booleanValue()) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "releaseFlashLightDetailView: dialog is showing, skip", null, 8);
            return;
        }
        this.disposableHandles.dispose();
        OplusQSFlashlightDetailView oplusQSFlashlightDetailView = this.detailView.get();
        if (oplusQSFlashlightDetailView != null) {
            oplusQSFlashlightDetailView.destroyDialog();
        }
        this.detailView.clear();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public void setExpandableView(View view) {
        this.expandableViewRef = new WeakReference<>(view);
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public final boolean windowInsetsEnabled() {
        return false;
    }
}
