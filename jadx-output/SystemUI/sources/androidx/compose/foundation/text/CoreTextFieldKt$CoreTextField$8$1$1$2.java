package androidx.compose.foundation.text;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.platform.LazyWindowInfo;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CoreTextFieldKt$CoreTextField$8$1$1$2 implements MeasurePolicy {
    public /* synthetic */ BringIntoViewRequester $bringIntoViewRequester;
    public /* synthetic */ CoroutineScope $coroutineScope;
    public /* synthetic */ Density $density;
    public /* synthetic */ TextFieldSelectionManager $manager;
    public /* synthetic */ int $maxLines;
    public /* synthetic */ OffsetMapping $offsetMapping;
    public /* synthetic */ Function1 $onTextLayout;
    public /* synthetic */ LegacyTextFieldState $state;
    public /* synthetic */ TextFieldValue $value;
    public /* synthetic */ WindowInfo $windowInfo;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        LegacyTextFieldState legacyTextFieldState = this.$state;
        legacyTextFieldState.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
        return legacyTextFieldState.getTextDelegate().getMaxIntrinsicWidth();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List list, long j) {
        TextLayoutInput layoutInput;
        TextFieldSelectionManager textFieldSelectionManager = this.$manager;
        Snapshot.Companion companion = Snapshot.Companion;
        LegacyTextFieldState legacyTextFieldState = this.$state;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
            TextLayoutResult value = layoutResult != null ? layoutResult.getValue() : null;
            Triple<Integer, Integer, TextLayoutResult> tripleM770layout_EkL_Y$foundation = TextFieldDelegate.Companion.m770layout_EkL_Y$foundation(legacyTextFieldState.getTextDelegate(), j, measureScope.getLayoutDirection(), value);
            int iIntValue = ((Number) tripleM770layout_EkL_Y$foundation.component1()).intValue();
            int iIntValue2 = ((Number) tripleM770layout_EkL_Y$foundation.component2()).intValue();
            TextLayoutResult textLayoutResult = (TextLayoutResult) tripleM770layout_EkL_Y$foundation.component3();
            if (!Intrinsics.areEqual(value, textLayoutResult)) {
                legacyTextFieldState.setLayoutResult(new TextLayoutResultProxy(textLayoutResult, null, layoutResult != null ? layoutResult.getDecorationBoxCoordinates() : null));
                if (textFieldSelectionManager.getEnabled() && textFieldSelectionManager.getEditable() && ((LazyWindowInfo) this.$windowInfo).isWindowFocused() && TextRange.m4215getCollapsedimpl(legacyTextFieldState.m745getSelectionPreviewHighlightRanged9O1mEE()) && TextRange.m4215getCollapsedimpl(legacyTextFieldState.m742getDeletionPreviewHighlightRanged9O1mEE()) && legacyTextFieldState.getHasFocus()) {
                    if (!Intrinsics.areEqual((value == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText(), textLayoutResult.getLayoutInput().getText())) {
                        BuildersKt.launch$default(this.$coroutineScope, null, null, new CoreTextFieldKt$CoreTextField$8$1$1$2$measure$1(textFieldSelectionManager, this.$bringIntoViewRequester, null), 3);
                    }
                }
                this.$onTextLayout.invoke(textLayoutResult);
                CoreTextFieldKt.notifyFocusedRect(legacyTextFieldState, this.$value, this.$offsetMapping);
            }
            legacyTextFieldState.m747setMinHeightForSingleLineField0680j_4(this.$density.mo236toDpu2uoSUM(this.$maxLines == 1 ? TextDelegateKt.ceilToIntPx(textLayoutResult.getLineBottom(0)) : 0));
            return measureScope.layout(iIntValue, iIntValue2, MapsKt__MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(Math.round(textLayoutResult.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(Math.round(textLayoutResult.getLastBaseline())))), new CoreTextFieldKt$$ExternalSyntheticLambda1(1));
        } finally {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }
}
