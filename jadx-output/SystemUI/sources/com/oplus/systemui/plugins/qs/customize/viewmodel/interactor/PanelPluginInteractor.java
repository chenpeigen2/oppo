package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.IQSPanelPluginScanner;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QsPanelPlugin;
import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.addtile.AddTileCalculator;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PanelPluginInteractor {
    private final ContextInstance contextInstance;
    private final StateFlow dataFlow;
    private final OplusSeparateQSPlugin.IStub proxy;
    private final Lazy qsPanelPluginScanner$delegate;
    private final Flow selectableDataFlow;
    private final SepStaticTileConfigRepository staticTileConfigRepo;
    public static final Companion Companion = new Companion();
    private static final SpanSize BIGGER_DEVICE = SpanCache.INSTANCE.spanSize(4, 1);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PanelPluginInteractor(ContextInstance contextInstance, OplusSeparateQSPlugin.IStub iStub, SepStaticTileConfigRepository sepStaticTileConfigRepository) {
        this.contextInstance = contextInstance;
        this.proxy = iStub;
        this.staticTileConfigRepo = sepStaticTileConfigRepository;
        PanelPluginInteractor$$ExternalSyntheticLambda0 panelPluginInteractor$$ExternalSyntheticLambda0 = new PanelPluginInteractor$$ExternalSyntheticLambda0();
        panelPluginInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.qsPanelPluginScanner$delegate = LazyKt__LazyJVMKt.lazy(panelPluginInteractor$$ExternalSyntheticLambda0);
        StateFlow dataFlow = getQsPanelPluginScanner().getDataFlow();
        this.dataFlow = dataFlow;
        PanelPluginInteractor$special$$inlined$map$1 panelPluginInteractor$special$$inlined$map$1 = new PanelPluginInteractor$special$$inlined$map$1();
        panelPluginInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = dataFlow;
        panelPluginInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.selectableDataFlow = panelPluginInteractor$special$$inlined$map$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$getDefaultSize(com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor r4, java.lang.String r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor$getDefaultSize$1
            if (r0 == 0) goto L16
            r0 = r6
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor$getDefaultSize$1 r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor$getDefaultSize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor$getDefaultSize$1 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor$getDefaultSize$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L30:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository r4 = r4.staticTileConfigRepo
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = r4.getTileConfig(r5, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig r6 = (com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig) r6
            com.oplusos.systemui.common.model.SpanSize r4 = r6.getDefaultSize()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor.access$getDefaultSize(com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final CharSequence access$getLabelString(PanelPluginInteractor panelPluginInteractor, String str, QsPanelPlugin qsPanelPlugin) throws Resources.NotFoundException {
        if (qsPanelPlugin.getLabel().length() != 0 || !Intrinsics.areEqual(str, "innerFake_device")) {
            return qsPanelPlugin.getLabel();
        }
        String string = panelPluginInteractor.contextInstance.getSysUiContext().getResources().getString(R.string.oplus_qs_sep_device);
        string.getClass();
        return string;
    }

    public static final Drawable access$getPreviewDrawable(PanelPluginInteractor panelPluginInteractor, QsPanelPlugin qsPanelPlugin, SpanSize spanSize) {
        Drawable previewDrawable = qsPanelPlugin.getPreviewDrawable(new SpanSizeInPlugin(spanSize.getColSpan(), spanSize.getRowSpan()));
        return previewDrawable == null ? AddTileCalculator.INSTANCE.getDevicePreviewDrawable(panelPluginInteractor.contextInstance.getSysUiContext()) : previewDrawable;
    }

    private final IQSPanelPluginScanner getQsPanelPluginScanner() {
        return (IQSPanelPluginScanner) this.qsPanelPluginScanner$delegate.getValue();
    }

    public final StateFlow getDataFlow() {
        return this.dataFlow;
    }

    public final Flow getSelectableDataFlow() {
        return this.selectableDataFlow;
    }
}
