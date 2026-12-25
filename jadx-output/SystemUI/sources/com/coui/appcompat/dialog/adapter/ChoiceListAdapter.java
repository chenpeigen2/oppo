package com.coui.appcompat.dialog.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.systemui.R;
import com.coui.appcompat.checkbox.COUICheckBox;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ChoiceListAdapter extends BaseAdapter {
    public final boolean[] mCheckBoxStates;
    public final Context mContext;
    public final boolean[] mDisableStatus;
    public Drawable[] mDrawables;
    public int[] mIcons;
    public final boolean mIsMultiChoice;
    public final CharSequence[] mItems;
    public final int mLayoutResId;
    public final CharSequence[] mSummaries;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.adapter.ChoiceListAdapter$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.adapter.ChoiceListAdapter$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ ChoiceListAdapter this$0;
        public /* synthetic */ int val$position;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws Resources.NotFoundException {
            View viewFindViewById = view.findViewById(R.id.checkbox);
            if (!(viewFindViewById instanceof COUICheckBox)) {
                if (viewFindViewById instanceof CheckBox) {
                    ((CheckBox) viewFindViewById).setChecked(!r4.isChecked());
                    return;
                }
                return;
            }
            COUICheckBox cOUICheckBox = (COUICheckBox) viewFindViewById;
            if (cOUICheckBox.getState() == 2) {
                cOUICheckBox.setState(0);
                this.this$0.mCheckBoxStates[this.val$position] = false;
            } else {
                cOUICheckBox.setState(2);
                this.this$0.mCheckBoxStates[this.val$position] = true;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MaxCheckedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MultiChoiceItemClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder {
        public COUICheckBox checkBox;
        public ImageView divider;
        public ImageView icon;
        public TextView itemText;
        public RadioButton radioButton;
        public TextView summaryText;
    }

    public ChoiceListAdapter(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean[] zArr2, boolean z) {
        this.mContext = context;
        this.mLayoutResId = i;
        this.mItems = charSequenceArr;
        this.mSummaries = charSequenceArr2;
        this.mIsMultiChoice = z;
        this.mCheckBoxStates = new boolean[charSequenceArr.length];
        if (zArr != null) {
            for (int i2 = 0; i2 < zArr.length; i2++) {
                boolean[] zArr3 = this.mCheckBoxStates;
                if (i2 >= zArr3.length) {
                    break;
                }
                zArr3[i2] = zArr[i2];
            }
        }
        this.mDisableStatus = new boolean[this.mItems.length];
        if (zArr2 != null) {
            for (int i3 = 0; i3 < zArr2.length; i3++) {
                boolean[] zArr4 = this.mDisableStatus;
                if (i3 >= zArr4.length) {
                    return;
                }
                zArr4[i3] = zArr2[i3];
            }
        }
    }

    private int getCheckedNum() {
        int i = 0;
        for (boolean z : this.mCheckBoxStates) {
            if (z) {
                i++;
            }
        }
        return i;
    }

    public boolean[] getCheckBoxStates() {
        return this.mCheckBoxStates;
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

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    public MultiChoiceItemClickListener getMultiChoiceItemClickListener() {
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        View viewInflate;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            viewInflate = LayoutInflater.from(this.mContext).inflate(this.mLayoutResId, viewGroup, false);
            viewHolder.icon = (ImageView) viewInflate.findViewById(R.id.alertdialog_choice_icon);
            viewHolder.itemText = (TextView) viewInflate.findViewById(android.R.id.text1);
            viewHolder.summaryText = (TextView) viewInflate.findViewById(R.id.summary_text2);
            viewHolder.divider = (ImageView) viewInflate.findViewById(R.id.item_divider);
            if (this.mIsMultiChoice) {
                viewHolder.checkBox = (COUICheckBox) viewInflate.findViewById(R.id.checkbox);
            } else {
                viewHolder.radioButton = (RadioButton) viewInflate.findViewById(R.id.radio_button);
            }
            viewInflate.setTag(viewHolder);
        } else {
            viewInflate = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        boolean z = this.mDisableStatus[i];
        boolean z2 = !z;
        viewHolder.itemText.setEnabled(z2);
        viewHolder.summaryText.setEnabled(z2);
        if (this.mIsMultiChoice) {
            viewHolder.checkBox.setEnabled(z2);
        } else {
            viewHolder.radioButton.setEnabled(z2);
        }
        CharSequence charSequence = null;
        if (z) {
            viewInflate.setOnTouchListener(new AnonymousClass1());
        } else {
            viewInflate.setOnTouchListener(null);
        }
        if (this.mIsMultiChoice) {
            viewHolder.checkBox.setState(this.mCheckBoxStates[i] ? 2 : 0);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            anonymousClass2.val$position = i;
            VarHandle.storeStoreFence();
            viewInflate.setOnClickListener(anonymousClass2);
        } else {
            viewHolder.radioButton.setChecked(this.mCheckBoxStates[i]);
        }
        CharSequence[] charSequenceArr = this.mItems;
        CharSequence charSequence2 = charSequenceArr == null ? null : charSequenceArr[i];
        CharSequence[] charSequenceArr2 = this.mSummaries;
        if (charSequenceArr2 != null && i < charSequenceArr2.length) {
            charSequence = charSequenceArr2[i];
        }
        viewHolder.itemText.setText(charSequence2);
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = viewHolder.summaryText;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            viewHolder.summaryText.setText(charSequence);
        }
        ImageView imageView = viewHolder.divider;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        int[] iArr = this.mIcons;
        if (iArr != null && i < iArr.length) {
            Drawable drawable = AppCompatResources.getDrawable(this.mContext, iArr[i]);
            ImageView imageView2 = viewHolder.icon;
            if (drawable == null) {
                imageView2.setVisibility(8);
                return viewInflate;
            }
            imageView2.setVisibility(0);
            viewHolder.icon.setImageDrawable(drawable);
            return viewInflate;
        }
        Drawable[] drawableArr = this.mDrawables;
        if (drawableArr == null || i >= drawableArr.length) {
            viewHolder.icon.setVisibility(8);
            return viewInflate;
        }
        Drawable drawable2 = drawableArr[i];
        ImageView imageView3 = viewHolder.icon;
        if (drawable2 == null) {
            imageView3.setVisibility(8);
            return viewInflate;
        }
        imageView3.setVisibility(0);
        viewHolder.icon.setImageDrawable(drawable2);
        return viewInflate;
    }

    public void setDrawables(Drawable[] drawableArr) {
        this.mDrawables = drawableArr;
    }

    public void setIcons(int[] iArr) {
        this.mIcons = iArr;
    }

    public void setIsBottom(boolean z) {
    }

    public void setIsTop(boolean z) {
    }

    public void setMaxCheckedListener(MaxCheckedListener maxCheckedListener) {
    }

    public void setMultiChoiceItemClickListener(MultiChoiceItemClickListener multiChoiceItemClickListener) {
    }
}
