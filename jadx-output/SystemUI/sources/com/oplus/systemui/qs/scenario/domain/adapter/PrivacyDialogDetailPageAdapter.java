package com.oplus.systemui.qs.scenario.domain.adapter;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.button.COUIButton;
import com.oplus.systemui.privacy.dialog.OplusQSPrivacyData;
import com.oplus.systemui.privacy.dialog.PrivacyGroupElement;
import com.oplus.systemui.privacy.dialog.QSPrivacyDialogElement;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.scenario.domain.model.PrivacyViewDialogNavigation;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogPage;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrivacyDialogDetailPageAdapter extends RecyclerView.Adapter implements ViewDialogPage {
    private final AsyncListDiffer differ = new AsyncListDiffer(this, new PrivacyDialogDetailPageAdapter$differ$1());
    private final QSPrivacyDialogElement element;
    private final String id;
    private final PrivacyViewDialogNavigation navigation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        PrivacyDialogDetailPageAdapter create(PrivacyViewDialogNavigation privacyViewDialogNavigation, QSPrivacyDialogElement qSPrivacyDialogElement);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final View dividerView;
        private final ImageView iconView;
        private final View labelContainer;
        private TextView privacyNameView;
        private TextView privacyUseView;

        public ViewHolder(View view) {
            super(view);
            this.iconView = (ImageView) view.requireViewById(R.id.privacy_icon);
            this.dividerView = view.requireViewById(R.id.divider);
            this.labelContainer = view.requireViewById(R.id.privacy_label_container);
            this.privacyNameView = (TextView) view.requireViewById(R.id.privacy_name);
            this.privacyUseView = (TextView) view.requireViewById(R.id.privacy_description);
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

    public PrivacyDialogDetailPageAdapter(PrivacyViewDialogNavigation privacyViewDialogNavigation, QSPrivacyDialogElement qSPrivacyDialogElement) {
        this.navigation = privacyViewDialogNavigation;
        this.element = qSPrivacyDialogElement;
        this.id = qSPrivacyDialogElement.getPackageName();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogPage, com.oplusos.systemui.common.viewdialog.model.DialogPage
    public String getId() {
        return this.id;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.differ.getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        PrivacyGroupElement privacyGroupElement = (PrivacyGroupElement) this.differ.getCurrentList().get(i);
        Context context = viewHolder.itemView.getContext();
        View view = viewHolder.itemView;
        PrivacyDialogDetailPageAdapter$onBindViewHolder$1$1 privacyDialogDetailPageAdapter$onBindViewHolder$1$1 = new PrivacyDialogDetailPageAdapter$onBindViewHolder$1$1();
        privacyDialogDetailPageAdapter$onBindViewHolder$1$1.this$0 = this;
        privacyDialogDetailPageAdapter$onBindViewHolder$1$1.$groupElement = privacyGroupElement;
        VarHandle.storeStoreFence();
        view.setOnClickListener(privacyDialogDetailPageAdapter$onBindViewHolder$1$1);
        ImageView iconView = viewHolder.getIconView();
        context.getClass();
        iconView.setImageDrawable(OplusQSPrivacyData.getDrawable(context, privacyGroupElement.getPermGroupName()));
        String string = context.getString(R.string.oplus_qs_privacy_sub_dialog_item_description);
        viewHolder.getPrivacyNameView().setText(privacyGroupElement.getPermGroupLabel());
        viewHolder.getPrivacyUseView().setText(string);
        viewHolder.getLabelContainer().setContentDescription(privacyGroupElement.getPermGroupLabel() + " " + string);
        if (i == getItemCount() - 1) {
            viewHolder.getDividerView().setVisibility(8);
        } else {
            viewHolder.getDividerView().setVisibility(0);
        }
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogPage
    public void onConfigurationChanged(View view, Configuration configuration) {
        Context context = view.getContext();
        Context contextCreateDarkColorContext = QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false));
        View viewFindViewById = view.findViewById(R.id.sub_dialog_header);
        if (viewFindViewById == null) {
            return;
        }
        ViewParent parent = viewFindViewById.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
        viewGroup.removeViewAt(iIndexOfChild);
        View viewInflate = LayoutInflater.from(contextCreateDarkColorContext).inflate(R.layout.oplus_qs_privacy_sub_dialog_header, viewGroup, false);
        viewGroup.addView(viewInflate, iIndexOfChild);
        ((ImageView) viewInflate.requireViewById(R.id.app_icon)).setImageDrawable(this.element.getAppIcon());
        ((TextView) viewInflate.requireViewById(R.id.app_name)).setText(context.getString(R.string.oplus_qs_privacy_sub_dialog_title, this.element.getApplicationName()));
        ViewGroup.LayoutParams layoutParams = view.requireViewById(R.id.text_container).getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.qs_privacy_sub_dialog_container_margin_top);
            marginLayoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.qs_privacy_sub_dialog_container_margin_bottom);
        }
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogPage
    public View onCreatePageView(Context context, ViewDialogNavigation viewDialogNavigation) throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false))).inflate(R.layout.oplus_qs_privacy_sub_dialog, (ViewGroup) null);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewInflate.requireViewById(R.id.text);
        cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        cOUIRecyclerView.setAdapter(this);
        this.differ.submitList(this.element.getPermGroupNames(), null);
        ((ImageView) viewInflate.requireViewById(R.id.app_icon)).setImageDrawable(this.element.getAppIcon());
        ((TextView) viewInflate.requireViewById(R.id.app_name)).setText(context.getString(R.string.oplus_qs_privacy_sub_dialog_title, this.element.getApplicationName()));
        COUIButton cOUIButton = (COUIButton) viewInflate.requireViewById(R.id.close_app);
        PrivacyDialogDetailPageAdapter$createPageView$1 privacyDialogDetailPageAdapter$createPageView$1 = new PrivacyDialogDetailPageAdapter$createPageView$1(0);
        privacyDialogDetailPageAdapter$createPageView$1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIButton.setOnClickListener(privacyDialogDetailPageAdapter$createPageView$1);
        COUIButton.MaterialEffectState materialEffectState = COUIButton.MaterialEffectState.FORCE_DISABLE;
        cOUIButton.setUseMaterialEffectAttr(materialEffectState);
        COUIButton cOUIButton2 = (COUIButton) viewInflate.requireViewById(R.id.privacy_manager);
        Intent navigationIntent = this.element.getNavigationIntent();
        if (!Intrinsics.areEqual(navigationIntent != null ? navigationIntent.getAction() : null, "android.intent.action.MANAGE_APP_PERMISSIONS")) {
            cOUIButton2.setText(context.getString(R.string.privacy_dialog_manage_service));
        }
        PrivacyDialogDetailPageAdapter$createPageView$1 privacyDialogDetailPageAdapter$createPageView$12 = new PrivacyDialogDetailPageAdapter$createPageView$1(1);
        privacyDialogDetailPageAdapter$createPageView$12.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIButton2.setOnClickListener(privacyDialogDetailPageAdapter$createPageView$12);
        cOUIButton2.setUseMaterialEffectAttr(materialEffectState);
        return viewInflate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        context.getClass();
        return new ViewHolder(LayoutInflater.from(QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false))).inflate(R.layout.oplus_qs_privacy_sub_dialog_item, viewGroup, false));
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogPage
    public /* bridge */ /* synthetic */ void updateConfiguration(View view, Configuration configuration) {
        super.updateConfiguration(view, configuration);
    }
}
