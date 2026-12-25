package androidx.compose.ui.node;

import androidx.compose.ui.autofill.AndroidAutofill$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class LayoutNodeKt {
    private static final Density DefaultDensity = DensityKt.Density(1.0f, 1.0f);

    public static final void add(LayoutNode layoutNode, LayoutNode layoutNode2) {
        layoutNode.insertAt$ui(layoutNode.getChildren$ui().size(), layoutNode2);
    }

    public static final Owner requireOwner(LayoutNode layoutNode) {
        Owner owner$ui = layoutNode.getOwner$ui();
        if (owner$ui != null) {
            return owner$ui;
        }
        throw AndroidAutofill$$ExternalSyntheticOutline0.m("LayoutNode should be attached to an owner");
    }

    public static final <T> T withComposeStackTrace(LayoutNode layoutNode, Function0 function0) throws Throwable {
        try {
            return (T) function0.invoke();
        } catch (Throwable th) {
            layoutNode.rethrowWithComposeStackTrace(th);
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }
}
