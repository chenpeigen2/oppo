package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.ViewCompat;
import androidx.preference.ListPreferenceDialogFragmentCompat;
import com.android.systemui.R;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.version.COUIVersionUtil;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIActivityDialogFragment extends ListPreferenceDialogFragmentCompat {
    public int mClickedDialogEntryIndex;
    public AnonymousClass1 mDialog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIActivityDialogFragment$1, reason: invalid class name */
    public final class AnonymousClass1 extends AppCompatDialog {
        @Override // android.app.Dialog, android.view.Window.Callback
        public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
            if (menuItem.getItemId() != 16908332) {
                return super.onMenuItemSelected(i, menuItem);
            }
            dismiss();
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIActivityDialogFragment$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ COUIActivityDialogFragment this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.mDialog.dismiss();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIActivityDialogFragment$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ COUIActivityDialogFragment this$0;
        public /* synthetic */ AppBarLayout val$appbarLayout;
        public /* synthetic */ ListView val$list;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.isAdded()) {
                int dimensionPixelSize = this.this$0.getResources().getDimensionPixelSize(R.dimen.support_preference_listview_margin_top) + this.val$appbarLayout.getMeasuredHeight();
                View view = new View(this.val$appbarLayout.getContext());
                view.setVisibility(4);
                view.setLayoutParams(new AbsListView.LayoutParams(-1, dimensionPixelSize));
                this.val$list.addHeaderView(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public COUIActivityDialogPreference getListPreference() {
        return (COUIActivityDialogPreference) getPreference();
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) throws Resources.NotFoundException, ClassNotFoundException {
        int dimensionPixelSize;
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(getActivity(), R.style.Theme_COUI_ActivityDialog);
        this.mDialog = anonymousClass1;
        if (anonymousClass1.getWindow() != null) {
            Window window = anonymousClass1.getWindow();
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(1024);
            window.setStatusBarColor(0);
            int systemUiVisibility = decorView.getSystemUiVisibility();
            int oSVersionCode = COUIVersionUtil.getOSVersionCode();
            boolean z = getResources().getBoolean(R.bool.list_status_white_enabled);
            if (oSVersionCode >= 6 || oSVersionCode == 0) {
                window.addFlags(Integer.MIN_VALUE);
                decorView.setSystemUiVisibility(COUIDarkModeUtil.isNightMode(anonymousClass1.getContext()) ? systemUiVisibility & (-8209) : !z ? systemUiVisibility | 8192 : systemUiVisibility | 256);
            }
        }
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.coui_preference_listview, (ViewGroup) null);
        COUIToolbar cOUIToolbar = (COUIToolbar) viewInflate.findViewById(R.id.toolbar);
        cOUIToolbar.setNavigationIcon(cOUIToolbar.getContext().getDrawable(R.drawable.coui_back_arrow));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIToolbar.setNavigationOnClickListener(anonymousClass2);
        AppBarLayout appBarLayout = (AppBarLayout) viewInflate.findViewById(R.id.abl);
        final ListView listView = (ListView) viewInflate.findViewById(R.id.coui_preference_listview);
        View viewFindViewById = viewInflate.findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_dialog_preference_immersive)) {
            viewFindViewById.setVisibility(8);
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        listView.setNestedScrollingEnabled(true);
        Context context = appBarLayout.getContext();
        int identifier = context.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            try {
                dimensionPixelSize = context.getApplicationContext().getResources().getDimensionPixelSize(identifier);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            dimensionPixelSize = -1;
        }
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, dimensionPixelSize));
        appBarLayout.addView(imageView, 0, imageView.getLayoutParams());
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.val$appbarLayout = appBarLayout;
        anonymousClass3.val$list = listView;
        VarHandle.storeStoreFence();
        appBarLayout.post(anonymousClass3);
        if (getListPreference() != null) {
            this.mClickedDialogEntryIndex = getListPreference().findIndexOfValue(getListPreference().getValue());
            cOUIToolbar.setTitle(getListPreference().getDialogTitle());
            listView.setAdapter((ListAdapter) new ArrayAdapter(getActivity(), getListPreference().getEntries()) { // from class: com.coui.appcompat.preference.COUIActivityDialogFragment.4

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.coui.appcompat.preference.COUIActivityDialogFragment$4$1, reason: invalid class name */
                public final class AnonymousClass1 implements View.OnClickListener {
                    public /* synthetic */ AnonymousClass4 this$1;
                    public /* synthetic */ int val$position;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        COUIActivityDialogFragment cOUIActivityDialogFragment = COUIActivityDialogFragment.this;
                        cOUIActivityDialogFragment.mClickedDialogEntryIndex = this.val$position;
                        cOUIActivityDialogFragment.onClick(null, -1);
                        anonymousClass1.dismiss();
                    }
                }

                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public final long getItemId(int i) {
                    return i;
                }

                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public final View getView(int i, View view, ViewGroup viewGroup) {
                    View view2 = super.getView(i, view, viewGroup);
                    if (i == COUIActivityDialogFragment.this.mClickedDialogEntryIndex) {
                        ListView listView2 = listView;
                        listView2.setItemChecked(listView2.getHeaderViewsCount() + i, true);
                    }
                    View viewFindViewById2 = view2.findViewById(R.id.item_divider);
                    int count = getCount();
                    if (viewFindViewById2 != null) {
                        if (count == 1 || i == count - 1) {
                            viewFindViewById2.setVisibility(8);
                        } else {
                            viewFindViewById2.setVisibility(0);
                        }
                    }
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1();
                    anonymousClass12.this$1 = this;
                    anonymousClass12.val$position = i;
                    VarHandle.storeStoreFence();
                    view2.setOnClickListener(anonymousClass12);
                    COUICardListHelper.setItemCardBackground(COUICardListHelper.getPositionInGroup(COUIActivityDialogFragment.this.getListPreference().getEntries().length, i), view2);
                    return view2;
                }

                @Override // android.widget.BaseAdapter, android.widget.Adapter
                public final boolean hasStableIds() {
                    return true;
                }
            });
        }
        listView.setChoiceMode(1);
        anonymousClass1.setContentView(viewInflate);
        return anonymousClass1;
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public final void onDialogClosed(boolean z) {
        COUIActivityDialogPreference listPreference = getListPreference();
        if (!z || this.mClickedDialogEntryIndex < 0) {
            return;
        }
        String string = getListPreference().getEntryValues()[this.mClickedDialogEntryIndex].toString();
        if (listPreference.callChangeListener(string)) {
            listPreference.setValue(string);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (getPreference() == null) {
            dismissInternal(false, false, false);
        }
    }
}
