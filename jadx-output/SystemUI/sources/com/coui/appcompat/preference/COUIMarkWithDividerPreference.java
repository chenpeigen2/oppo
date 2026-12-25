package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.poplist.PreciseClickHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIMarkWithDividerPreference extends COUIMarkPreference {
    public LinearLayout mMainLayout;
    public PreciseClickHelper mPreciseHelper;
    public PreciseClickHelper.OnPreciseClickListener mPreciseListener;
    public LinearLayout mRadioLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIMarkWithDividerPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIMarkWithDividerPreference this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        private final void onClick$com$coui$appcompat$preference$COUIMarkWithDividerPreference$1(View view) {
        }

        private final void onClick$com$coui$appcompat$preference$COUIMarkWithDividerPreference$4(View view) {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 1:
                    this.this$0.onClick();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIMarkWithDividerPreference$3, reason: invalid class name */
    public final class AnonymousClass3 implements PreciseClickHelper.OnPreciseClickListener {
        public /* synthetic */ COUIMarkWithDividerPreference this$0;

        @Override // com.coui.appcompat.poplist.PreciseClickHelper.OnPreciseClickListener
        public final void onClick(View view, int i, int i2) {
            this.this$0.mPreciseListener.onClick(view, i, i2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMainLayoutClickListener {
    }

    public COUIMarkWithDividerPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Preference_COUI_COUIRadioWithDividerPreference);
    }

    public OnMainLayoutClickListener getOnMainLayoutClickListener() {
        return null;
    }

    public final void initPreciseHelper$1() {
        if (this.mMainLayout == null || this.mPreciseListener == null) {
            return;
        }
        PreciseClickHelper preciseClickHelper = this.mPreciseHelper;
        if (preciseClickHelper != null) {
            preciseClickHelper.unSet();
            this.mPreciseHelper = null;
        }
        LinearLayout linearLayout = this.mMainLayout;
        if (linearLayout != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            linearLayout.setOnClickListener(anonymousClass1);
        }
        LinearLayout linearLayout2 = this.mMainLayout;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        PreciseClickHelper preciseClickHelper2 = new PreciseClickHelper(linearLayout2, anonymousClass3);
        this.mPreciseHelper = preciseClickHelper2;
        preciseClickHelper2.setup();
    }

    @Override // com.coui.appcompat.preference.COUIMarkPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        LinearLayout linearLayout = (LinearLayout) preferenceViewHolder.itemView.findViewById(R.id.main_layout);
        this.mMainLayout = linearLayout;
        View view = preferenceViewHolder.itemView;
        if ((view instanceof COUICardListSelectedItemLayout) && linearLayout != null) {
            ((COUICardListSelectedItemLayout) view).setMainLayoutToSetExtraPadding(linearLayout);
        }
        super.onBindViewHolder(preferenceViewHolder);
        initPreciseHelper$1();
        LinearLayout linearLayout2 = this.mMainLayout;
        if (linearLayout2 != null) {
            if (this.mPreciseListener == null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                linearLayout2.setOnClickListener(anonymousClass1);
            }
            this.mMainLayout.setClickable(this.mSelectable);
        }
        LinearLayout linearLayout3 = (LinearLayout) preferenceViewHolder.itemView.findViewById(R.id.radio_layout);
        this.mRadioLayout = linearLayout3;
        if (linearLayout3 != null) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.this$0 = this;
            VarHandle.storeStoreFence();
            linearLayout3.setOnClickListener(anonymousClass12);
            this.mRadioLayout.setClickable(this.mSelectable);
        }
    }

    public void setOnMainLayoutListener(OnMainLayoutClickListener onMainLayoutClickListener) {
    }

    public void setOnPreciseClickListener(PreciseClickHelper.OnPreciseClickListener onPreciseClickListener) {
        this.mPreciseListener = onPreciseClickListener;
        initPreciseHelper$1();
    }

    public COUIMarkWithDividerPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public COUIMarkWithDividerPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiRadioWithDividerPreferenceStyle);
    }

    public COUIMarkWithDividerPreference(Context context) {
        this(context, null);
    }
}
