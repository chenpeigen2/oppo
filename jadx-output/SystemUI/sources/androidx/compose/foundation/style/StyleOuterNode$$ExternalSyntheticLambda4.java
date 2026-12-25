package androidx.compose.foundation.style;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class StyleOuterNode$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ StyleOuterNode f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StyleOuterNode styleOuterNode = this.f$0;
        ResolvedStyle resolvedStyleResolveAnimatedStyleFor$foundation = styleOuterNode.resolveAnimatedStyleFor$foundation(4, styleOuterNode._resolved);
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setAlpha(resolvedStyleResolveAnimatedStyleFor$foundation.getAlpha$foundation());
        reusableGraphicsLayerScope.setScaleX(resolvedStyleResolveAnimatedStyleFor$foundation.getScaleX$foundation());
        reusableGraphicsLayerScope.setScaleY(resolvedStyleResolveAnimatedStyleFor$foundation.getScaleY$foundation());
        reusableGraphicsLayerScope.setTranslationX(resolvedStyleResolveAnimatedStyleFor$foundation.getTranslationX$foundation());
        reusableGraphicsLayerScope.setTranslationY(resolvedStyleResolveAnimatedStyleFor$foundation.getTranslationY$foundation());
        reusableGraphicsLayerScope.setRotationX(resolvedStyleResolveAnimatedStyleFor$foundation.getRotationX$foundation());
        reusableGraphicsLayerScope.setRotationY(resolvedStyleResolveAnimatedStyleFor$foundation.getRotationY$foundation());
        reusableGraphicsLayerScope.setRotationZ(resolvedStyleResolveAnimatedStyleFor$foundation.getRotationZ$foundation());
        reusableGraphicsLayerScope.mo3077setTransformOrigin__ExYCQ(resolvedStyleResolveAnimatedStyleFor$foundation.m659getTransformOriginSzJe1aQ$foundation());
        reusableGraphicsLayerScope.setClip(resolvedStyleResolveAnimatedStyleFor$foundation.getClip$foundation());
        reusableGraphicsLayerScope.setShape(resolvedStyleResolveAnimatedStyleFor$foundation.getShape$foundation());
        return Unit.INSTANCE;
    }
}
