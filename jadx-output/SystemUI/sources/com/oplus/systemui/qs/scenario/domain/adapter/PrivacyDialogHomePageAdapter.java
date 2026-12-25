package com.oplus.systemui.qs.scenario.domain.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.systemui.privacy.dialog.QSPrivacyDialogElement;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.scenario.domain.adapter.PrivacyDialogDetailPageAdapter;
import com.oplus.systemui.qs.scenario.domain.model.PrivacyViewDialogNavigation;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrivacyDialogHomePageAdapter extends RecyclerView.Adapter {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PrivacyDialogHomePageAdapter";
    private final View.OnClickListener clickListener;
    private final PrivacyDialogDetailPageAdapter.Factory detailPageAdapterFactory;
    private final List<QSPrivacyDialogElement> initElementList;
    private final PrivacyViewDialogNavigation navigation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        PrivacyDialogHomePageAdapter create(PrivacyViewDialogNavigation privacyViewDialogNavigation, List<QSPrivacyDialogElement> list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView appIconView;
        private FrameLayout appLabelGroup;
        private final View dividerView;
        private LinearLayout privacyIconGroup;

        public ViewHolder(View view) {
            super(view);
            this.appIconView = (ImageView) view.requireViewById(R.id.appIcon);
            this.dividerView = view.requireViewById(R.id.divider);
            this.appLabelGroup = (FrameLayout) view.requireViewById(R.id.app_label_container);
            this.privacyIconGroup = (LinearLayout) view.requireViewById(R.id.permIcons);
        }

        public final ImageView getAppIconView() {
            return this.appIconView;
        }

        public final FrameLayout getAppLabelGroup() {
            return this.appLabelGroup;
        }

        public final View getDividerView() {
            return this.dividerView;
        }

        public final LinearLayout getPrivacyIconGroup() {
            return this.privacyIconGroup;
        }

        public final void setAppLabelGroup(FrameLayout frameLayout) {
            this.appLabelGroup = frameLayout;
        }

        public final void setPrivacyIconGroup(LinearLayout linearLayout) {
            this.privacyIconGroup = linearLayout;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.scenario.domain.adapter.PrivacyDialogHomePageAdapter$createPageView$1, reason: invalid class name */
    public final class AnonymousClass1 extends LinearLayoutManager {
        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollHorizontally() {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollVertically() {
            return false;
        }
    }

    public PrivacyDialogHomePageAdapter(PrivacyViewDialogNavigation privacyViewDialogNavigation, List<QSPrivacyDialogElement> list, PrivacyDialogDetailPageAdapter.Factory factory) {
        this.navigation = privacyViewDialogNavigation;
        this.initElementList = list;
        this.detailPageAdapterFactory = factory;
        PrivacyDialogHomePageAdapter$clickListener$1 privacyDialogHomePageAdapter$clickListener$1 = new PrivacyDialogHomePageAdapter$clickListener$1();
        privacyDialogHomePageAdapter$clickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.clickListener = privacyDialogHomePageAdapter$clickListener$1;
    }

    public final View createPageView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.sep_qs_privacy_home_apge, (ViewGroup) null);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewInflate.requireViewById(R.id.privacy_list);
        cOUIRecyclerView.setLayoutManager(new AnonymousClass1(context));
        cOUIRecyclerView.setOverScrollMode(0);
        cOUIRecyclerView.setItemAnimator(null);
        cOUIRecyclerView.setAdapter(this);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "createPageView: " + this.initElementList, null, 8);
        return viewInflate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.initElementList.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005e  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindViewHolder(com.oplus.systemui.qs.scenario.domain.adapter.PrivacyDialogHomePageAdapter.ViewHolder r12, int r13) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.scenario.domain.adapter.PrivacyDialogHomePageAdapter.onBindViewHolder(com.oplus.systemui.qs.scenario.domain.adapter.PrivacyDialogHomePageAdapter$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        context.getClass();
        return new ViewHolder(LayoutInflater.from(QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false))).inflate(R.layout.oplus_qs_privacy_dialog_item, viewGroup, false));
    }
}
