package com.coui.appcompat.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.PreferenceViewHolder;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.R;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.preference.COUIPreference;
import com.support.card.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUICardInstructionPreference extends COUIPreference {
    public static final Companion Companion = new Companion();
    public int cardType;
    public int lastPagerItem;
    private BaseCardInstructionAdapter pageAdapter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnItemSelectedListener {
    }

    public COUICardInstructionPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.cardType = 1;
        setLayoutResource(R.layout.coui_component_card_instruction_preference);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardInstructionPreference, i, i2);
        setCardType(typedArrayObtainStyledAttributes.getInteger(0, 1));
        typedArrayObtainStyledAttributes.recycle();
        this.pageAdapter = getPageAdapter(this.cardType);
    }

    public static BaseCardInstructionAdapter getPageAdapter(int i) {
        if (i != 1 && i == 2) {
            return new CardInstructionSelectorAdapter(new ArrayList());
        }
        return new CardInstructionDescriptionAdapter();
    }

    public final int getCardType() {
        return this.cardType;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.itemView.setForceDarkAllowed(false);
        ViewPager2 viewPager2 = (ViewPager2) preferenceViewHolder.findViewById(R.id.pager);
        COUIPageIndicator cOUIPageIndicator = (COUIPageIndicator) preferenceViewHolder.findViewById(R.id.indicator);
        cOUIPageIndicator.setVisibility(this.pageAdapter.getItemCount() > 1 ? 0 : 8);
        if (this.pageAdapter.getItemCount() > 0) {
            viewPager2.setAdapter(this.pageAdapter);
            viewPager2.setCurrentItem(this.lastPagerItem);
            viewPager2.setOffscreenPageLimit(this.pageAdapter.getItemCount());
            cOUIPageIndicator.setDotsCount(this.pageAdapter.getItemCount());
            COUICardInstructionPreference$setPagerCallback$1 cOUICardInstructionPreference$setPagerCallback$1 = new COUICardInstructionPreference$setPagerCallback$1();
            cOUICardInstructionPreference$setPagerCallback$1.$indicator = cOUIPageIndicator;
            cOUICardInstructionPreference$setPagerCallback$1.this$0 = this;
            VarHandle.storeStoreFence();
            viewPager2.registerOnPageChangeCallback(cOUICardInstructionPreference$setPagerCallback$1);
        }
    }

    public final void setCardType(int i) {
        this.cardType = i;
        this.pageAdapter = getPageAdapter(i);
        notifyChanged();
    }

    public final void setDisplayInfos(List<? extends BaseDisplayInfo> list) {
        this.pageAdapter.updateDisplayInfos(list);
        notifyChanged();
    }

    public final void setOnItemSelected(OnItemSelectedListener onItemSelectedListener) {
        BaseCardInstructionAdapter baseCardInstructionAdapter = this.pageAdapter;
        CardInstructionSelectorAdapter cardInstructionSelectorAdapter = baseCardInstructionAdapter instanceof CardInstructionSelectorAdapter ? (CardInstructionSelectorAdapter) baseCardInstructionAdapter : null;
        if (cardInstructionSelectorAdapter != null) {
            cardInstructionSelectorAdapter.setOnSelectedCardChangedListener(onItemSelectedListener);
        }
        notifyChanged();
    }

    public final void setSelectedIndex(int i) {
        BaseCardInstructionAdapter baseCardInstructionAdapter = this.pageAdapter;
        CardInstructionSelectorAdapter cardInstructionSelectorAdapter = baseCardInstructionAdapter instanceof CardInstructionSelectorAdapter ? (CardInstructionSelectorAdapter) baseCardInstructionAdapter : null;
        if (cardInstructionSelectorAdapter != null) {
            cardInstructionSelectorAdapter.setSelectedIndex(i);
        }
        notifyChanged();
    }

    public COUICardInstructionPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public COUICardInstructionPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ COUICardInstructionPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.preferenceStyle : i, 0);
    }

    public COUICardInstructionPreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
