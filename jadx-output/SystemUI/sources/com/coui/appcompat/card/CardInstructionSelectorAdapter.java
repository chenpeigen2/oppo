package com.coui.appcompat.card;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.card.BaseCardInstructionAdapter;
import com.coui.appcompat.card.COUICardInstructionPreference;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.anim.EffectiveAnimationView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CardInstructionSelectorAdapter extends BaseCardInstructionAdapter {
    public int lastSelectedIndex;
    private COUICardInstructionPreference.OnItemSelectedListener onSelectedCardChangedListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Selector {
        private final EffectiveAnimationView animView;
        private final RadioButton radio;
        private final View rootView;
        private final TextView title;

        public Selector(Context context) {
            View viewInflate = View.inflate(context, R.layout.coui_component_card_instruction_selector, null);
            this.rootView = viewInflate;
            this.animView = (EffectiveAnimationView) viewInflate.findViewById(R.id.anim_view);
            this.title = (TextView) viewInflate.findViewById(R.id.title);
            this.radio = (RadioButton) viewInflate.findViewById(R.id.radio);
        }

        public final EffectiveAnimationView getAnimView() {
            return this.animView;
        }

        public final RadioButton getRadio() {
            return this.radio;
        }

        public final View getRootView() {
            return this.rootView;
        }

        public final TextView getTitle() {
            return this.title;
        }

        public final void setAnimViewSize(int i, int i2) {
            if (i <= 0 || i2 <= 0) {
                return;
            }
            EffectiveAnimationView effectiveAnimationView = this.animView;
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) effectiveAnimationView.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).height = i2;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = i;
            effectiveAnimationView.setLayoutParams(layoutParams);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SelectorHolder extends BaseCardInstructionAdapter.BaseHolder {
        private final LinearLayout selectorContainer;
        private final List<Selector> selectorGroup;

        public static void $r8$lambda$zNna6LlLGQguqbXeMGGiclCQ4_I(SelectorHolder selectorHolder, Selector selector, CardInstructionSelectorAdapter cardInstructionSelectorAdapter) {
            int iIndexOf = selectorHolder.selectorGroup.indexOf(selector);
            if (iIndexOf != cardInstructionSelectorAdapter.lastSelectedIndex) {
                cardInstructionSelectorAdapter.lastSelectedIndex = iIndexOf;
                cardInstructionSelectorAdapter.getOnSelectedCardChangedListener();
            }
            selectorHolder.setSelectedChoiceIndex(iIndexOf);
        }

        public SelectorHolder(View view, BaseCardInstructionAdapter baseCardInstructionAdapter) {
            super(view, baseCardInstructionAdapter);
            this.selectorGroup = new ArrayList();
            this.selectorContainer = (LinearLayout) view.findViewById(R.id.container);
        }

        @Override // com.coui.appcompat.card.BaseCardInstructionAdapter.BaseHolder
        public void bind(BaseDisplayInfo baseDisplayInfo) {
            this.selectorGroup.clear();
            this.selectorContainer.removeAllViews();
            int i = 0;
            if (baseDisplayInfo instanceof AnimDisplayInfo) {
                AnimDisplayInfo animDisplayInfo = (AnimDisplayInfo) baseDisplayInfo;
                if (!animDisplayInfo.getAnimAssets().isEmpty() && !animDisplayInfo.getAnimResources().isEmpty()) {
                    Path$$ExternalSyntheticBUOutline0.m("imageAssets and imageResources cannot be used at the same time. Please use only one at once.");
                    return;
                }
                if (animDisplayInfo.getAnimResources().size() + animDisplayInfo.getAnimAssets().size() != animDisplayInfo.getChoices().size()) {
                    Path$$ExternalSyntheticBUOutline0.m("the anim count must equal to the choice count");
                    return;
                }
                Iterator<Integer> it = animDisplayInfo.getAnimResources().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    Selector selector = new Selector(this.itemView.getContext());
                    BaseCardInstructionAdapter.Companion.updateContentAndVisibility(selector.getTitle(), animDisplayInfo.getChoices().get(i2));
                    selector.getAnimView().setAnimation(iIntValue);
                    selector.setAnimViewSize(animDisplayInfo.getAnimWidth(), animDisplayInfo.getAnimHeight());
                    this.selectorContainer.addView(selector.getRootView());
                    this.selectorGroup.add(selector);
                    i2++;
                }
                for (String str : animDisplayInfo.getAnimAssets()) {
                    Selector selector2 = new Selector(this.itemView.getContext());
                    BaseCardInstructionAdapter.Companion.updateContentAndVisibility(selector2.getTitle(), animDisplayInfo.getChoices().get(i));
                    selector2.getAnimView().setAnimation(str);
                    selector2.setAnimViewSize(animDisplayInfo.getAnimWidth(), animDisplayInfo.getAnimHeight());
                    this.selectorContainer.addView(selector2.getRootView());
                    this.selectorGroup.add(selector2);
                    i++;
                }
            } else if (baseDisplayInfo instanceof ImageDisplayInfo) {
                ImageDisplayInfo imageDisplayInfo = (ImageDisplayInfo) baseDisplayInfo;
                if (imageDisplayInfo.getImageResources().length != imageDisplayInfo.getChoices().size()) {
                    Path$$ExternalSyntheticBUOutline0.m("the image count must equal to the choice count");
                    return;
                }
                Integer[] imageResources = imageDisplayInfo.getImageResources();
                int length = imageResources.length;
                while (i < length) {
                    int iIntValue2 = imageResources[i].intValue();
                    Selector selector3 = new Selector(this.itemView.getContext());
                    BaseCardInstructionAdapter.Companion.updateContentAndVisibility(selector3.getTitle(), imageDisplayInfo.getChoices().get(i));
                    selector3.getAnimView().setImageResource(iIntValue2);
                    selector3.setAnimViewSize(imageDisplayInfo.getAnimWidth(), imageDisplayInfo.getAnimHeight());
                    this.selectorContainer.addView(selector3.getRootView());
                    this.selectorGroup.add(selector3);
                    i++;
                }
            }
            for (Selector selector4 : this.selectorGroup) {
                View rootView = selector4.getRootView();
                CardInstructionSelectorAdapter$SelectorHolder$$ExternalSyntheticLambda0 cardInstructionSelectorAdapter$SelectorHolder$$ExternalSyntheticLambda0 = new CardInstructionSelectorAdapter$SelectorHolder$$ExternalSyntheticLambda0();
                cardInstructionSelectorAdapter$SelectorHolder$$ExternalSyntheticLambda0.f$0 = this;
                cardInstructionSelectorAdapter$SelectorHolder$$ExternalSyntheticLambda0.f$1 = selector4;
                cardInstructionSelectorAdapter$SelectorHolder$$ExternalSyntheticLambda0.f$2 = CardInstructionSelectorAdapter.this;
                VarHandle.storeStoreFence();
                rootView.setOnClickListener(cardInstructionSelectorAdapter$SelectorHolder$$ExternalSyntheticLambda0);
            }
            setSelectedChoiceIndex(baseDisplayInfo.getSelectedIndex());
        }

        @SuppressLint({"PrivateResource"})
        public final void setSelectedChoiceIndex(int i) {
            if (i < 0 || i >= this.selectorGroup.size()) {
                return;
            }
            Selector selector = this.selectorGroup.get(i);
            selector.getRadio().setChecked(true);
            selector.getTitle().setTextAppearance(R.style.couiTextAppearanceButton);
            selector.getTitle().setTextColor(COUIContextUtil.getAttrColor(this.itemView.getContext(), R.attr.couiColorPrimary));
            List<Selector> list = this.selectorGroup;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual((Selector) obj, selector)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                Selector selector2 = (Selector) obj2;
                selector2.getRadio().setChecked(false);
                selector2.getTitle().setTextAppearance(R.style.couiTextAppearanceBody);
                selector2.getTitle().setTextColor(COUIContextUtil.getAttrColor(this.itemView.getContext(), R.attr.couiColorSecondNeutral));
            }
        }
    }

    public CardInstructionSelectorAdapter(List<BaseDisplayInfo> list) {
        super(list);
        this.lastSelectedIndex = -1;
    }

    public final COUICardInstructionPreference.OnItemSelectedListener getOnSelectedCardChangedListener() {
        return null;
    }

    @Override // com.coui.appcompat.card.BaseCardInstructionAdapter
    public void onBindViewHolder(SelectorHolder selectorHolder, int i) {
        super.onBindViewHolder((BaseCardInstructionAdapter.BaseHolder) selectorHolder, i);
        selectorHolder.setSelectedChoiceIndex(this.lastSelectedIndex);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SelectorHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new SelectorHolder(OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.coui_component_card_instruction_selector_page, viewGroup, false), this);
    }

    public final void setOnSelectedCardChangedListener(COUICardInstructionPreference.OnItemSelectedListener onItemSelectedListener) {
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setSelectedIndex(int i) {
        this.lastSelectedIndex = i;
        notifyDataSetChanged();
    }
}
