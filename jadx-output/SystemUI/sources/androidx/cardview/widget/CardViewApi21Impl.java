package androidx.cardview.widget;

import androidx.cardview.widget.CardView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CardViewApi21Impl {
    public static void setMaxElevation(CardView.AnonymousClass1 anonymousClass1, float f) {
        RoundRectDrawable roundRectDrawable = (RoundRectDrawable) anonymousClass1.getCardBackground();
        boolean useCompatPadding = anonymousClass1.getUseCompatPadding();
        boolean preventCornerOverlap = anonymousClass1.getPreventCornerOverlap();
        if (f != roundRectDrawable.mPadding || roundRectDrawable.mInsetForPadding != useCompatPadding || roundRectDrawable.mInsetForRadius != preventCornerOverlap) {
            roundRectDrawable.mPadding = f;
            roundRectDrawable.mInsetForPadding = useCompatPadding;
            roundRectDrawable.mInsetForRadius = preventCornerOverlap;
            roundRectDrawable.updateBounds(null);
            roundRectDrawable.invalidateSelf();
        }
        updatePadding(anonymousClass1);
    }

    public static void updatePadding(CardView.AnonymousClass1 anonymousClass1) {
        float f;
        float f2;
        if (!anonymousClass1.getUseCompatPadding()) {
            anonymousClass1.setShadowPadding(0, 0, 0, 0);
            return;
        }
        float padding = ((RoundRectDrawable) anonymousClass1.getCardBackground()).getPadding();
        float radius = ((RoundRectDrawable) anonymousClass1.getCardBackground()).getRadius();
        if (anonymousClass1.getPreventCornerOverlap()) {
            f = (float) (((1.0d - RoundRectDrawableWithShadow.COS_45) * radius) + padding);
        } else {
            int i = RoundRectDrawableWithShadow.$r8$clinit;
            f = padding;
        }
        int iCeil = (int) Math.ceil(f);
        if (anonymousClass1.getPreventCornerOverlap()) {
            f2 = (float) (((1.0d - RoundRectDrawableWithShadow.COS_45) * radius) + (padding * 1.5f));
        } else {
            f2 = padding * 1.5f;
        }
        int iCeil2 = (int) Math.ceil(f2);
        anonymousClass1.setShadowPadding(iCeil, iCeil2, iCeil, iCeil2);
    }
}
