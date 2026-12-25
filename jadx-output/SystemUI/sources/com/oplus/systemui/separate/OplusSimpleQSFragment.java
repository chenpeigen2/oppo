package com.oplus.systemui.separate;

import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.qs.deprecated.BaseQuickStatusBarHeader;
import com.android.systemui.separate.OplusSimpleQSManager;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.android.systemui.util.LifecycleFragment;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSimpleQSFragment extends LifecycleFragment implements QS {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusSimpleQSFragment";
    private BaseQuickStatusBarHeader header;
    private OplusQSSimpleHeader simpleQsHeader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    private final View getHeader() {
        return this.header;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void animateHeaderSlidingOut() {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeCustomizer() {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeDetail() {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getDesiredHeight() {
        View view = getView();
        if (view != null) {
            return view.getMeasuredHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderBottom() {
        return getHeader().getBottom();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void getHeaderBoundsOnScreen(Rect rect) {
        BaseQuickStatusBarHeader baseQuickStatusBarHeader = this.header;
        if (baseQuickStatusBarHeader != null) {
            baseQuickStatusBarHeader.getBoundsOnScreen(rect);
        } else if (rect != null) {
            rect.setEmpty();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderLeft() {
        return getHeader().getLeft();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderTop() {
        return getHeader().getTop();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getQsMinExpansionHeight() {
        OplusQSSimpleHeader oplusQSSimpleHeader = this.simpleQsHeader;
        if (oplusQSSimpleHeader != null) {
            return oplusQSSimpleHeader.getSimpleQSHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void hideImmediately() {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isCustomizing() {
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isHeaderShown() {
        BaseQuickStatusBarHeader baseQuickStatusBarHeader = this.header;
        if (baseQuickStatusBarHeader != null) {
            return baseQuickStatusBarHeader.isShown();
        }
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isShowingDetail() {
        return false;
    }

    @Override // com.android.systemui.util.LifecycleFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.oplus_qs_simple_header, viewGroup, false);
    }

    @Override // com.android.systemui.util.LifecycleFragment, android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "onDestroy", null, 8);
        ((OplusSimpleQSManager) DependencyEx.sDependency.getDependency(OplusSimpleQSManager.class)).onDestroy();
    }

    @Override // android.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.simpleQsHeader = (OplusQSSimpleHeader) view.requireViewById(R.id.simple_qs_footer);
        this.header = (BaseQuickStatusBarHeader) view.requireViewById(R.id.header);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "onViewCreated", null, 8);
        ((OplusSimpleQSManager) DependencyEx.sDependency.getDependency(OplusSimpleQSManager.class)).onViewCreated(view);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setCollapseExpandAction(Runnable runnable) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setCollapsedMediaVisibilityChangedListener(Consumer<Boolean> consumer) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setContainerController(QSContainerController qSContainerController) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setExpanded(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setFancyClipping(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setHeaderClickable(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setHeightOverride(int i) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setInSplitShade(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setIsNotificationPanelFullWidth(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setListening(boolean z) {
        ((OplusSimpleQSManager) DependencyEx.sDependency.getDependency(OplusSimpleQSManager.class)).setListening(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setOverscrolling(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setPanelView(QS.HeightListener heightListener) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQsExpansion(float f, float f2, float f3, float f4) {
        if (f > 0.0f && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("setQsExpansion qsExpansionFraction: ", f, ",,panelExpansionFraction: ", f2, "OplusSimpleQSFragment-->"));
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setQsVisible(boolean z) {
        View view;
        if (z && ((view = getView()) == null || view.getVisibility() != 0)) {
            ((OplusSimpleQSManager) DependencyEx.sDependency.getDependency(OplusSimpleQSManager.class)).updateFakeLocation();
        }
        View view2 = getView();
        if (view2 != null) {
            view2.setVisibility(z ? 0 : 4);
        }
        ((OplusSimpleQSManager) DependencyEx.sDependency.getDependency(OplusSimpleQSManager.class)).setQsVisible(z);
    }
}
