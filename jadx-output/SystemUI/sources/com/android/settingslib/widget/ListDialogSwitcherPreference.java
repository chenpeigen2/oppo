package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.preference.Preference;
import androidx.preference.PreferenceManager;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListDialogSwitcherPreference extends Preference implements FragmentAttachablePreference {
    private ListDialogItemInfo currentItem;
    private Drawable defaultIcon;
    private String defaultSummary;
    private String defaultTitle;
    private Drawable dialogButtonIcon;
    private String dialogButtonText;
    private String dialogTitle;
    private List<ListDialogItemInfo> items;
    private Function0 onDialogButtonClicked;
    private Function1 onItemSelectedListener;
    public ListSwitcherViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.ListDialogSwitcherPreference$initialize$1, reason: invalid class name */
    public final class AnonymousClass1 implements Observer {
        public /* synthetic */ ListDialogSwitcherPreference this$0;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            Pair pair = (Pair) obj;
            String str = (String) pair.component1();
            ListDialogItemInfo listDialogItemInfo = (ListDialogItemInfo) pair.component2();
            ListDialogSwitcherPreference listDialogSwitcherPreference = this.this$0;
            if (Intrinsics.areEqual(str, listDialogSwitcherPreference.getKey())) {
                listDialogSwitcherPreference.onItemSelected(listDialogItemInfo);
                Function1 onItemSelectedListener = listDialogSwitcherPreference.getOnItemSelectedListener();
                if (onItemSelectedListener != null) {
                    onItemSelectedListener.invoke(listDialogItemInfo);
                }
            }
        }
    }

    public ListDialogSwitcherPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.items = CollectionsKt__CollectionsKt.emptyList();
        setLayoutResource(SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_preference : R.layout.settingslib_preference);
        setPersistent(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.android.settingslib.widget.preference.switcher.R.styleable.ListDialogSwitcherPreference, 0, 0);
        this.dialogTitle = typedArrayObtainStyledAttributes.getString(com.android.settingslib.widget.preference.switcher.R.styleable.ListDialogSwitcherPreference_dialogTitle);
        this.dialogButtonText = typedArrayObtainStyledAttributes.getString(com.android.settingslib.widget.preference.switcher.R.styleable.ListDialogSwitcherPreference_dialogButtonText);
        this.defaultTitle = typedArrayObtainStyledAttributes.getString(com.android.settingslib.widget.preference.switcher.R.styleable.ListDialogSwitcherPreference_defaultTitle);
        this.defaultSummary = typedArrayObtainStyledAttributes.getString(com.android.settingslib.widget.preference.switcher.R.styleable.ListDialogSwitcherPreference_defaultSummary);
        this.defaultIcon = typedArrayObtainStyledAttributes.getDrawable(com.android.settingslib.widget.preference.switcher.R.styleable.ListDialogSwitcherPreference_defaultIcon);
        typedArrayObtainStyledAttributes.recycle();
        updatePreferenceView();
    }

    private final void setCurrentItem(ListDialogItemInfo listDialogItemInfo) {
        if (Intrinsics.areEqual(this.currentItem, listDialogItemInfo)) {
            return;
        }
        this.currentItem = listDialogItemInfo;
        updatePreferenceView();
    }

    @Override // com.android.settingslib.widget.FragmentAttachablePreference
    public void displayCustomDialog(Fragment fragment, String str) {
        ListSwitcherDialogFragment.Companion.newInstance(str).show(fragment.getParentFragmentManager(), str);
    }

    public final ListDialogItemInfo getCurrentItem() {
        return this.currentItem;
    }

    public final List<ListDialogItemInfo> getItems() {
        return this.items;
    }

    public final Function1 getOnItemSelectedListener() {
        return this.onItemSelectedListener;
    }

    public final void initialize(LifecycleOwner lifecycleOwner) {
        Context context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("ListDialogSwitcherPreference must be used within a FragmentActivity context.");
            return;
        }
        ListSwitcherViewModel listSwitcherViewModel = (ListSwitcherViewModel) new ViewModelProvider(fragmentActivity).get(ListSwitcherViewModel.class);
        this.viewModel = listSwitcherViewModel;
        if (listSwitcherViewModel == null) {
            listSwitcherViewModel = null;
        }
        LiveData onItemSelected = listSwitcherViewModel.getOnItemSelected();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        onItemSelected.observe(lifecycleOwner, anonymousClass1);
        Function0 function0 = this.onDialogButtonClicked;
        if (function0 != null) {
            ListSwitcherViewModel listSwitcherViewModel2 = this.viewModel;
            (listSwitcherViewModel2 != null ? listSwitcherViewModel2 : null).registerOnDialogButtonClickedCallback(getKey(), function0);
        }
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        ImageView imageView = (ImageView) preferenceViewHolder.itemView.findViewById(android.R.id.icon);
        if ((imageView != null ? imageView.getDrawable() : null) != null) {
            ListDialogIconUtilsKt.setCircularIcon(imageView, imageView.getDrawable());
        }
    }

    @Override // androidx.preference.Preference
    public final void onClick() {
        Context context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("ListDialogSwitcherPreference must be used within a FragmentActivity context to show the dialog.");
            return;
        }
        ListSwitcherViewModel listSwitcherViewModel = (ListSwitcherViewModel) new ViewModelProvider(fragmentActivity).get(ListSwitcherViewModel.class);
        listSwitcherViewModel.setItems(this.items);
        listSwitcherViewModel.setDialogTitle(this.dialogTitle);
        listSwitcherViewModel.setDialogButtonText(this.dialogButtonText);
        listSwitcherViewModel.setDialogButtonIcon(this.dialogButtonIcon);
        listSwitcherViewModel.setPreferenceKey(getKey());
        PreferenceManager.OnDisplayPreferenceDialogListener onDisplayPreferenceDialogListener = getPreferenceManager().mOnDisplayPreferenceDialogListener;
        if (onDisplayPreferenceDialogListener != null) {
            onDisplayPreferenceDialogListener.onDisplayPreferenceDialog(this);
        }
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        unregisterDependency();
        ListSwitcherViewModel listSwitcherViewModel = this.viewModel;
        if (listSwitcherViewModel != null) {
            if (listSwitcherViewModel == null) {
                listSwitcherViewModel = null;
            }
            listSwitcherViewModel.unregisterOnDialogButtonClickedCallback(getKey());
        }
    }

    @Override // com.android.settingslib.widget.FragmentAttachablePreference
    public void onFragmentViewCreated(LifecycleOwner lifecycleOwner) {
        initialize(lifecycleOwner);
    }

    @Override // androidx.preference.Preference
    public Object onGetDefaultValue(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    public final void onItemSelected(ListDialogItemInfo listDialogItemInfo) {
        setCurrentItem(listDialogItemInfo);
        persistString(listDialogItemInfo.getId());
    }

    @Override // androidx.preference.Preference
    public void onSetInitialValue(Object obj) {
        restoreSelectedItem(getPersistedString(obj instanceof String ? (String) obj : null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void restoreSelectedItem(String str) {
        ListDialogItemInfo listDialogItemInfo = null;
        if (str != null && str.length() != 0) {
            Iterator<T> it = this.items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((ListDialogItemInfo) next).getId(), str)) {
                    listDialogItemInfo = next;
                    break;
                }
            }
            listDialogItemInfo = listDialogItemInfo;
        }
        setCurrentItem(listDialogItemInfo);
        updatePreferenceView();
    }

    public final void setDialogButton(String str, Drawable drawable, Function0 function0) {
        this.dialogButtonText = str;
        this.dialogButtonIcon = drawable;
        this.onDialogButtonClicked = function0;
    }

    public final void setDialogTitle(String str) {
        this.dialogTitle = str;
    }

    public final void setItems(List<ListDialogItemInfo> list) {
        this.items = list;
        restoreSelectedItem(getPersistedString(null));
    }

    public final void setOnItemSelectedListener(Function1 function1) {
        this.onItemSelectedListener = function1;
    }

    public final void updatePreferenceView() {
        String title;
        String summary;
        ListDialogItemInfo listDialogItemInfo = this.currentItem;
        if (listDialogItemInfo == null || (title = listDialogItemInfo.getTitle()) == null) {
            title = this.defaultTitle;
        }
        setTitle(title);
        ListDialogItemInfo listDialogItemInfo2 = this.currentItem;
        if (listDialogItemInfo2 == null || (summary = listDialogItemInfo2.getSummary()) == null) {
            summary = this.defaultSummary;
        }
        setSummary(summary);
        ListDialogItemInfo listDialogItemInfo3 = this.currentItem;
        setIcon(listDialogItemInfo3 != null ? listDialogItemInfo3 != null ? listDialogItemInfo3.getIcon() : null : this.defaultIcon);
        notifyChanged();
    }

    public final void setDialogButton(Function0 function0) {
        this.onDialogButtonClicked = function0;
    }

    public ListDialogSwitcherPreference(Context context) {
        this(context, null);
    }
}
