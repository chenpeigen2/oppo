package androidx.compose.ui.node;

import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ComposeUiNode {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Function0 Constructor = LayoutNode.Companion.getConstructor$ui();
        private static final Function0 VirtualConstructor = new Function0() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$VirtualConstructor$1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new LayoutNode(2);
            }
        };
        private static final Function2 SetModifier = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((LayoutNode) ((ComposeUiNode) obj)).setModifier((Modifier) obj2);
                return Unit.INSTANCE;
            }
        };
        private static final Function2 SetDensity = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetDensity$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((LayoutNode) ((ComposeUiNode) obj)).setDensity((Density) obj2);
                return Unit.INSTANCE;
            }
        };
        private static final Function2 SetResolvedCompositionLocals = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetResolvedCompositionLocals$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((LayoutNode) ((ComposeUiNode) obj)).setCompositionLocalMap((CompositionLocalMap) obj2);
                return Unit.INSTANCE;
            }
        };
        private static final Function2 SetMeasurePolicy = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetMeasurePolicy$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((LayoutNode) ((ComposeUiNode) obj)).setMeasurePolicy((MeasurePolicy) obj2);
                return Unit.INSTANCE;
            }
        };
        private static final Function2 SetLayoutDirection = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetLayoutDirection$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((LayoutNode) ((ComposeUiNode) obj)).setLayoutDirection((LayoutDirection) obj2);
                return Unit.INSTANCE;
            }
        };
        private static final Function2 SetViewConfiguration = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetViewConfiguration$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((LayoutNode) ((ComposeUiNode) obj)).setViewConfiguration((ViewConfiguration) obj2);
                return Unit.INSTANCE;
            }
        };
        private static final Function2 SetCompositeKeyHash = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetCompositeKeyHash$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((LayoutNode) ((ComposeUiNode) obj)).setCompositeKeyHash(((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        };
        private static final Function1 ApplyOnDeactivatedNodeAssertion = new Function1() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$ApplyOnDeactivatedNodeAssertion$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ComposeUiNode composeUiNode = (ComposeUiNode) obj;
                LayoutNode layoutNode = composeUiNode instanceof LayoutNode ? (LayoutNode) composeUiNode : null;
                if (layoutNode != null && layoutNode.isDeactivated) {
                    InlineClassHelperKt.throwIllegalStateException("Apply is called on deactivated node " + composeUiNode);
                }
                return Unit.INSTANCE;
            }
        };

        public final Function1 getApplyOnDeactivatedNodeAssertion() {
            return ApplyOnDeactivatedNodeAssertion;
        }

        public final Function0 getConstructor() {
            return Constructor;
        }

        public final Function2 getSetCompositeKeyHash() {
            return SetCompositeKeyHash;
        }

        public final Function2 getSetDensity() {
            return SetDensity;
        }

        public final Function2 getSetLayoutDirection() {
            return SetLayoutDirection;
        }

        public final Function2 getSetMeasurePolicy() {
            return SetMeasurePolicy;
        }

        public final Function2 getSetModifier() {
            return SetModifier;
        }

        public final Function2 getSetResolvedCompositionLocals() {
            return SetResolvedCompositionLocals;
        }

        public final Function2 getSetViewConfiguration() {
            return SetViewConfiguration;
        }

        public final Function0 getVirtualConstructor() {
            return VirtualConstructor;
        }
    }

    int getCompositeKeyHash();

    CompositionLocalMap getCompositionLocalMap();

    Density getDensity();

    LayoutDirection getLayoutDirection();

    MeasurePolicy getMeasurePolicy();

    Modifier getModifier();

    ViewConfiguration getViewConfiguration();

    void setCompositeKeyHash(int i);

    void setCompositionLocalMap(CompositionLocalMap compositionLocalMap);

    void setDensity(Density density);

    void setLayoutDirection(LayoutDirection layoutDirection);

    void setMeasurePolicy(MeasurePolicy measurePolicy);

    void setModifier(Modifier modifier);

    void setViewConfiguration(ViewConfiguration viewConfiguration);
}
