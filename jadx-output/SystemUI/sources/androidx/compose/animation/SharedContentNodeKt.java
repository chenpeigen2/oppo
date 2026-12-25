package androidx.compose.animation;

import androidx.compose.ui.modifier.ModifierLocalKt;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SharedContentNodeKt {
    private static final ProvidableModifierLocal ModifierLocalSharedElementInternalState = ModifierLocalKt.modifierLocalOf(new Function0() { // from class: androidx.compose.animation.SharedContentNodeKt$ModifierLocalSharedElementInternalState$1
        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return null;
        }
    });

    public static final ProvidableModifierLocal getModifierLocalSharedElementInternalState() {
        return ModifierLocalSharedElementInternalState;
    }
}
