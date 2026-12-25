package com.android.systemui.qs.deprecated;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Trace;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.android.systemui.util.LifecycleFragment;
import com.oplus.systemui.qs.dagger.OplusQSFragmentComponent;
import java.util.function.Consumer;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QSFragmentLegacy extends LifecycleFragment implements QS {
    public final OplusQSFragmentComponent.Factory mQsComponentFactory;
    public QSImpl mQsImpl;
    public final Provider mQsImplProvider;

    public QSFragmentLegacy(Provider provider, OplusQSFragmentComponent.Factory factory) {
        this.mQsComponentFactory = factory;
        this.mQsImplProvider = provider;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void animateHeaderSlidingOut() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.animateHeaderSlidingOut();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeCustomizer() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.closeCustomizer();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeDetail() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.closeDetail();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getDesiredHeight() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getDesiredHeight();
        }
        return 0;
    }

    public View getHeader() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getHeader();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderBottom() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getHeaderBottom();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void getHeaderBoundsOnScreen(Rect rect) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.getHeaderBoundsOnScreen(rect);
        } else {
            rect.setEmpty();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderLeft() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getHeaderLeft();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderTop() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getHeaderTop();
        }
        return 0;
    }

    public int getHeightDiff() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getHeightDiff();
        }
        return 0;
    }

    public QSPanelController getQSPanelController() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getQSPanelController();
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getQsMinExpansionHeight() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.getQsMinExpansionHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void hideImmediately() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.hideImmediately();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isCustomizing() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.isCustomizing();
        }
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isFullyCollapsed() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.isFullyCollapsed();
        }
        return true;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isHeaderShown() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.mHeader.isShown();
        }
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isShowingDetail() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            return qSImpl.isShowingDetail();
        }
        return false;
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.onConfigurationChanged(configuration);
        }
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            Trace.beginSection("QSFragment#onCreateView");
            return layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), R.style.Theme_SystemUI_QuickSettings)).inflate(R.layout.qs_panel, viewGroup, false);
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.onDestroy();
            this.mQsImpl = null;
        }
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            bundle.putBoolean("expanded", qSImpl.mQsExpanded);
            bundle.putBoolean("listening", qSImpl.mListening);
            bundle.putBoolean("visible", qSImpl.mQsVisible);
            IQSCustomizerController iQSCustomizerController = qSImpl.mQSCustomizerController;
            if (iQSCustomizerController != null) {
                iQSCustomizerController.saveInstanceState(bundle);
            }
            if (qSImpl.mQsExpanded) {
                qSImpl.mQSPanelController.getTileLayout().saveInstanceState(bundle);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        OplusQSFragmentComponent oplusQSFragmentComponentCreate = this.mQsComponentFactory.create(getView());
        QSImpl qSImpl = (QSImpl) this.mQsImplProvider.get();
        this.mQsImpl = qSImpl;
        qSImpl.mDumpManager.registerDumpable(qSImpl.getClass().getSimpleName(), qSImpl);
        this.mQsImpl.onComponentCreated(oplusQSFragmentComponentCreate, bundle);
    }

    public void setBrightnessMirrorController(MirrorController mirrorController) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setBrightnessMirrorController(mirrorController);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setCollapseExpandAction(Runnable runnable) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setCollapseExpandAction(runnable);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setCollapsedMediaVisibilityChangedListener(Consumer<Boolean> consumer) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setContainerController(QSContainerController qSContainerController) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setContainerController(qSContainerController);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setExpanded(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setExpanded(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setFancyClipping(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setFancyClipping(i, i2, i3, i4, i5, z, z2);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setHeaderClickable(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setHeaderClickable(z);
        }
    }

    public void setHeaderListening(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setHeaderListening(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setHeightOverride(int i) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setHeightOverride(i);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setInSplitShade(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setInSplitShade(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setIsNotificationPanelFullWidth(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setIsNotificationPanelFullWidth(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setListening(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setListening(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setOverScrollAmount(int i) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setOverScrollAmount(i);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setOverscrolling(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setOverscrolling(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setPanelView(QS.HeightListener heightListener) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setPanelView(heightListener);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQsExpansion(float f, float f2, float f3, float f4) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setQsExpansion(f, f2, f3, f4);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setQsVisible(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setQsVisible(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setScrollListener(QS.ScrollListener scrollListener) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setScrollListener(scrollListener);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setShouldUpdateSquishinessOnMedia(boolean z) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setShouldUpdateSquishinessOnMedia(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setTransitionToFullShadeProgress(boolean z, float f, float f2) {
        QSImpl qSImpl = this.mQsImpl;
        if (qSImpl != null) {
            qSImpl.setTransitionToFullShadeProgress(z, f, f2);
        }
    }
}
