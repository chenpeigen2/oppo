package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.support.preference.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIRecommendedPreference extends Preference {
    public final int mColor;
    public String mHeaderText;
    public final float mRadius;
    public List mRecommendedEntityList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecommendedAdapter extends RecyclerView.Adapter {
        public int mBackgroundColor;
        public Context mContext;
        public List mEntities;
        public float mRadius;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.preference.COUIRecommendedPreference$RecommendedAdapter$1, reason: invalid class name */
        public final class AnonymousClass1 implements View.OnClickListener {
            public /* synthetic */ RecommendedEntity val$entity;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return ((ArrayList) this.mEntities).size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            return i == 0 ? 0 : 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws ClassNotFoundException {
            RecommendedVH recommendedVH = (RecommendedVH) viewHolder;
            RecommendedEntity recommendedEntity = (RecommendedEntity) ((ArrayList) this.mEntities).get(i);
            recommendedVH.mTitleView.setText(recommendedEntity.title);
            COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = recommendedVH.mLayout;
            cOUICardListSelectedItemLayout.setRadius(this.mRadius);
            cOUICardListSelectedItemLayout.setBackgroundColor(this.mBackgroundColor);
            if (i <= 0) {
                if (i == 0) {
                    cOUICardListSelectedItemLayout.setClickable(false);
                    cOUICardListSelectedItemLayout.setPositionInGroup(1);
                    return;
                }
                return;
            }
            if (i == getItemCount() - 1) {
                cOUICardListSelectedItemLayout.setPositionInGroup(3);
                cOUICardListSelectedItemLayout.setPaddingRelative(cOUICardListSelectedItemLayout.getPaddingStart(), cOUICardListSelectedItemLayout.getPaddingTop(), cOUICardListSelectedItemLayout.getPaddingEnd(), this.mContext.getResources().getDimensionPixelOffset(R.dimen.recommended_recyclerView_padding_bottom));
            } else if (cOUICardListSelectedItemLayout.getPaddingBottom() == this.mContext.getResources().getDimensionPixelOffset(R.dimen.recommended_recyclerView_padding_bottom)) {
                cOUICardListSelectedItemLayout.setPaddingRelative(cOUICardListSelectedItemLayout.getPaddingStart(), cOUICardListSelectedItemLayout.getPaddingTop(), cOUICardListSelectedItemLayout.getPaddingEnd(), 0);
                cOUICardListSelectedItemLayout.setPositionInGroup(2);
            } else {
                cOUICardListSelectedItemLayout.setPositionInGroup(2);
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.val$entity = recommendedEntity;
            VarHandle.storeStoreFence();
            cOUICardListSelectedItemLayout.setOnClickListener(anonymousClass1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return i == 0 ? new RecommendedVH(OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.item_recommended_head_textview, viewGroup, false)) : new RecommendedVH(OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.item_recommended_common_textview, viewGroup, false));
        }

        public final void setData(String str, List list) {
            this.mEntities.clear();
            if (list != null) {
                this.mEntities.addAll(list);
                List list2 = this.mEntities;
                RecommendedEntity recommendedEntity = new RecommendedEntity();
                recommendedEntity.title = str;
                list2.add(0, recommendedEntity);
            }
            notifyDataSetChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecommendedEntity {
        public String title;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecommendedVH extends RecyclerView.ViewHolder {
        public final COUICardListSelectedItemLayout mLayout;
        public final TextView mTitleView;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.preference.COUIRecommendedPreference$RecommendedVH$1, reason: invalid class name */
        public final class AnonymousClass1 extends View.AccessibilityDelegate {
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
            }
        }

        public RecommendedVH(View view) {
            super(view);
            COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = (COUICardListSelectedItemLayout) view;
            this.mLayout = cOUICardListSelectedItemLayout;
            TextView textView = (TextView) view.findViewById(R.id.txt_content);
            this.mTitleView = textView;
            textView.setAccessibilityDelegate(new AnonymousClass1());
            cOUICardListSelectedItemLayout.setClickable(true);
        }
    }

    public COUIRecommendedPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        setLayoutResource(R.layout.coui_recommended_preference_layout);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIRecommendedPreference, i, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(1, COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXL, getContext()));
        if (RoundCornerUtil.getSmoothStyleType() == 1 && COUIVersionUtil.getOSVersionCode() > 37) {
            dimension = getContext().getResources().getDimensionPixelSize(R.dimen.coui_round_corner_xl_radius_normal_16_1);
        }
        this.mRadius = dimension;
        int color = typedArrayObtainStyledAttributes.getColor(0, COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorContainer4));
        this.mColor = color;
        COUIRecommendedDrawable cOUIRecommendedDrawable = new COUIRecommendedDrawable();
        cOUIRecommendedDrawable.mRadius = dimension;
        Paint paint = new Paint(1);
        cOUIRecommendedDrawable.mPaint = paint;
        cOUIRecommendedDrawable.mPath = new Path();
        paint.setColor(color);
        String string = typedArrayObtainStyledAttributes.getString(2);
        this.mHeaderText = string;
        if (string == null) {
            this.mHeaderText = getContext().getResources().getString(R.string.bottom_recommended_header_title);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        RecyclerView recyclerView = (RecyclerView) preferenceViewHolder.itemView;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null) {
            recyclerView.setHasFixedSize(true);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            Context context = getContext();
            List list = this.mRecommendedEntityList;
            String str = this.mHeaderText;
            float f = this.mRadius;
            int i = this.mColor;
            RecommendedAdapter recommendedAdapter = new RecommendedAdapter();
            recommendedAdapter.mEntities = new ArrayList();
            recommendedAdapter.mContext = context;
            recommendedAdapter.mRadius = f;
            recommendedAdapter.mBackgroundColor = i;
            recommendedAdapter.setData(str, list);
            recyclerView.setAdapter(recommendedAdapter);
        } else {
            ((RecommendedAdapter) adapter).setData(this.mHeaderText, this.mRecommendedEntityList);
        }
        recyclerView.setFocusable(false);
    }

    public void setData(List<RecommendedEntity> list) {
        if (list == null || list.isEmpty()) {
            setVisible(false);
            return;
        }
        setVisible(true);
        this.mRecommendedEntityList = list;
        notifyChanged();
    }

    public void setHeaderText(String str) {
        setVisible(true);
        if (TextUtils.equals(this.mHeaderText, str)) {
            return;
        }
        this.mHeaderText = str;
        notifyChanged();
    }

    public COUIRecommendedPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiRecommendedPreferenceStyle);
    }

    public COUIRecommendedPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Preference_COUIRecommendedPreference);
    }

    public COUIRecommendedPreference(Context context) {
        this(context, null);
    }
}
