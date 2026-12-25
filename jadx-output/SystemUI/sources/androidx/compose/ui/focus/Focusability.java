package androidx.compose.ui.focus;

import androidx.compose.ui.input.InputMode;
import androidx.compose.ui.input.InputModeManager;
import androidx.compose.ui.input.InputModeManagerImpl;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Focusability {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAlways-LCbbffg, reason: not valid java name */
        public final int m2795getAlwaysLCbbffg() {
            return 1;
        }

        /* renamed from: getNever-LCbbffg, reason: not valid java name */
        public final int m2796getNeverLCbbffg() {
            return 2;
        }

        /* renamed from: getSystemDefined-LCbbffg, reason: not valid java name */
        public final int m2797getSystemDefinedLCbbffg() {
            return 0;
        }
    }

    /* renamed from: canFocus-impl$ui, reason: not valid java name */
    public static final boolean m2793canFocusimpl$ui(int i, CompositionLocalConsumerModifierNode compositionLocalConsumerModifierNode) {
        if (i == 1) {
            return true;
        }
        if (i == 0) {
            return !(((InputModeManagerImpl) ((InputModeManager) CompositionLocalConsumerModifierNodeKt.currentValueOf(compositionLocalConsumerModifierNode, CompositionLocalsKt.getLocalInputModeManager()))).mo3382getInputModeaOaMEAU() == InputMode.Companion.m3381getTouchaOaMEAU());
        }
        if (i == 2) {
            return false;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Unknown Focusability");
        return false;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m2794toStringimpl(int i) {
        if (i == 1) {
            return "Always";
        }
        if (i == 0) {
            return "SystemDefined";
        }
        if (i == 2) {
            return "Never";
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Unknown Focusability");
        return null;
    }
}
