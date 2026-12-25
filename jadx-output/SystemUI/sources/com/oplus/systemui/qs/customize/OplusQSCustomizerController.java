package com.oplus.systemui.qs.customize;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.android.systemui.panelanimation.platformblur.PlatformBlurManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSTileQueryHelper;
import com.android.systemui.plugins.qs.QSTileView;
import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.deprecated.QSPanel;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.qs.deprecated.QuickQSPanelController;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.LargeScreenUtils;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.blur.OplusQsColorManager;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.util.OpUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusQSCustomizerController extends ViewController implements IQSCustomizerController {
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass2 mConfigurationListener;
    public final OplusQSCustomizerToolbar mCustomizerToolbar;
    public boolean mIsNightMode;
    public final AnonymousClass1 mKeyguardCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final PlatformBlurManager mPlatformBlurManager;
    public final QSHost mQsTileHost;
    public final ScreenLifecycle mScreenLifecycle;
    public final OplusTileAdapter mTileAdapterHighLight;
    public final OplusTileAdapter mTileAdapterTop;
    public final OplusTileQueryHelper mTileQueryHelper;
    public final UiEventLogger mUiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.customize.OplusQSCustomizerController$1, reason: invalid class name */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ OplusQSCustomizerController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            OplusQSCustomizerController oplusQSCustomizerController = this.this$0;
            if (oplusQSCustomizerController.isAttachedToWindow() && ((KeyguardStateControllerImpl) oplusQSCustomizerController.mKeyguardStateController).mShowing && !((OplusQSCustomizer) oplusQSCustomizerController.mView).mOpening) {
                oplusQSCustomizerController.hideCustomizer();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.customize.OplusQSCustomizerController$2, reason: invalid class name */
    public final class AnonymousClass2 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ OplusQSCustomizerController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
            OplusQSCustomizerController oplusQSCustomizerController = this.this$0;
            oplusQSCustomizerController.getContext().getDisplay().getRotation();
            ((OplusQSCustomizer) oplusQSCustomizerController.mView).updateResources();
            TextView textView = ((OplusQSCustomizer) oplusQSCustomizerController.mView).mMoreFunctionLabel;
            if (textView != null) {
                textView.setTextAppearance(R.attr.couiTextAppearanceHeadline6);
            }
            oplusQSCustomizerController.hide(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.customize.OplusQSCustomizerController$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements View.OnLayoutChangeListener {
        public /* synthetic */ OplusQSCustomizerController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ((OplusQSCustomizer) this.this$0.mView).removeOnLayoutChangeListener(this);
            this.this$0.show(0, 0, true);
        }
    }

    public OplusQSCustomizerController(OplusQSCustomizer oplusQSCustomizer, OplusTileQueryHelper oplusTileQueryHelper, QSHost qSHost, ScreenLifecycle screenLifecycle, KeyguardStateController keyguardStateController, LightBarController lightBarController, ConfigurationController configurationController, UiEventLogger uiEventLogger, OplusQsColorManager oplusQsColorManager, PlatformBlurManager platformBlurManager) {
        super(oplusQSCustomizer);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass2;
        this.mTileQueryHelper = oplusTileQueryHelper;
        this.mQsTileHost = qSHost;
        this.mTileAdapterHighLight = oplusQSCustomizer.getTileAdapterHighLight();
        this.mTileAdapterTop = oplusQSCustomizer.getTileAdapterTop();
        this.mScreenLifecycle = screenLifecycle;
        this.mKeyguardStateController = keyguardStateController;
        this.mConfigurationController = configurationController;
        this.mUiEventLogger = uiEventLogger;
        this.mPlatformBlurManager = platformBlurManager;
        getContext().getDisplay().getRotation();
        this.mIsNightMode = OplusDarkModeUtil.isNightMode(oplusQSCustomizer.getContext());
        OplusQSCustomizerController$$ExternalSyntheticLambda2 oplusQSCustomizerController$$ExternalSyntheticLambda2 = new OplusQSCustomizerController$$ExternalSyntheticLambda2();
        oplusQSCustomizerController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        oplusQSCustomizer.setSaveRunnable(oplusQSCustomizerController$$ExternalSyntheticLambda2);
        this.mCustomizerToolbar = oplusQSCustomizer.getToolbar();
        oplusTileQueryHelper.queryTiles();
        updateTextColor$1(QsColorUtil.getQsColorState());
        init();
    }

    public final void hide(boolean z) {
        if (((OplusQSCustomizer) this.mView).mIsShown) {
            this.mPlatformBlurManager.forceStopMotionBlurRefresh(false);
            MetricsLogger.hidden(getContext(), 358);
            save();
            ((OplusQSCustomizer) this.mView).hide(z);
            this.mCustomizerToolbar.dismissPopupWindow();
            ((KeyguardStateControllerImpl) this.mKeyguardStateController).removeCallback(this.mKeyguardCallback);
            ((LightBarControllerImpl) ((OplusQSCustomizer) this.mView).mLightBarController).setQsCustomizing(false);
        }
    }

    public final void hideCustomizer() {
        hide(this.mScreenLifecycle.getScreenState() != 0);
    }

    public final boolean isCustomizing() {
        OplusQSCustomizer oplusQSCustomizer = (OplusQSCustomizer) this.mView;
        return oplusQSCustomizer.mCustomizing || oplusQSCustomizer.mOpening;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        Trace.traceBegin(8L, "OplusQSCustomizerController onViewAttached");
        this.mTileQueryHelper.setColorTileStateListener((QSTileQueryHelper.ColorTileStateListener) this.mView);
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        OplusQSCustomizerController$$ExternalSyntheticLambda0 oplusQSCustomizerController$$ExternalSyntheticLambda0 = new OplusQSCustomizerController$$ExternalSyntheticLambda0();
        oplusQSCustomizerController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        OplusQSCustomizerToolbar oplusQSCustomizerToolbar = this.mCustomizerToolbar;
        oplusQSCustomizerToolbar.setOnBackClickListener(oplusQSCustomizerController$$ExternalSyntheticLambda0);
        OplusQSCustomizerController$$ExternalSyntheticLambda1 oplusQSCustomizerController$$ExternalSyntheticLambda1 = new OplusQSCustomizerController$$ExternalSyntheticLambda1();
        oplusQSCustomizerController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        oplusQSCustomizerToolbar.setOnMoreItemClickListener(oplusQSCustomizerController$$ExternalSyntheticLambda1);
        Trace.traceEnd(8L);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        OplusTileQueryHelper oplusTileQueryHelper = this.mTileQueryHelper;
        oplusTileQueryHelper.setColorTileStateListener(null);
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        OplusQSCustomizerToolbar oplusQSCustomizerToolbar = this.mCustomizerToolbar;
        oplusQSCustomizerToolbar.setOnBackClickListener(null);
        oplusQSCustomizerToolbar.setOnMoreItemClickListener(null);
        oplusTileQueryHelper.clearCacheTile();
    }

    @Override // com.android.systemui.qs.deprecated.customize.IQSCustomizerController
    public final void restoreInstanceState(Bundle bundle) {
        if (bundle.getBoolean("qs_customizing")) {
            OplusQSCustomizer oplusQSCustomizer = (OplusQSCustomizer) this.mView;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            VarHandle.storeStoreFence();
            oplusQSCustomizer.addOnLayoutChangeListener(anonymousClass3);
        }
    }

    public final void save() {
        if (this.mTileQueryHelper.isFinished) {
            ArrayList arrayList = new ArrayList();
            OplusTileAdapter oplusTileAdapter = this.mTileAdapterHighLight;
            arrayList.addAll(oplusTileAdapter.getTiles());
            OplusTileAdapter oplusTileAdapter2 = this.mTileAdapterTop;
            arrayList.addAll(oplusTileAdapter2.getTiles());
            List arrayList2 = new ArrayList();
            arrayList2.addAll(oplusTileAdapter.getCurrentSpecs());
            arrayList2.addAll(oplusTileAdapter2.getCurrentSpecs());
            ArrayList arrayList3 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null && ((QSTileQueryHelper.OplusTileInfo) arrayList.get(i)).getVisible() && ((QSTileQueryHelper.OplusTileInfo) arrayList.get(i)).getSpec() != null) {
                    arrayList3.add(((QSTileQueryHelper.OplusTileInfo) arrayList.get(i)).getSpec());
                }
            }
            this.mQsTileHost.changeTilesByUser(arrayList2, arrayList3);
            if (arrayList2.equals(arrayList3)) {
                return;
            }
            boolean isEditTileBefore = OpUtils.getIsEditTileBefore();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSCustomizerController", "newSpecs=" + arrayList3 + ", " + isEditTileBefore);
            }
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isExpRegion() || isEditTileBefore) {
                return;
            }
            Context context = getContext();
            if (FeatureOption.isExpRegion()) {
                if (!OpUtils.sEditTileBefore) {
                    Settings.Secure.putIntForUser(context.getContentResolver(), "sysui_qs_edited", 1, 0);
                    Log.d("OpUtils", "edit tile");
                }
                OpUtils.sEditTileBefore = true;
            }
        }
    }

    @Override // com.android.systemui.qs.deprecated.customize.IQSCustomizerController
    public final void saveInstanceState(Bundle bundle) {
        if (((OplusQSCustomizer) this.mView).mIsShown) {
            ((KeyguardStateControllerImpl) this.mKeyguardStateController).removeCallback(this.mKeyguardCallback);
        }
        OplusQSCustomizer oplusQSCustomizer = (OplusQSCustomizer) this.mView;
        bundle.putBoolean("qs_customizing", oplusQSCustomizer.mCustomizing || oplusQSCustomizer.mOpening);
    }

    @Override // com.android.systemui.qs.deprecated.customize.IQSCustomizerController
    public void setContainerController(QSContainerController qSContainerController) {
        ((OplusQSCustomizer) this.mView).setContainer(qSContainerController);
    }

    @Override // com.android.systemui.qs.deprecated.customize.IQSCustomizerController
    public void setQs(QS qs) {
        ((OplusQSCustomizer) this.mView).setQs(qs);
    }

    public final void show(int i, int i2, boolean z) {
        if (!LargeScreenUtils.shouldShowEditOption(((OplusQSCustomizer) this.mView).getResources())) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSCustomizerController", "can not show editor due to split notification shade.");
                return;
            }
            return;
        }
        if (((OplusQSCustomizer) this.mView).mIsShown) {
            return;
        }
        TaskbarDelegate$1$$ExternalSyntheticOutline0.m("show immediate= ", LogUtil.TAG_QS, "OplusQSCustomizerController", z);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        if (keyguardStateControllerImpl.mShowing) {
            this.mPlatformBlurManager.forceStopMotionBlurRefresh(true);
        }
        ((OplusQSCustomizer) this.mView).initAdapter();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        for (QSTile qSTile : this.mQsTileHost.getTiles()) {
            if (i3 <= 1) {
                arrayList.add(qSTile.getTileSpec());
            } else {
                arrayList2.add(qSTile.getTileSpec());
            }
            i3++;
        }
        OplusTileAdapter oplusTileAdapter = this.mTileAdapterHighLight;
        oplusTileAdapter.setTileSpecs(arrayList);
        oplusTileAdapter.notifyDataSetChanged();
        OplusTileAdapter oplusTileAdapter2 = this.mTileAdapterTop;
        oplusTileAdapter2.setTileSpecs(arrayList2);
        oplusTileAdapter2.notifyDataSetChanged();
        View view = this.mView;
        if (z) {
            ((OplusQSCustomizer) view).showImmediately();
        } else {
            ((OplusQSCustomizer) view).show();
            this.mUiEventLogger.log(QSEditEvent.QS_EDIT_OPEN);
        }
        this.mTileQueryHelper.queryTiles();
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this.mKeyguardCallback);
        ((LightBarControllerImpl) ((OplusQSCustomizer) this.mView).mLightBarController).setQsCustomizing(false);
        updateTextColor$1(QsColorUtil.getQsColorState());
    }

    @Override // com.android.systemui.qs.deprecated.customize.IQSCustomizerController
    public final void showWorkTileAnime(int i, boolean z, QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController) {
        if (!z || i < getContext().getResources().getInteger(R.integer.trigger_anime_min_top) || i > getContext().getResources().getInteger(R.integer.trigger_anime_max_top)) {
            return;
        }
        QSHost qSHost = this.mQsTileHost;
        if (qSHost == null || qSHost.indexOf("work") == -1) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSCustomizerController", "do not have work profile mode");
                return;
            }
            return;
        }
        QSTileView tileView = null;
        QSTileView tileView2 = (qSPanelController == null || !((QSPanel) qSPanelController.mView).mExpanded) ? null : qSPanelController.getTileView();
        if (tileView2 != null) {
            tileView = tileView2;
        } else if (quickQSPanelController != null) {
            tileView = quickQSPanelController.getTileView();
        }
        if (tileView != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(tileView, PropertyValuesHolder.ofFloat(MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.0f, 0.1f), PropertyValuesHolder.ofFloat(MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.0f, 0.1f));
            objectAnimatorOfPropertyValuesHolder.setDuration(500L);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(tileView, PropertyValuesHolder.ofFloat(MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.1f, 1.0f), PropertyValuesHolder.ofFloat(MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.1f, 1.0f));
            objectAnimatorOfPropertyValuesHolder2.setDuration(1000L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
            animatorSet.start();
            CustomizeFeatureOption.setSupportWorTileAnime(false);
        }
    }

    public final void updateTextColor$1(int i) {
        LogUtil.i(LogUtil.TAG_QS, "OplusQSCustomizerController", "updateTextColor  qsColorState =" + i);
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(getContext());
        if (this.mIsNightMode != zIsNightMode) {
            this.mIsNightMode = zIsNightMode;
            ((OplusQSCustomizer) this.mView).mCustomizerToolbar.resetPopupWindow();
        }
        ((OplusQSCustomizer) this.mView).mCustomizerToolbar.updateResources(i);
        ((OplusQSCustomizer) this.mView).updateLabelColor(i);
        OplusQSCustomizer oplusQSCustomizer = (OplusQSCustomizer) this.mView;
        oplusQSCustomizer.mTileAdapterHighLight.setQsColorState(0);
        oplusQSCustomizer.mTileAdapterTop.setQsColorState(i);
        oplusQSCustomizer.mTileAdapterBottom.setQsColorState(i);
    }
}
