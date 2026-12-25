package com.android.settingslib.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListSwitcherDialogFragment extends DialogFragment {
    private static final String ARG_KEY = "key";
    public static final Companion Companion = new Companion();
    public ListSwitcherViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ListSwitcherDialogFragment newInstance(String str) {
            ListSwitcherDialogFragment listSwitcherDialogFragment = new ListSwitcherDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key", str);
            listSwitcherDialogFragment.setArguments(bundle);
            return listSwitcherDialogFragment;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ItemAdapter extends RecyclerView.Adapter {
        private final Context context;
        private final Function1 itemListener;
        private final List<ListDialogItemInfo> items;
        public final int listItemStartEndPadding;

        public ItemAdapter(Context context, List<ListDialogItemInfo> list, Function1 function1) {
            this.context = context;
            this.items = list;
            this.itemListener = function1;
            this.listItemStartEndPadding = context.getResources().getDimensionPixelSize(R.dimen.settingslib_expressive_space_medium1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.items.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ItemViewHolder itemViewHolder, int i) {
            itemViewHolder.bind(this.items.get(i), this.itemListener);
            View view = itemViewHolder.itemView;
            view.setBackgroundResource(getItemCount() == 1 ? R.drawable.settingslib_round_background : i == 0 ? R.drawable.settingslib_round_background_top : i == getItemCount() - 1 ? R.drawable.settingslib_round_background_bottom : R.drawable.settingslib_round_background_center);
            int paddingTop = view.getPaddingTop();
            int paddingBottom = view.getPaddingBottom();
            int i2 = this.listItemStartEndPadding;
            view.setPaddingRelative(i2, paddingTop, i2, paddingBottom);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View viewInflate = LayoutInflater.from(this.context).inflate(com.android.settingslib.widget.preference.switcher.R.layout.list_dialog_item, viewGroup, false);
            viewInflate.getClass();
            return new ItemViewHolder(viewInflate);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ItemViewHolder extends RecyclerView.ViewHolder {
        private final ImageView iconView;
        private final TextView summaryView;
        private final TextView titleView;

        public ItemViewHolder(View view) {
            super(view);
            this.iconView = (ImageView) view.findViewById(com.android.settingslib.widget.preference.switcher.R.id.item_icon);
            this.titleView = (TextView) view.findViewById(com.android.settingslib.widget.preference.switcher.R.id.item_title);
            this.summaryView = (TextView) view.findViewById(com.android.settingslib.widget.preference.switcher.R.id.item_summary);
        }

        public final void bind(ListDialogItemInfo listDialogItemInfo, Function1 function1) {
            this.titleView.setText(listDialogItemInfo.getTitle());
            this.summaryView.setText(listDialogItemInfo.getSummary());
            ListDialogIconUtilsKt.setCircularIcon(this.iconView, listDialogItemInfo.getIcon());
            View view = this.itemView;
            ListSwitcherDialogFragment$ItemViewHolder$bind$1 listSwitcherDialogFragment$ItemViewHolder$bind$1 = new ListSwitcherDialogFragment$ItemViewHolder$bind$1();
            listSwitcherDialogFragment$ItemViewHolder$bind$1.$itemListener = function1;
            listSwitcherDialogFragment$ItemViewHolder$bind$1.$item = listDialogItemInfo;
            VarHandle.storeStoreFence();
            view.setOnClickListener(listSwitcherDialogFragment$ItemViewHolder$bind$1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.ListSwitcherDialogFragment$onCreateDialog$5, reason: invalid class name */
    public final class AnonymousClass5 extends RecyclerView.ItemDecoration {
        public /* synthetic */ int $spaceSize;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i = this.$spaceSize;
            if (recyclerView.getChildAdapterPosition(view) != 0) {
                rect.top = i;
            }
            rect.left = 0;
            rect.right = 0;
            rect.bottom = 0;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.viewModel = (ListSwitcherViewModel) new ViewModelProvider(requireActivity()).get(ListSwitcherViewModel.class);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) throws Resources.NotFoundException {
        Context contextRequireContext = requireContext();
        View viewInflate = LayoutInflater.from(contextRequireContext).inflate(com.android.settingslib.widget.preference.switcher.R.layout.list_switcher_dialog, (ViewGroup) new FrameLayout(contextRequireContext), false);
        View viewFindViewById = viewInflate.findViewById(com.android.settingslib.widget.preference.switcher.R.id.item_list_wrapper);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.matchConstraintMaxHeight = (int) (requireActivity().getWindowManager().getCurrentWindowMetrics().getBounds().height() * 0.6f);
        viewFindViewById.setLayoutParams(layoutParams);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.android.settingslib.widget.preference.switcher.R.id.item_list);
        TextView textView = (TextView) viewInflate.findViewById(com.android.settingslib.widget.preference.switcher.R.id.dialog_title);
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.android.settingslib.widget.preference.switcher.R.id.dialog_button);
        ListSwitcherViewModel listSwitcherViewModel = this.viewModel;
        if (listSwitcherViewModel == null) {
            listSwitcherViewModel = null;
        }
        String dialogTitle = listSwitcherViewModel.getDialogTitle();
        if (dialogTitle != null) {
            textView.setText(dialogTitle);
            textView.setVisibility(0);
        }
        ListSwitcherViewModel listSwitcherViewModel2 = this.viewModel;
        if (listSwitcherViewModel2 == null) {
            listSwitcherViewModel2 = null;
        }
        String dialogButtonText = listSwitcherViewModel2.getDialogButtonText();
        if (dialogButtonText != null) {
            materialButton.setText(dialogButtonText);
            materialButton.setVisibility(0);
            ListSwitcherDialogFragment$onCreateDialog$2$1 listSwitcherDialogFragment$onCreateDialog$2$1 = new ListSwitcherDialogFragment$onCreateDialog$2$1();
            listSwitcherDialogFragment$onCreateDialog$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            materialButton.setOnClickListener(listSwitcherDialogFragment$onCreateDialog$2$1);
        }
        ListSwitcherViewModel listSwitcherViewModel3 = this.viewModel;
        if (listSwitcherViewModel3 == null) {
            listSwitcherViewModel3 = null;
        }
        Drawable dialogButtonIcon = listSwitcherViewModel3.getDialogButtonIcon();
        if (dialogButtonIcon != null) {
            materialButton.setCompoundDrawablesRelativeWithIntrinsicBounds(dialogButtonIcon, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(contextRequireContext));
        ListSwitcherViewModel listSwitcherViewModel4 = this.viewModel;
        List<ListDialogItemInfo> items = (listSwitcherViewModel4 != null ? listSwitcherViewModel4 : null).getItems();
        if (items == null) {
            items = CollectionsKt__CollectionsKt.emptyList();
        }
        ListSwitcherDialogFragment$$ExternalSyntheticLambda0 listSwitcherDialogFragment$$ExternalSyntheticLambda0 = new ListSwitcherDialogFragment$$ExternalSyntheticLambda0();
        listSwitcherDialogFragment$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        recyclerView.setAdapter(new ItemAdapter(contextRequireContext, items, listSwitcherDialogFragment$$ExternalSyntheticLambda0));
        int dimensionPixelSize = contextRequireContext.getResources().getDimensionPixelSize(R.dimen.settingslib_expressive_space_extrasmall1);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.$spaceSize = dimensionPixelSize;
        VarHandle.storeStoreFence();
        recyclerView.addItemDecoration(anonymousClass5);
        return new AlertDialog.Builder(contextRequireContext).setView(viewInflate).create();
    }
}
