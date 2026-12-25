package com.oplus.systemui.media.output;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.OplusQsDialogSupply;
import com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider;
import com.oplus.systemui.common.dialog.OplusQsDialogSupplyExportApi;
import com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog;
import com.oplus.systemui.media.output.data.OutputAudioSharingInteractor;
import com.oplus.systemui.media.output.page.OplusPageManager;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaOutputPageController implements DetailAdapter, OplusThemeSystemUiDialog.ILifeCycleCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaOutputPageController";
    private final OutputAudioSharingInteractor audioSharingInteractor;
    private View detailContainer;
    private OplusQSDetailDialogProvider dialogProvider;
    private Flow height;
    public boolean isMediaDetailToMediaOutputAnimating;
    private final MediaDataManager mediaDataManager;
    private MediaSwitchingController mediaSwitchingController;
    private OplusPageManager pagesManager;
    private final SeekBarViewModel.Factory seekBarViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusMediaOutputPageController(OutputAudioSharingInteractor outputAudioSharingInteractor, SeekBarViewModel.Factory factory, MediaDataManager mediaDataManager) {
        this.audioSharingInteractor = outputAudioSharingInteractor;
        this.seekBarViewModelFactory = factory;
        this.mediaDataManager = mediaDataManager;
    }

    public static final void access$refreshDetailContainerSize(OplusMediaOutputPageController oplusMediaOutputPageController) {
        OplusPageManager oplusPageManager;
        Context context;
        int iCustomLandWidth;
        Flow detailHeightFlow = oplusMediaOutputPageController.getDetailHeightFlow();
        MutableStateFlow mutableStateFlow = detailHeightFlow instanceof MutableStateFlow ? (MutableStateFlow) detailHeightFlow : null;
        if (mutableStateFlow == null) {
            return;
        }
        int iCustomHeight = oplusMediaOutputPageController.customHeight();
        if (((Number) mutableStateFlow.getValue()).intValue() == iCustomHeight) {
            mutableStateFlow.setValue(Integer.valueOf(iCustomHeight ^ 1));
        }
        mutableStateFlow.setValue(Integer.valueOf(iCustomHeight));
        View view = oplusMediaOutputPageController.detailContainer;
        if (view == null || (oplusPageManager = oplusMediaOutputPageController.pagesManager) == null || (context = oplusPageManager.context()) == null || !DeviceUtil.isLandscape(context)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || (iCustomLandWidth = oplusMediaOutputPageController.customLandWidth()) <= 0 || marginLayoutParams.width == iCustomLandWidth) {
            return;
        }
        marginLayoutParams.width = iCustomLandWidth;
        view.setLayoutParams(marginLayoutParams);
    }

    public final void addPage(OplusMediaOutputPage oplusMediaOutputPage) {
        OplusPageManager oplusPageManager = this.pagesManager;
        if (oplusPageManager != null) {
            oplusPageManager.addPage(oplusMediaOutputPage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    @Override // com.android.systemui.plugins.qs.DetailAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View createDetailView(android.content.Context r10, android.view.View r11, android.view.ViewGroup r12, boolean r13) {
        /*
            r9 = this;
            com.oplus.systemui.media.output.page.OplusPageManager r0 = r9.pagesManager
            if (r0 != 0) goto L3e
            if (r12 == 0) goto L3e
            if (r10 == 0) goto L3e
            r0 = 2131362835(0x7f0a0413, float:1.8345462E38)
            android.view.View r11 = r11.findViewById(r0)
            r9.detailContainer = r11
            if (r11 == 0) goto L27
            com.oplus.systemui.media.output.page.OplusPageManager r0 = new com.oplus.systemui.media.output.page.OplusPageManager
            r0.<init>(r12, r11)
            com.oplus.systemui.media.output.OplusMediaOutputPageController$createDetailView$1$1$1 r11 = new com.oplus.systemui.media.output.OplusMediaOutputPageController$createDetailView$1$1$1
            r11.<init>()
            r11.this$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.setPageChangedListener(r11)
            r9.pagesManager = r0
        L27:
            com.android.systemui.media.dialog.MediaSwitchingController r5 = r9.mediaSwitchingController
            if (r5 == 0) goto L3e
            com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage r1 = new com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage
            com.oplus.systemui.media.output.data.OutputAudioSharingInteractor r4 = r9.audioSharingInteractor
            com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$Factory r6 = r9.seekBarViewModelFactory
            com.android.systemui.media.controls.domain.pipeline.MediaDataManager r7 = r9.mediaDataManager
            com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider r8 = r9.dialogProvider
            r3 = r9
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r3.addPage(r1)
            goto L40
        L3e:
            r3 = r9
            r2 = r10
        L40:
            android.view.View r9 = r3.createDetailView(r2, r12, r13)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.output.OplusMediaOutputPageController.createDetailView(android.content.Context, android.view.View, android.view.ViewGroup, boolean):android.view.View");
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final int customHeight() {
        Context context;
        OplusPageManager oplusPageManager = this.pagesManager;
        if (oplusPageManager == null || (context = oplusPageManager.context()) == null) {
            return 0;
        }
        OplusPageManager oplusPageManager2 = this.pagesManager;
        return (oplusPageManager2 != null ? (OplusMediaOutputPage) oplusPageManager2.curPage() : null) instanceof OplusMediaOutputSwitchingPage ? context.getResources().getDimensionPixelSize(R.dimen.qs_detail_media_output_switching_height) : context.getResources().getDimensionPixelSize(R.dimen.qs_detail_separate_height);
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final int customLandWidth() {
        Context context;
        OplusPageManager oplusPageManager = this.pagesManager;
        if (oplusPageManager == null || (context = oplusPageManager.context()) == null) {
            return 0;
        }
        OplusPageManager oplusPageManager2 = this.pagesManager;
        return (oplusPageManager2 != null ? (OplusMediaOutputPage) oplusPageManager2.curPage() : null) instanceof OplusMediaOutputSwitchingPage ? context.getResources().getDimensionPixelSize(R.dimen.qs_detail_media_output_switching_land_width) : context.getResources().getDimensionPixelSize(R.dimen.qs_detail_width);
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public Flow getDetailHeightFlow() {
        Flow flow = this.height;
        if (flow != null) {
            return flow;
        }
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Integer.valueOf(customHeight()));
        this.height = MutableStateFlow;
        return MutableStateFlow;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public DetailAdapter.DetailHeightType getDetailHeightType() {
        return DetailAdapter.DetailHeightType.CUSTOM;
    }

    public final OplusQSDetailDialogProvider getDialogProvider() {
        return this.dialogProvider;
    }

    public final MediaSwitchingController getMediaSwitchingController() {
        return this.mediaSwitchingController;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public int getMetricsCategory() {
        return 1657;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public OplusQsDialogSupply getQSDialogSupply() {
        return OplusQsDialogSupplyExportApi.INSTANCE;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public String getTag() {
        return TAG;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final boolean hasHeader() {
        return false;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final boolean onBackAction() {
        OplusPageManager oplusPageManager;
        OplusPageManager oplusPageManager2 = this.pagesManager;
        boolean z = (oplusPageManager2 != null ? oplusPageManager2.pageSize() : 0) > 1;
        if (z && (oplusPageManager = this.pagesManager) != null) {
            oplusPageManager.back();
        }
        return z;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final void onDismiss() {
        super.onDismiss();
        this.audioSharingInteractor.stopScan();
        this.mediaSwitchingController = null;
        this.dialogProvider = null;
        this.isMediaDetailToMediaOutputAnimating = false;
        OplusPageManager oplusPageManager = this.pagesManager;
        if (oplusPageManager != null) {
            QsStatisticUtil.collectMediaPanelActionClick(oplusPageManager.context(), "14");
            oplusPageManager.dismiss();
        }
        this.pagesManager = null;
        this.detailContainer = null;
        this.height = null;
    }

    @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
    public final void onStart() {
        onShow();
    }

    @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
    public final void onStop() {
        onDismiss();
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public Integer paddingBottom() {
        return 0;
    }

    public final void removePage(OplusMediaOutputPage oplusMediaOutputPage) {
        OplusPageManager oplusPageManager = this.pagesManager;
        if (oplusPageManager != null) {
            oplusPageManager.removePage(oplusMediaOutputPage, false);
        }
    }

    public final void setDialogProvider(OplusQSDetailDialogProvider oplusQSDetailDialogProvider) {
        this.dialogProvider = oplusQSDetailDialogProvider;
    }

    public final void setMediaDetailToMediaOutputAnimating(boolean z) {
        this.isMediaDetailToMediaOutputAnimating = z;
    }

    public final void setMediaSwitchingController(MediaSwitchingController mediaSwitchingController) {
        this.mediaSwitchingController = mediaSwitchingController;
    }

    public final void switchPage(OplusMediaOutputPage oplusMediaOutputPage) {
        OplusPageManager oplusPageManager = this.pagesManager;
        if (oplusPageManager != null) {
            oplusPageManager.switchPage(oplusMediaOutputPage);
        }
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
        return null;
    }
}
