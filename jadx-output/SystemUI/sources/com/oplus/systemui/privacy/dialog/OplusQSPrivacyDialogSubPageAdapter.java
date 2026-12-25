package com.oplus.systemui.privacy.dialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSPrivacyDialogSubPageAdapter extends RecyclerView.Adapter {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QSPrivacyDialogSubPageAdapter";
    private final View.OnClickListener clickListener;
    private ColorStateList inverseImageTintList;
    public boolean isPrivacyIconNeedUseNightColor;
    public Context mContext;
    private final Object lock = new Object();
    private List<PrivacyGroupElement> data = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new PrivacyGroupElement[0]);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppItemViewHolder extends RecyclerView.ViewHolder {
        private final ImageView arrowIconView;
        private final View dividerView;
        private final ImageView iconView;
        private final View labelContainer;
        private TextView privacyNameView;
        private TextView privacyUseView;

        public AppItemViewHolder(View view) {
            super(view);
            this.iconView = (ImageView) view.requireViewById(R.id.privacy_icon);
            this.arrowIconView = (ImageView) view.requireViewById(R.id.arrow_icon);
            this.dividerView = view.requireViewById(R.id.divider);
            this.labelContainer = view.requireViewById(R.id.privacy_label_container);
            this.privacyNameView = (TextView) view.requireViewById(R.id.privacy_name);
            this.privacyUseView = (TextView) view.requireViewById(R.id.privacy_description);
        }

        public final ImageView getArrowIconView() {
            return this.arrowIconView;
        }

        public final View getDividerView() {
            return this.dividerView;
        }

        public final ImageView getIconView() {
            return this.iconView;
        }

        public final View getLabelContainer() {
            return this.labelContainer;
        }

        public final TextView getPrivacyNameView() {
            return this.privacyNameView;
        }

        public final TextView getPrivacyUseView() {
            return this.privacyUseView;
        }

        public final void setPrivacyNameView(TextView textView) {
            this.privacyNameView = textView;
        }

        public final void setPrivacyUseView(TextView textView) {
            this.privacyUseView = textView;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQSPrivacyDialogSubPageAdapter(OplusQSPrivacyDialogController.Callback callback) {
        OplusQSPrivacyDialogSubPageAdapter$clickListener$1 oplusQSPrivacyDialogSubPageAdapter$clickListener$1 = new OplusQSPrivacyDialogSubPageAdapter$clickListener$1();
        oplusQSPrivacyDialogSubPageAdapter$clickListener$1.$call = callback;
        VarHandle.storeStoreFence();
        this.clickListener = oplusQSPrivacyDialogSubPageAdapter$clickListener$1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AppItemViewHolder appItemViewHolder, int i) {
        PrivacyGroupElement privacyGroupElement;
        synchronized (this.lock) {
            privacyGroupElement = this.data.get(i);
        }
        appItemViewHolder.itemView.setTag(privacyGroupElement);
        appItemViewHolder.itemView.setOnClickListener(this.clickListener);
        ImageView iconView = appItemViewHolder.getIconView();
        Context context = this.mContext;
        if (context == null) {
            context = null;
        }
        PrivacyGroupElement privacyGroupElement2 = privacyGroupElement;
        iconView.setImageDrawable(OplusQSPrivacyData.getDrawable(context, privacyGroupElement2.getPermGroupName()));
        Context context2 = this.mContext;
        if (context2 == null) {
            context2 = null;
        }
        String string = context2.getString(R.string.oplus_qs_privacy_sub_dialog_item_description);
        appItemViewHolder.getPrivacyNameView().setText(privacyGroupElement2.getPermGroupLabel());
        appItemViewHolder.getPrivacyUseView().setText(string);
        appItemViewHolder.getLabelContainer().setContentDescription(privacyGroupElement2.getPermGroupLabel() + " " + string);
        if (i == this.data.size() - 1) {
            appItemViewHolder.getDividerView().setVisibility(8);
        } else {
            appItemViewHolder.getDividerView().setVisibility(0);
        }
        if (this.isPrivacyIconNeedUseNightColor) {
            appItemViewHolder.getArrowIconView().setImageTintList(this.inverseImageTintList);
            View dividerView = appItemViewHolder.getDividerView();
            Context context3 = this.mContext;
            dividerView.setBackgroundColor((context3 != null ? context3 : null).getColor(R.color.coui_color_divider_light));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AppItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        this.mContext = context;
        if (context == null) {
            context = null;
        }
        boolean zIsPrivacyIconNeedUseNightColor = OplusQSPrivacyData.isPrivacyIconNeedUseNightColor(context);
        this.isPrivacyIconNeedUseNightColor = zIsPrivacyIconNeedUseNightColor;
        if (zIsPrivacyIconNeedUseNightColor) {
            Context context2 = this.mContext;
            if (context2 == null) {
                context2 = null;
            }
            this.inverseImageTintList = ColorStateList.valueOf(context2.getColor(R.color.oplus_qs_privacy_icon_color_light));
        }
        Context context3 = this.mContext;
        return new AppItemViewHolder(LayoutInflater.from(QsColorUtil.createDarkColorContext(context3 == null ? null : context3, QsColorUtil.isNeedDarkThemeColor(context3 != null ? context3 : null, false))).inflate(R.layout.oplus_qs_privacy_sub_dialog_item, viewGroup, false));
    }

    public final void setData(List<PrivacyGroupElement> list) {
        this.data = list;
    }
}
