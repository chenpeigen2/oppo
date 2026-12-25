package com.oplus.systemui.biometrics.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.controls.management.StructureAdapter$StructureHolder$$ExternalSyntheticOutline0;
import com.coui.appcompat.itemview.COUIBaseListItemView;
import com.coui.appcompat.itemview.COUIBaseListItemViewHolder;
import com.oplus.systemui.biometrics.ui.binder.RowAction;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricFallbackListAdapter extends RecyclerView.Adapter {
    public static final Companion Companion = new Companion();
    public static final String FALLBACK_CREDENTIAL_BUTTON = "com.android.systemui:id/fallback_credential_button";
    public static final String MANAGE_IDENTITY_CHECK = "com.android.systemui:id/manage_identity_check";
    public static final String SYSUI_RES_PACKAGE_PREFIX = "com.android.systemui:id/";
    private final Spaghetti.Callback callback;
    private final List<OplusBiometricFallbackListRowModel> items = new ArrayList();
    private final PromptViewModel promptViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FallbackAccessibilityDelegate extends AccessibilityDelegateCompat {
        private final String resId;

        public FallbackAccessibilityDelegate(String str) {
            this.resId = str;
        }

        public final String getResId() {
            return this.resId;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setViewIdResourceName(this.resId);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Holder extends COUIBaseListItemViewHolder {
        private final COUIBaseListItemView root;

        public Holder(View view) {
            super(view);
            this.mCardType = 2;
            this.mDividerPadding = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.coui_preference_divider_default_horizontal_padding, view);
            this.mRootListItemView = view.findViewById(R.id.coui_preference);
            this.mListTitleView = (TextView) view.findViewById(android.R.id.title);
            this.root = (COUIBaseListItemView) view.findViewById(R.id.fallback_item_root);
        }

        public final void bind(OplusBiometricFallbackListRowModel oplusBiometricFallbackListRowModel) {
            COUIBaseListItemView cOUIBaseListItemView = this.root;
            cOUIBaseListItemView.setTitle(oplusBiometricFallbackListRowModel.getTitle());
            cOUIBaseListItemView.setItemEnabled(oplusBiometricFallbackListRowModel.getEnabled());
            cOUIBaseListItemView.setSummary(oplusBiometricFallbackListRowModel.getSubtitle());
            if (oplusBiometricFallbackListRowModel.getIconResId() != 0) {
                cOUIBaseListItemView.setIcon(cOUIBaseListItemView.getContext().getDrawable(oplusBiometricFallbackListRowModel.getIconResId()));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusBiometricFallbackListAdapter$onBindViewHolder$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Holder $holder;
        public /* synthetic */ OplusBiometricFallbackListRowModel $item;
        public /* synthetic */ OplusBiometricFallbackListAdapter this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.$item.getEnabled()) {
                RowAction action = this.$item.getAction();
                if (Intrinsics.areEqual(action, RowAction.UseCredential.INSTANCE)) {
                    this.this$0.promptViewModel.onSwitchToCredential();
                    this.this$0.callback.onUseDeviceCredential();
                } else if (Intrinsics.areEqual(action, RowAction.ManageIdentityCheck.INSTANCE)) {
                    this.this$0.promptViewModel.getPromptFallbackViewModel().manageIdentityCheck(this.$holder.itemView.getContext());
                    this.this$0.callback.onUserCanceled();
                } else if (action instanceof RowAction.FallbackOption) {
                    this.this$0.callback.onFallbackOptionPressed(((RowAction.FallbackOption) action).getIndex());
                } else {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                }
            }
        }
    }

    public OplusBiometricFallbackListAdapter(PromptViewModel promptViewModel, Spaghetti.Callback callback) {
        this.promptViewModel = promptViewModel;
        this.callback = callback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(Holder holder, int i) {
        if (holder != null) {
            holder.setCornerType(i != 0 ? i == getItemCount() - 1 ? 3 : 2 : 1);
        }
        OplusBiometricFallbackListRowModel oplusBiometricFallbackListRowModel = this.items.get(i);
        holder.bind(oplusBiometricFallbackListRowModel);
        View view = holder.itemView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$item = oplusBiometricFallbackListRowModel;
        anonymousClass1.this$0 = this;
        anonymousClass1.$holder = holder;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
        RowAction action = oplusBiometricFallbackListRowModel.getAction();
        if (Intrinsics.areEqual(action, RowAction.UseCredential.INSTANCE)) {
            ViewCompat.setAccessibilityDelegate(holder.itemView, new FallbackAccessibilityDelegate(FALLBACK_CREDENTIAL_BUTTON));
        } else if (Intrinsics.areEqual(action, RowAction.ManageIdentityCheck.INSTANCE)) {
            ViewCompat.setAccessibilityDelegate(holder.itemView, new FallbackAccessibilityDelegate(MANAGE_IDENTITY_CHECK));
        } else {
            if (action instanceof RowAction.FallbackOption) {
                return;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public Holder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.oplus_biometric_fallback_list_item, viewGroup, false);
        viewM.getClass();
        return new Holder(viewM);
    }

    public final void submitList(List<OplusBiometricFallbackListRowModel> list) {
        this.items.clear();
        this.items.addAll(list);
        notifyDataSetChanged();
    }
}
