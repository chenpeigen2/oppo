package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.util.ItemStyler;
import com.google.android.setupdesign.util.LayoutStyler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class LottieIllustrationItem extends Item {
    public final int animationId;
    private AnimationViewListener animationViewListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AnimationViewListener {
    }

    public LottieIllustrationItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudIllustrationItem);
        this.animationId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getAnimationId() {
        return this.animationId;
    }

    @Override // com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_lottie_illustration_item;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public final boolean isEnabled() {
        return false;
    }

    @Override // com.google.android.setupdesign.items.IItem
    public final boolean isGroupDivider() {
        return true;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public void onBindView(View view) {
        if (view != null) {
            view.setContentDescription(getContentDescription());
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.sud_item_lottie_illustration);
            int i = this.animationId;
            if (i != 0) {
                lottieAnimationView.setAnimation(i);
            }
            lottieAnimationView.playAnimation();
            if (!PartnerConfigHelper.isGlifExpressiveEnabled(view.getContext())) {
                LayoutStyler.applyPartnerCustomizationLayoutPaddingStyle(view);
            }
            ItemStyler.applyPartnerCustomizationItemViewLayoutStyle(view);
        }
    }
}
