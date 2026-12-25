package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.panels.shared.model.SizedTileImpl;
import com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function7;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda11 implements Function7 {
    public /* synthetic */ List f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ InfiniteGridLayout f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ TextFeedbackContentViewModel f$5;
    public /* synthetic */ State f$6;
    public /* synthetic */ CoroutineScope f$7;
    public /* synthetic */ Function0 f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function7
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        int i;
        List list = this.f$0;
        ContentScope contentScope = this.f$1;
        InfiniteGridLayout infiniteGridLayout = this.f$2;
        List list2 = this.f$3;
        int i2 = this.f$4;
        TextFeedbackContentViewModel textFeedbackContentViewModel = this.f$5;
        State state = this.f$6;
        CoroutineScope coroutineScope = this.f$7;
        Function0 function0 = this.f$8;
        boolean z = this.f$9;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
        Composer composer = (Composer) obj6;
        int iIntValue3 = ((Integer) obj7).intValue();
        if ((iIntValue3 & 48) == 0) {
            i = iIntValue3 | (composer.changed(iIntValue) ? 32 : 16);
        } else {
            i = iIntValue3;
        }
        if ((iIntValue3 & 384) == 0) {
            i |= composer.changed(iIntValue2) ? 256 : 128;
        }
        if ((iIntValue3 & 3072) == 0) {
            i |= composer.changed(zBooleanValue) ? 2048 : 1024;
        }
        if ((iIntValue3 & 24576) == 0) {
            i |= composer.changed(zBooleanValue2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        int i3 = i;
        if (composer.shouldExecute((74897 & i3) != 74896, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-408812951, i3, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout.TileGrid.<anonymous> (InfiniteGridLayout.kt:110)");
            }
            SizedTileImpl sizedTileImpl = (SizedTileImpl) list.get(iIntValue);
            ElementKey elementKey = QuickSettings$Elements.INSTANCE.toElementKey(((TileViewModel) sizedTileImpl.getTile()).getSpec());
            Modifier.Companion companion = Modifier.Companion;
            InfiniteGridLayout$$ExternalSyntheticLambda13 infiniteGridLayout$$ExternalSyntheticLambda13 = new InfiniteGridLayout$$ExternalSyntheticLambda13();
            infiniteGridLayout$$ExternalSyntheticLambda13.f$0 = sizedTileImpl;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$1 = infiniteGridLayout;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$2 = list2;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$3 = iIntValue;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$4 = iIntValue2;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$5 = i2;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$6 = zBooleanValue;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$7 = zBooleanValue2;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$8 = textFeedbackContentViewModel;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$9 = contentScope;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$10 = state;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$11 = coroutineScope;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$12 = function0;
            infiniteGridLayout$$ExternalSyntheticLambda13.f$13 = z;
            VarHandle.storeStoreFence();
            contentScope.Element(elementKey, companion, ComposableLambdaKt.rememberComposableLambda(-81839, true, infiniteGridLayout$$ExternalSyntheticLambda13, composer, 54), composer, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
