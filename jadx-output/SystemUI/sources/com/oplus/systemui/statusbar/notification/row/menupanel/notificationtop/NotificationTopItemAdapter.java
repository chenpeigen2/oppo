package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogItemCreatorImpl;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationTopItemAdapter extends BaseAdapter {
    private ChoiceItemClickListener choiceItemClickListener;
    private final Context context;
    private final List<NotificationTopDialogItemCreatorImpl.DialogItem> items;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ChoiceItemClickListener {
        void onClick(View view, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder {
        private ImageView divider;
        private TextView itemText;
        private RadioButton radioButton;
        private TextView summaryText;

        public final ImageView getDivider() {
            return this.divider;
        }

        public final TextView getItemText() {
            return this.itemText;
        }

        public final RadioButton getRadioButton() {
            return this.radioButton;
        }

        public final TextView getSummaryText() {
            return this.summaryText;
        }

        public final void initViewHolder(View view) {
            this.itemText = (TextView) view.findViewById(R.id.text1);
            this.summaryText = (TextView) view.findViewById(com.android.systemui.R.id.summary_text2);
            this.divider = (ImageView) view.findViewById(com.android.systemui.R.id.item_divider);
            this.radioButton = (RadioButton) view.findViewById(com.android.systemui.R.id.radio_button);
        }

        public final void setDivider(ImageView imageView) {
            this.divider = imageView;
        }

        public final void setItemText(TextView textView) {
            this.itemText = textView;
        }

        public final void setRadioButton(RadioButton radioButton) {
            this.radioButton = radioButton;
        }

        public final void setSummaryText(TextView textView) {
            this.summaryText = textView;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopItemAdapter$getView$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ int $position;
        public /* synthetic */ View $view;
        public /* synthetic */ NotificationTopItemAdapter this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChoiceItemClickListener choiceItemClickListener = this.this$0.choiceItemClickListener;
            if (choiceItemClickListener != null) {
                ((NotificationTopDialogControllerImpl.ChoiceItemClickListener) choiceItemClickListener).onClick(this.$view, this.$position);
            }
        }
    }

    public NotificationTopItemAdapter(Context context, List<NotificationTopDialogItemCreatorImpl.DialogItem> list) {
        this.context = context;
        this.items = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<NotificationTopDialogItemCreatorImpl.DialogItem> list = this.items;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public NotificationTopDialogItemCreatorImpl.DialogItem getItem(int i) {
        List<NotificationTopDialogItemCreatorImpl.DialogItem> list = this.items;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        RadioButton radioButton;
        if (view == null) {
            ViewHolder viewHolder2 = new ViewHolder();
            View viewInflate = LayoutInflater.from(this.context).inflate(com.android.systemui.R.layout.coui_select_dialog_singlechoice, viewGroup, false);
            viewHolder2.initViewHolder(viewInflate);
            viewInflate.setTag(viewHolder2);
            viewHolder = viewHolder2;
            view2 = viewInflate;
        } else {
            Object tag = view.getTag();
            ViewHolder viewHolder3 = tag instanceof ViewHolder ? (ViewHolder) tag : null;
            view2 = view;
            viewHolder = viewHolder3;
        }
        if ((viewHolder != null ? viewHolder.getDivider() : null) != null) {
            if (getCount() == 1 || i == getCount() - 1) {
                ImageView divider = viewHolder.getDivider();
                if (divider != null) {
                    divider.setVisibility(8);
                }
            } else {
                ImageView divider2 = viewHolder.getDivider();
                if (divider2 != null) {
                    divider2.setVisibility(0);
                }
            }
            ImageView divider3 = viewHolder.getDivider();
            if (divider3 != null) {
                ViewGroup.LayoutParams layoutParams = divider3.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginStart(divider3.getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.notification_top_dialog_text_icon_margin_left));
                    divider3.setLayoutParams(marginLayoutParams);
                }
            }
        }
        NotificationTopDialogItemCreatorImpl.DialogItem item = getItem(i);
        if (viewHolder != null) {
            TextView summaryText = viewHolder.getSummaryText();
            if (summaryText != null) {
                summaryText.setVisibility(8);
            }
            TextView itemText = viewHolder.getItemText();
            if (itemText != null) {
                itemText.setText(item != null ? item.getItemTitle() : null);
                if (DeviceUtil.isRtl()) {
                    itemText.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, item != null ? item.getItemIcon() : null, (Drawable) null);
                } else {
                    itemText.setCompoundDrawablesWithIntrinsicBounds(item != null ? item.getItemIcon() : null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                itemText.setCompoundDrawablePadding(itemText.getContext().getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.notification_top_dialog_text_icon_padding));
                itemText.setGravity(16);
            }
            RadioButton radioButton2 = viewHolder.getRadioButton();
            if (radioButton2 != null) {
                radioButton2.setButtonDrawable(com.android.systemui.R.drawable.notification_top_dialog_delete);
            }
        }
        if (viewHolder != null && (radioButton = viewHolder.getRadioButton()) != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$view = view2;
            anonymousClass1.$position = i;
            VarHandle.storeStoreFence();
            radioButton.setOnClickListener(anonymousClass1);
        }
        return view2;
    }

    public final void setChoiceItemClickListener(ChoiceItemClickListener choiceItemClickListener) {
        this.choiceItemClickListener = choiceItemClickListener;
    }
}
