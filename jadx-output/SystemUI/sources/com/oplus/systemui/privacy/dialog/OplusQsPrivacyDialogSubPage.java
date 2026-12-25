package com.oplus.systemui.privacy.dialog;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.systemui.R;
import com.coui.appcompat.button.COUIButton;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.widget.MaxHeightAndWidthLinearLayout;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsPrivacyDialogSubPage extends OplusQSPrivacyDialogPage {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QsPrivacyDialogSubPage";
    private COUIButton closeAppButton;
    private QSPrivacyDialogElement privacyElement;
    private final OplusQSPrivacyDialogSubPageAdapter privacyListAdapter;
    private COUIButton privacyManagerButton;
    private MaxHeightAndWidthLinearLayout recyclerViewContainer;
    private View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsPrivacyDialogSubPage(Context context, OplusQSPrivacyDialogController oplusQSPrivacyDialogController, QSPrivacyDialogElement qSPrivacyDialogElement) {
        super(context, oplusQSPrivacyDialogController);
        this.privacyElement = qSPrivacyDialogElement;
        this.privacyListAdapter = new OplusQSPrivacyDialogSubPageAdapter(oplusQSPrivacyDialogController.getCallBack());
    }

    public final QSPrivacyDialogElement getPrivacyElement() {
        return this.privacyElement;
    }

    @Override // com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogPage, com.oplus.systemui.media.output.page.IOplusPage
    public View getView() throws Resources.NotFoundException {
        View viewInflate = this.view;
        if (viewInflate == null) {
            int i = 0;
            viewInflate = LayoutInflater.from(QsColorUtil.createDarkColorContext(getContext(), QsColorUtil.isNeedDarkThemeColor(getContext(), false))).inflate(R.layout.oplus_qs_privacy_sub_dialog, (ViewGroup) null);
            this.recyclerViewContainer = (MaxHeightAndWidthLinearLayout) viewInflate.requireViewById(R.id.text_container);
            COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewInflate.requireViewById(R.id.text);
            cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            this.privacyListAdapter.setData(this.privacyElement.getPermGroupNames());
            cOUIRecyclerView.setAdapter(this.privacyListAdapter);
            if (this.privacyListAdapter.getItemCount() == 0) {
                cOUIRecyclerView.setVisibility(8);
            } else {
                cOUIRecyclerView.setVisibility(0);
            }
            ((ImageView) viewInflate.requireViewById(R.id.app_icon)).setImageDrawable(this.privacyElement.getAppIcon());
            ((TextView) viewInflate.requireViewById(R.id.app_name)).setText(getContext().getString(R.string.oplus_qs_privacy_sub_dialog_title, this.privacyElement.getApplicationName()));
            COUIButton cOUIButton = (COUIButton) viewInflate.requireViewById(R.id.close_app);
            this.closeAppButton = cOUIButton;
            if (cOUIButton != null) {
                OplusQsPrivacyDialogSubPage$createPageView$1 oplusQsPrivacyDialogSubPage$createPageView$1 = new OplusQsPrivacyDialogSubPage$createPageView$1(i);
                oplusQsPrivacyDialogSubPage$createPageView$1.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIButton.setOnClickListener(oplusQsPrivacyDialogSubPage$createPageView$1);
            }
            COUIButton cOUIButton2 = this.closeAppButton;
            COUIButton.MaterialEffectState materialEffectState = COUIButton.MaterialEffectState.FORCE_DISABLE;
            if (cOUIButton2 != null) {
                cOUIButton2.setUseMaterialEffectAttr(materialEffectState);
            }
            COUIButton cOUIButton3 = (COUIButton) viewInflate.requireViewById(R.id.privacy_manager);
            this.privacyManagerButton = cOUIButton3;
            if (cOUIButton3 != null) {
                OplusQsPrivacyDialogSubPage$createPageView$1 oplusQsPrivacyDialogSubPage$createPageView$12 = new OplusQsPrivacyDialogSubPage$createPageView$1(1);
                oplusQsPrivacyDialogSubPage$createPageView$12.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIButton3.setOnClickListener(oplusQsPrivacyDialogSubPage$createPageView$12);
            }
            COUIButton cOUIButton4 = this.privacyManagerButton;
            if (cOUIButton4 != null) {
                cOUIButton4.setUseMaterialEffectAttr(materialEffectState);
            }
            Intent navigationIntent = this.privacyElement.getNavigationIntent();
            if (!Intrinsics.areEqual(navigationIntent != null ? navigationIntent.getAction() : null, "android.intent.action.MANAGE_APP_PERMISSIONS")) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "isService, change privacyManagerButton text", null, 8);
                COUIButton cOUIButton5 = this.privacyManagerButton;
                if (cOUIButton5 != null) {
                    cOUIButton5.setText(getContext().getString(R.string.privacy_dialog_manage_service));
                }
            }
            this.view = viewInflate;
        }
        return viewInflate;
    }

    @Override // com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogPage
    public void onConfigChanged(Configuration configuration) {
        View viewFindViewById;
        super.onConfigChanged(configuration);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QsPrivacyDialogSubPage-->onConfigChanged");
        }
        Context contextCreateDarkColorContext = QsColorUtil.createDarkColorContext(getContext(), QsColorUtil.isNeedDarkThemeColor(getContext(), false));
        View view = this.view;
        if (view == null || (viewFindViewById = view.findViewById(R.id.sub_dialog_header)) == null) {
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
        ((ImageView) viewInflate.requireViewById(R.id.app_icon)).setImageDrawable(this.privacyElement.getAppIcon());
        ((TextView) viewInflate.requireViewById(R.id.app_name)).setText(getContext().getString(R.string.oplus_qs_privacy_sub_dialog_title, this.privacyElement.getApplicationName()));
        MaxHeightAndWidthLinearLayout maxHeightAndWidthLinearLayout = this.recyclerViewContainer;
        Object layoutParams = maxHeightAndWidthLinearLayout != null ? maxHeightAndWidthLinearLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.qs_privacy_sub_dialog_container_margin_top);
            marginLayoutParams.bottomMargin = getContext().getResources().getDimensionPixelSize(R.dimen.qs_privacy_sub_dialog_container_margin_bottom);
        }
    }

    public final void setPrivacyElement(QSPrivacyDialogElement qSPrivacyDialogElement) {
        this.privacyElement = qSPrivacyDialogElement;
    }

    public final void updateData(QSPrivacyDialogElement qSPrivacyDialogElement) {
        this.privacyElement = qSPrivacyDialogElement;
    }
}
