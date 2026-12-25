package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.seek.OplusQsDetailToggleTouchDelegate;
import com.oplus.systemui.qs.slider.OplusQsDetailRootView;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;
import com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusQSBrightnessVolumeDialogController implements ViewDialogAdapter {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSBrightnessVolumeDialogController";
    private WeakReference<View> expandableViewRef = new WeakReference<>(null);
    private OplusQsDetailRootView secondaryView;
    private final SysUIViewDialogInteractor viewDialogInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.slider.OplusQSBrightnessVolumeDialogController$onShow$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements OplusQsDetailRootView.OrientationChangedListener {
        public /* synthetic */ OplusQSBrightnessVolumeDialogController this$0;
    }

    public OplusQSBrightnessVolumeDialogController(SysUIViewDialogInteractor sysUIViewDialogInteractor) {
        this.viewDialogInteractor = sysUIViewDialogInteractor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setExpandSliderTouchDelegate(boolean z) {
        OplusQsDetailToggleSliderLayout slider;
        View expandableView = getExpandableView();
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = expandableView instanceof OplusQsBaseToggleSliderLayout ? (OplusQsBaseToggleSliderLayout) expandableView : null;
        if (oplusQsBaseToggleSliderLayout == null) {
            return;
        }
        if (!z) {
            OplusQsDetailToggleTouchDelegate sliderTouchDelegate = oplusQsBaseToggleSliderLayout.getSliderTouchDelegate();
            if (sliderTouchDelegate != null) {
                sliderTouchDelegate.destroy();
            }
            oplusQsBaseToggleSliderLayout.setSliderTouchDelegate(null);
            return;
        }
        OplusQsDetailRootView oplusQsDetailRootView = this.secondaryView;
        if (oplusQsDetailRootView == null || (slider = oplusQsDetailRootView.getSlider()) == null) {
            return;
        }
        OplusQsDetailToggleTouchDelegate sliderTouchDelegate2 = oplusQsBaseToggleSliderLayout.getSliderTouchDelegate();
        if (sliderTouchDelegate2 != null) {
            sliderTouchDelegate2.destroy();
        }
        oplusQsBaseToggleSliderLayout.setSliderTouchDelegate(new OplusQsDetailToggleTouchDelegate(oplusQsBaseToggleSliderLayout, slider));
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public ViewDialogAnimationManager createAnimationManager(View view) {
        return new OplusQsSliderDetailAnimationManager(view);
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public abstract /* synthetic */ View createDialogView(Context context);

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public int getContentViewId() {
        return R.id.qs_detail_view_slider;
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public View getExpandableView() {
        return this.expandableViewRef.get();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public /* bridge */ /* synthetic */ int getHideContentViewId() {
        return super.getHideContentViewId();
    }

    public final OplusQsDetailRootView getSecondaryView() {
        return this.secondaryView;
    }

    public final int getSecondaryViewLayout() {
        return R.layout.oplus_qs_detail_root_view;
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public String getViewTag() {
        return TAG;
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public final boolean needInterceptShadeTouchOnShow() {
        return false;
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public void onAnimationStart(boolean z) {
        OplusQsDetailToggleSliderLayout slider;
        if (z) {
            return;
        }
        OplusQsDetailRootView oplusQsDetailRootView = this.secondaryView;
        if (oplusQsDetailRootView != null) {
            oplusQsDetailRootView.setInterceptTouch(true);
        }
        OplusQsDetailRootView oplusQsDetailRootView2 = this.secondaryView;
        if (oplusQsDetailRootView2 == null || (slider = oplusQsDetailRootView2.getSlider()) == null) {
            return;
        }
        slider.stopPhysicsMove();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public void onDismiss() {
        LogUtil.i$default(LogUtil.TAG_QS, getViewTag(), "[onDismiss]", null, 8);
        OplusQsDetailRootView oplusQsDetailRootView = this.secondaryView;
        if (oplusQsDetailRootView != null) {
            oplusQsDetailRootView.setListener(null);
        }
        this.secondaryView = null;
        setExpandSliderTouchDelegate(false);
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public final void onShow() {
        setExpandSliderTouchDelegate(true);
        OplusQsDetailRootView oplusQsDetailRootView = this.secondaryView;
        if (oplusQsDetailRootView != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusQsDetailRootView.setListener(anonymousClass1);
        }
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public void setExpandableView(View view) {
        this.expandableViewRef = new WeakReference<>(view);
    }

    public final void setSecondaryView(OplusQsDetailRootView oplusQsDetailRootView) {
        this.secondaryView = oplusQsDetailRootView;
    }

    public final void showDialog(View view) {
        setExpandableView(view);
        this.viewDialogInteractor.showDialog(this);
    }
}
