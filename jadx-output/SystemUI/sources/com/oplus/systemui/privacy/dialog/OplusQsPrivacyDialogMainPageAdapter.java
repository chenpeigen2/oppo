package com.oplus.systemui.privacy.dialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.util.OplusContextUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsPrivacyDialogMainPageAdapter extends RecyclerView.Adapter {
    private final View.OnClickListener clickListener;
    private ColorStateList inverseImageTintList;
    public boolean isPrivacyIconNeedUseNightColor;
    public Context mContext;
    private final Object lock = new Object();
    private List<QSPrivacyDialogElement> data = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new QSPrivacyDialogElement[0]);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppItemViewHolder extends RecyclerView.ViewHolder {
        private final ImageView appIconView;
        private ViewGroup appLabelGroup;
        private final ImageView arrowIconView;
        private final View dividerView;
        private ViewGroup privacyIconGroup;

        public AppItemViewHolder(View view) {
            super(view);
            this.appIconView = (ImageView) view.requireViewById(R.id.appIcon);
            this.arrowIconView = (ImageView) view.requireViewById(R.id.arrowIcon);
            this.dividerView = view.requireViewById(R.id.divider);
            this.appLabelGroup = (ViewGroup) view.requireViewById(R.id.app_label_container);
            this.privacyIconGroup = (ViewGroup) view.requireViewById(R.id.permIcons);
        }

        public final ImageView getAppIconView() {
            return this.appIconView;
        }

        public final ViewGroup getAppLabelGroup() {
            return this.appLabelGroup;
        }

        public final ImageView getArrowIconView() {
            return this.arrowIconView;
        }

        public final View getDividerView() {
            return this.dividerView;
        }

        public final ViewGroup getPrivacyIconGroup() {
            return this.privacyIconGroup;
        }

        public final void setAppLabelGroup(ViewGroup viewGroup) {
            this.appLabelGroup = viewGroup;
        }

        public final void setPrivacyIconGroup(ViewGroup viewGroup) {
            this.privacyIconGroup = viewGroup;
        }
    }

    public OplusQsPrivacyDialogMainPageAdapter(OplusQSPrivacyDialogController.Callback callback) {
        OplusQsPrivacyDialogMainPageAdapter$clickListener$1 oplusQsPrivacyDialogMainPageAdapter$clickListener$1 = new OplusQsPrivacyDialogMainPageAdapter$clickListener$1();
        oplusQsPrivacyDialogMainPageAdapter$clickListener$1.$call = callback;
        VarHandle.storeStoreFence();
        this.clickListener = oplusQsPrivacyDialogMainPageAdapter$clickListener$1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AppItemViewHolder appItemViewHolder, int i) throws Resources.NotFoundException {
        QSPrivacyDialogElement qSPrivacyDialogElement;
        synchronized (this.lock) {
            qSPrivacyDialogElement = this.data.get(i);
        }
        appItemViewHolder.itemView.setTag(qSPrivacyDialogElement);
        appItemViewHolder.itemView.setOnClickListener(this.clickListener);
        QSPrivacyDialogElement qSPrivacyDialogElement2 = qSPrivacyDialogElement;
        appItemViewHolder.getAppIconView().setImageDrawable(qSPrivacyDialogElement2.getAppIcon());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        Iterator<T> it = qSPrivacyDialogElement2.getPermGroupNames().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PrivacyGroupElement privacyGroupElement = (PrivacyGroupElement) it.next();
            ViewGroup appLabelGroup = appItemViewHolder.getAppLabelGroup();
            ViewGroup appLabelGroup2 = appItemViewHolder.getAppLabelGroup();
            Context context = this.mContext;
            if (context == null) {
                context = null;
            }
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.oplus_qs_privacy_dialog_text, appLabelGroup2, false);
            TextView textView = (TextView) viewInflate.requireViewById(R.id.appName);
            textView.setText(privacyGroupElement.getAppNameOrCustomLabel());
            Context context2 = this.mContext;
            if (context2 == null) {
                context2 = null;
            }
            boolean zIsGlobalThemeApplied = QsColorUtil.isGlobalThemeApplied(context2);
            Context context3 = this.mContext;
            if (zIsGlobalThemeApplied) {
                if (context3 == null) {
                    context3 = null;
                }
                textView.setTextColor(OplusContextUtil.getAttrColor(context3, R.attr.couiColorLabelPrimary));
            } else {
                if (context3 == null) {
                    context3 = null;
                }
                if (QsColorUtil.isNeedDarkThemeColor(context3, false)) {
                    Context context4 = this.mContext;
                    if (context4 == null) {
                        context4 = null;
                    }
                    textView.setTextColor(context4.getColor(R.color.oplus_qs_privacy_dialog_text_color_night));
                }
            }
            TextView textView2 = (TextView) viewInflate.requireViewById(R.id.privacy_dialog_item_header_summary);
            textView2.setText(privacyGroupElement.getAppNameOrCustomLabel());
            textView2.setContentDescription(privacyGroupElement.getAppNameOrCustomLabel());
            ((TextView) viewInflate.requireViewById(R.id.attributionLabel)).setText(privacyGroupElement.getContentDescription());
            ((TextView) viewInflate.requireViewById(R.id.perm_group_label)).setText(privacyGroupElement.getPermGroupLabel());
            TextView textView3 = (TextView) viewInflate.requireViewById(R.id.privacy_dialog_manage_app_button);
            textView3.setText(privacyGroupElement.getManageText());
            textView3.setTag(privacyGroupElement);
            ((TextView) viewInflate.requireViewById(R.id.summary)).setText(privacyGroupElement.getAttributionLabel());
            ((TextView) viewInflate.requireViewById(R.id.usage_text)).setText(privacyGroupElement.getUsage());
            appLabelGroup.addView(viewInflate, layoutParams);
            Context context5 = this.mContext;
            if (context5 == null) {
                context5 = null;
            }
            int dimensionPixelSize = context5.getResources().getDimensionPixelSize(R.dimen.qs_privacy_dialog_item_perm_icon_size);
            Context context6 = this.mContext;
            if (context6 == null) {
                context6 = null;
            }
            View viewInflate2 = LayoutInflater.from(context6).inflate(R.layout.oplus_qs_privacy_dialog_icon, (ViewGroup) null, false);
            Context context7 = this.mContext;
            if (context7 == null) {
                context7 = null;
            }
            Drawable drawable = OplusQSPrivacyData.getDrawable(context7, privacyGroupElement.getPermGroupName());
            ImageView imageView = (ImageView) viewInflate2.requireViewById(R.id.icon);
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(privacyGroupElement.getContentDescription());
            TextView textView4 = (TextView) viewInflate2.requireViewById(R.id.text_description);
            textView4.setText(privacyGroupElement.getAppNameOrCustomLabel());
            textView4.setContentDescription(privacyGroupElement.getAppNameOrCustomLabel());
            TextView textView5 = (TextView) viewInflate2.requireViewById(R.id.text_description_icon);
            textView5.setText(privacyGroupElement.getPermGroupLabel());
            textView5.setContentDescription(privacyGroupElement.getPermGroupLabel());
            viewInflate2.setTag(qSPrivacyDialogElement2);
            appItemViewHolder.getPrivacyIconGroup().addView(viewInflate2, dimensionPixelSize, dimensionPixelSize);
            ViewGroup.LayoutParams layoutParams2 = viewInflate2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                Context context8 = this.mContext;
                marginLayoutParams.setMarginEnd((context8 != null ? context8 : null).getResources().getDimensionPixelSize(R.dimen.qs_privacy_dialog_item_perm_icon_margin_end));
            }
        }
        if (i == this.data.size() - 1) {
            appItemViewHolder.getDividerView().setVisibility(8);
        } else {
            appItemViewHolder.getDividerView().setVisibility(0);
        }
        if (this.isPrivacyIconNeedUseNightColor) {
            appItemViewHolder.getArrowIconView().setImageTintList(this.inverseImageTintList);
            View dividerView = appItemViewHolder.getDividerView();
            Context context9 = this.mContext;
            dividerView.setBackgroundColor((context9 != null ? context9 : null).getColor(R.color.coui_color_divider_light));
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
        return new AppItemViewHolder(LayoutInflater.from(QsColorUtil.createDarkColorContext(context3 == null ? null : context3, QsColorUtil.isNeedDarkThemeColor(context3 != null ? context3 : null, false))).inflate(R.layout.oplus_qs_privacy_dialog_item, viewGroup, false));
    }

    public final void setData(List<QSPrivacyDialogElement> list) {
        this.data = list;
    }
}
