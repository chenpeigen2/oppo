package com.android.personalcontext.ace.visualizer.connector;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class VisualizerServiceConnectorImpl$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ VisualizerServiceConnectorImpl f$1;
    public /* synthetic */ IRenderToken f$2;
    public /* synthetic */ IPublishedContextInsight f$3;
    public /* synthetic */ Function2 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        VisualizerServiceConnectorImpl visualizerServiceConnectorImpl = this.f$1;
        IRenderToken iRenderToken = this.f$2;
        IPublishedContextInsight iPublishedContextInsight = this.f$3;
        Function2 function2 = this.f$4;
        VisualizerServiceConnectorImpl$$ExternalSyntheticLambda5 visualizerServiceConnectorImpl$$ExternalSyntheticLambda5 = new VisualizerServiceConnectorImpl$$ExternalSyntheticLambda5(2);
        visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$1 = mutableState;
        visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$0 = visualizerServiceConnectorImpl;
        visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$2 = iRenderToken;
        visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$3 = iPublishedContextInsight;
        visualizerServiceConnectorImpl$$ExternalSyntheticLambda5.f$4 = function2;
        VarHandle.storeStoreFence();
        ((ComposeView) obj).setContent(ComposableLambdaKt.composableLambdaInstance(-858363401, true, visualizerServiceConnectorImpl$$ExternalSyntheticLambda5));
        return Unit.INSTANCE;
    }
}
