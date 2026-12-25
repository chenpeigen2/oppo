package com.coui.appcompat.dialog.adapter;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.android.systemui.R;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.button.COUILoadingButton;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SummaryAdapter extends BaseAdapter {
    public Context mContext;
    public DialogInterface mHostDialog;
    public boolean mIsBlurState;
    public boolean mIsBottom;
    public boolean mIsTop;
    public DialogInterface.OnClickListener mItemClickListener;
    public CharSequence[] mItems;
    public CharSequence[] mSummaries;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder {
        public COUILoadingButton mButton;
        public TextView mSummaryView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        CharSequence[] charSequenceArr = this.mItems;
        if (charSequenceArr == null) {
            return 0;
        }
        return charSequenceArr.length;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        CharSequence[] charSequenceArr = this.mItems;
        if (charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[i];
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        ViewHolder viewHolder;
        if (view == null) {
            view = LayoutInflater.from(this.mContext).inflate(R.layout.coui_alert_dialog_summary_item, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.mButton = (COUILoadingButton) view.findViewById(android.R.id.text1);
            viewHolder.mSummaryView = (TextView) view.findViewById(R.id.summary_text2);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        CharSequence[] charSequenceArr = this.mItems;
        CharSequence charSequence = charSequenceArr == null ? null : charSequenceArr[i];
        CharSequence[] charSequenceArr2 = this.mSummaries;
        CharSequence charSequence2 = (charSequenceArr2 != null && i < charSequenceArr2.length) ? charSequenceArr2[i] : null;
        viewHolder.mButton.setText(charSequence);
        boolean zIsEmpty = TextUtils.isEmpty(charSequence2);
        TextView textView = viewHolder.mSummaryView;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            viewHolder.mSummaryView.setText(charSequence2);
        }
        COUILoadingButton cOUILoadingButton = viewHolder.mButton;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUILoadingButton.getLayoutParams();
        if (marginLayoutParams != null) {
            int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_button_parent_padding_vertical);
            int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_button_parent_padding_bottom);
            marginLayoutParams.topMargin = (i == 0 && this.mIsTop) ? dimensionPixelSize2 : dimensionPixelSize;
            if (i == getCount() - 1 && this.mIsBottom) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize;
            cOUILoadingButton.setLayoutParams(marginLayoutParams);
        }
        viewHolder.mButton.setUseMaterialEffectAttr(this.mIsBlurState ? COUIButton.MaterialEffectState.FORCE_ENABLE : COUIButton.MaterialEffectState.FORCE_DISABLE, COUIButton.ButtonType.SECONDARY);
        DialogInterface.OnClickListener onClickListener = this.mItemClickListener;
        COUILoadingButton cOUILoadingButton2 = viewHolder.mButton;
        if (onClickListener != null) {
            SummaryAdapter$$ExternalSyntheticLambda0 summaryAdapter$$ExternalSyntheticLambda0 = new SummaryAdapter$$ExternalSyntheticLambda0();
            summaryAdapter$$ExternalSyntheticLambda0.f$0 = this;
            summaryAdapter$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            cOUILoadingButton2.setOnClickListener(summaryAdapter$$ExternalSyntheticLambda0);
        } else {
            cOUILoadingButton2.setOnClickListener(null);
        }
        if (viewGroup instanceof AbsListView) {
            int measuredWidth = viewGroup.getMeasuredWidth();
            if (measuredWidth <= 0) {
                measuredWidth = viewGroup.getWidth();
            }
            int paddingRight = measuredWidth - (viewGroup.getPaddingRight() + viewGroup.getPaddingLeft());
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof AbsListView.LayoutParams) {
                AbsListView.LayoutParams layoutParams2 = (AbsListView.LayoutParams) layoutParams;
                int i2 = layoutParams2.width;
                if (paddingRight > 0) {
                    if (i2 != paddingRight) {
                        layoutParams2.width = paddingRight;
                        view.setLayoutParams(layoutParams2);
                        return view;
                    }
                } else if (i2 != -1) {
                    layoutParams2.width = -1;
                    view.setLayoutParams(layoutParams2);
                }
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }

    public void setBlurState(boolean z) {
        if (this.mIsBlurState == z) {
            return;
        }
        this.mIsBlurState = z;
        notifyDataSetChanged();
    }

    public void setHostDialog(DialogInterface dialogInterface) {
        this.mHostDialog = dialogInterface;
    }
}
