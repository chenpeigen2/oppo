package com.coui.appcompat.card;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.card.BaseCardInstructionAdapter;
import com.oplus.anim.EffectiveAnimationView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CardInstructionDescriptionAdapter extends BaseCardInstructionAdapter {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final LinearLayout.LayoutParams access$getAnimViewLayoutParam(Companion companion, ViewGroup.LayoutParams layoutParams, int i, int i2) {
            companion.getClass();
            LinearLayout.LayoutParams layoutParams2 = (layoutParams == null || !(layoutParams instanceof LinearLayout.LayoutParams)) ? new LinearLayout.LayoutParams(-2, -2) : (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 1;
            if (i > 0 && i2 > 0) {
                layoutParams2.height = i2;
                layoutParams2.width = i;
            }
            return layoutParams2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DescriptionHolder extends BaseCardInstructionAdapter.BaseHolder {
        private final LinearLayout animContainer;
        private final COUIMutableSizeScrollView scrollViewContainer;
        private final TextView summary;
        private final LinearLayout summaryContainer;
        private final TextView title;

        public DescriptionHolder(CardInstructionDescriptionAdapter cardInstructionDescriptionAdapter, View view, BaseCardInstructionAdapter baseCardInstructionAdapter) {
            super(view, baseCardInstructionAdapter);
            this.animContainer = (LinearLayout) view.findViewById(R.id.anim_container);
            this.title = (TextView) view.findViewById(R.id.title);
            this.summary = (TextView) view.findViewById(R.id.summary);
            this.summaryContainer = (LinearLayout) view.findViewById(R.id.summary_container);
            this.scrollViewContainer = (COUIMutableSizeScrollView) view.findViewById(R.id.content_container);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
        @Override // com.coui.appcompat.card.BaseCardInstructionAdapter.BaseHolder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void bind(com.coui.appcompat.card.BaseDisplayInfo r10) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 482
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.card.CardInstructionDescriptionAdapter.DescriptionHolder.bind(com.coui.appcompat.card.BaseDisplayInfo):void");
        }
    }

    public CardInstructionDescriptionAdapter() {
        this(new ArrayList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DescriptionHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new DescriptionHolder(this, OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.coui_component_card_instruction_description_page, viewGroup, false), this);
    }

    public CardInstructionDescriptionAdapter(List<BaseDisplayInfo> list) {
        super(list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimViewGroup {
        public final TextView animTitle;
        public final EffectiveAnimationView animView;
        private final LinearLayout rootView;

        public AnimViewGroup(Context context) {
            LinearLayout linearLayout = (LinearLayout) View.inflate(context, R.layout.coui_component_card_instruction_anim, null);
            this.rootView = linearLayout;
            this.animView = (EffectiveAnimationView) linearLayout.findViewById(R.id.anim_view);
            this.animTitle = (TextView) linearLayout.findViewById(R.id.anim_title);
        }

        public final void bind(AnimDisplayInfo animDisplayInfo, int i) {
            int size = animDisplayInfo.getAnimTitles().size();
            TextView textView = this.animTitle;
            if (size > 0) {
                textView.setText(animDisplayInfo.getAnimTitles().get(i));
            } else {
                textView.getClass();
                textView.setVisibility(8);
            }
            int size2 = animDisplayInfo.getAnimResources().size();
            EffectiveAnimationView effectiveAnimationView = this.animView;
            if (size2 > 0) {
                effectiveAnimationView.setAnimation(animDisplayInfo.getAnimResources().get(i).intValue());
                effectiveAnimationView.setLayoutParams(Companion.access$getAnimViewLayoutParam(CardInstructionDescriptionAdapter.Companion, effectiveAnimationView.getLayoutParams(), animDisplayInfo.getAnimWidth(), animDisplayInfo.getAnimHeight()));
            } else {
                effectiveAnimationView.setAnimation(animDisplayInfo.getAnimAssets().get(i));
                effectiveAnimationView.setLayoutParams(Companion.access$getAnimViewLayoutParam(CardInstructionDescriptionAdapter.Companion, effectiveAnimationView.getLayoutParams(), animDisplayInfo.getAnimWidth(), animDisplayInfo.getAnimHeight()));
            }
        }

        public final TextView getAnimTitle() {
            return this.animTitle;
        }

        public final EffectiveAnimationView getAnimView() {
            return this.animView;
        }

        public final LinearLayout getRootView() {
            return this.rootView;
        }

        public final void bind(ImageDisplayInfo imageDisplayInfo, int i) {
            if (imageDisplayInfo.getAnimTitles().size() > 0) {
                TextView textView = this.animTitle;
                textView.getClass();
                textView.setVisibility(0);
                this.animTitle.setText(imageDisplayInfo.getAnimTitles().get(i));
            }
            int iIntValue = imageDisplayInfo.getImageResources()[i].intValue();
            EffectiveAnimationView effectiveAnimationView = this.animView;
            effectiveAnimationView.setImageResource(iIntValue);
            effectiveAnimationView.setLayoutParams(Companion.access$getAnimViewLayoutParam(CardInstructionDescriptionAdapter.Companion, effectiveAnimationView.getLayoutParams(), imageDisplayInfo.getAnimWidth(), imageDisplayInfo.getAnimHeight()));
        }
    }
}
