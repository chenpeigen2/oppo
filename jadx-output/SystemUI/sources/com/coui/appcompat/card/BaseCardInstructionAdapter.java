package com.coui.appcompat.card;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class BaseCardInstructionAdapter extends RecyclerView.Adapter {
    public static final Companion Companion = new Companion();
    public static final String EMPTY_STRING = "";
    private final List<BaseDisplayInfo> displayInfos;
    public int pagerLastHeight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class BaseHolder extends RecyclerView.ViewHolder {
        private final BaseCardInstructionAdapter adapter;

        public BaseHolder(View view, BaseCardInstructionAdapter baseCardInstructionAdapter) {
            super(view);
            this.adapter = baseCardInstructionAdapter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setMatchChildrenMaxHeight$lambda$1(BaseHolder baseHolder) {
            baseHolder.itemView.measure(View.MeasureSpec.makeMeasureSpec(baseHolder.itemView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, Integer.MIN_VALUE));
            ViewParent parent = baseHolder.itemView.getParent();
            ViewParent parent2 = parent != null ? parent.getParent() : null;
            if (parent2 instanceof ViewPager2) {
                ViewPager2 viewPager2 = (ViewPager2) parent2;
                int i = viewPager2.getLayoutParams().height;
                int i2 = baseHolder.adapter.pagerLastHeight;
                int measuredHeight = baseHolder.itemView.getMeasuredHeight();
                if (i2 < measuredHeight) {
                    i2 = measuredHeight;
                }
                if (i != i2) {
                    ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
                    int i3 = baseHolder.adapter.pagerLastHeight;
                    int measuredHeight2 = baseHolder.itemView.getMeasuredHeight();
                    if (i3 < measuredHeight2) {
                        i3 = measuredHeight2;
                    }
                    layoutParams.height = i3;
                    baseHolder.adapter.pagerLastHeight = i3;
                    viewPager2.setLayoutParams(layoutParams);
                }
            }
        }

        public abstract void bind(BaseDisplayInfo baseDisplayInfo);

        public final BaseCardInstructionAdapter getAdapter() {
            return this.adapter;
        }

        public final void setMatchChildrenMaxHeight() {
            if (this.adapter.displayInfos.size() <= 1) {
                return;
            }
            View view = this.itemView;
            BaseCardInstructionAdapter$BaseHolder$$ExternalSyntheticLambda0 baseCardInstructionAdapter$BaseHolder$$ExternalSyntheticLambda0 = new BaseCardInstructionAdapter$BaseHolder$$ExternalSyntheticLambda0();
            baseCardInstructionAdapter$BaseHolder$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            view.post(baseCardInstructionAdapter$BaseHolder$$ExternalSyntheticLambda0);
        }
    }

    public BaseCardInstructionAdapter(List<BaseDisplayInfo> list) {
        ArrayList arrayList = new ArrayList();
        this.displayInfos = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.displayInfos.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseHolder baseHolder, int i) {
        baseHolder.bind(this.displayInfos.get(i));
        baseHolder.setMatchChildrenMaxHeight();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void updateDisplayInfos(List<? extends BaseDisplayInfo> list) {
        this.displayInfos.clear();
        this.displayInfos.addAll(list);
        this.pagerLastHeight = 0;
        notifyDataSetChanged();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void updateContentAndVisibility(TextView textView, CharSequence charSequence, View view) {
            if (charSequence.length() <= 0) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
                textView.setText(charSequence);
            }
        }

        public final void updateContentAndVisibility(TextView textView, CharSequence charSequence) {
            updateContentAndVisibility(textView, charSequence, textView);
        }
    }
}
