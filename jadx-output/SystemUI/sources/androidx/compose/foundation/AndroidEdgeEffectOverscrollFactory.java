package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Density;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidEdgeEffectOverscrollFactory implements OverscrollFactory {
    private final Context context;
    private final Density density;
    public final long glowColor;
    private final PaddingValues glowDrawPadding;

    public AndroidEdgeEffectOverscrollFactory(Context context, Density density, long j, PaddingValues paddingValues) {
        this.context = context;
        this.density = density;
        this.glowColor = j;
        this.glowDrawPadding = paddingValues;
    }

    @Override // androidx.compose.foundation.OverscrollFactory
    public OverscrollEffect createOverscrollEffect() {
        return new AndroidEdgeEffectOverscrollEffect(this.context, this.density, this.glowColor);
    }

    @Override // androidx.compose.foundation.OverscrollFactory
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AndroidEdgeEffectOverscrollFactory.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AndroidEdgeEffectOverscrollFactory androidEdgeEffectOverscrollFactory = (AndroidEdgeEffectOverscrollFactory) obj;
        if (!Intrinsics.areEqual(this.context, androidEdgeEffectOverscrollFactory.context) || !Intrinsics.areEqual(this.density, androidEdgeEffectOverscrollFactory.density)) {
            return false;
        }
        long j = androidEdgeEffectOverscrollFactory.glowColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.glowColor, j) && Intrinsics.areEqual(this.glowDrawPadding, androidEdgeEffectOverscrollFactory.glowDrawPadding);
    }

    public final int hashCode() {
        int iHashCode = (this.density.hashCode() + (this.context.hashCode() * 31)) * 31;
        Color.Companion companion = Color.Companion;
        return this.glowDrawPadding.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, this.glowColor);
    }
}
