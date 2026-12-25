package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.Role;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: androidx.compose.foundation.ClickableKt$combinedClickable-auXiCPI$$inlined$clickableWithIndicationIfNeeded$1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class ClickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1 implements Function3 {
    public /* synthetic */ boolean $enabled$inlined;
    public /* synthetic */ boolean $hapticFeedbackEnabled$inlined;
    public /* synthetic */ Indication $indication;
    public /* synthetic */ Function0 $onClick$inlined;
    public /* synthetic */ String $onClickLabel$inlined;
    public /* synthetic */ Function0 $onDoubleClick$inlined;
    public /* synthetic */ Function0 $onLongClick$inlined;
    public /* synthetic */ String $onLongClickLabel$inlined;
    public /* synthetic */ Role $role$inlined;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Composer composer = (Composer) obj2;
        int iIntValue = ((Number) obj3).intValue();
        composer.startReplaceGroup(-1525724089);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1525724089, iIntValue, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:633)");
        }
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
        Modifier modifierIndication = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, this.$indication);
        boolean z = this.$enabled$inlined;
        String str = this.$onClickLabel$inlined;
        Modifier modifierThen = modifierIndication.then(new CombinedClickableElement(null, mutableInteractionSource, this.$role$inlined, str, this.$onLongClickLabel$inlined, this.$onClick$inlined, this.$onLongClick$inlined, this.$onDoubleClick$inlined, false, z, this.$hapticFeedbackEnabled$inlined));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierThen;
    }
}
