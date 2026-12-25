package androidx.compose.animation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.ContentScale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SkipToLookaheadSizeNodeKt {
    private static final Function0 DefaultEnabled = new Function0() { // from class: androidx.compose.animation.SkipToLookaheadSizeNodeKt$DefaultEnabled$1
        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.TRUE;
        }
    };

    public static final Modifier createContentScaleModifier(Modifier modifier, ScaleToBoundsImpl scaleToBoundsImpl, final Function0 function0) {
        return modifier.then(Intrinsics.areEqual(scaleToBoundsImpl.getContentScale(), ContentScale.Companion.getCrop()) ? GraphicsLayerModifierKt.graphicsLayer(Modifier.Companion, new Function1() { // from class: androidx.compose.animation.SkipToLookaheadSizeNodeKt.createContentScaleModifier.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setClip(((Boolean) function0.invoke()).booleanValue());
                return Unit.INSTANCE;
            }
        }) : Modifier.Companion).then(new SkipToLookaheadSizeElement(scaleToBoundsImpl, function0));
    }
}
