package com.android.settingslib.widget;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListSwitcherViewModel extends ViewModel {
    private final MutableLiveData _onItemSelected;
    private final Map<String, Function0> dialogButtonClickedCallbacks;
    private Drawable dialogButtonIcon;
    private String dialogButtonText;
    private String dialogTitle;
    private List<ListDialogItemInfo> items;
    private final LiveData onItemSelected;
    private String preferenceKey;

    public ListSwitcherViewModel() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._onItemSelected = mutableLiveData;
        this.onItemSelected = mutableLiveData;
        this.dialogButtonClickedCallbacks = new LinkedHashMap();
    }

    public final Drawable getDialogButtonIcon() {
        return this.dialogButtonIcon;
    }

    public final String getDialogButtonText() {
        return this.dialogButtonText;
    }

    public final String getDialogTitle() {
        return this.dialogTitle;
    }

    public final List<ListDialogItemInfo> getItems() {
        return this.items;
    }

    public final LiveData getOnItemSelected() {
        return this.onItemSelected;
    }

    public final String getPreferenceKey() {
        return this.preferenceKey;
    }

    public final void onDialogButtonClicked() {
        Function0 function0;
        String str = this.preferenceKey;
        if (str == null || (function0 = this.dialogButtonClickedCallbacks.get(str)) == null) {
            return;
        }
        function0.invoke();
    }

    public final void onItemSelected(ListDialogItemInfo listDialogItemInfo) {
        String str = this.preferenceKey;
        if (str != null) {
            this._onItemSelected.setValue(new Pair(str, listDialogItemInfo));
        }
    }

    public final void registerOnDialogButtonClickedCallback(String str, Function0 function0) {
        this.dialogButtonClickedCallbacks.put(str, function0);
    }

    public final void setDialogButtonIcon(Drawable drawable) {
        this.dialogButtonIcon = drawable;
    }

    public final void setDialogButtonText(String str) {
        this.dialogButtonText = str;
    }

    public final void setDialogTitle(String str) {
        this.dialogTitle = str;
    }

    public final void setItems(List<ListDialogItemInfo> list) {
        this.items = list;
    }

    public final void setPreferenceKey(String str) {
        this.preferenceKey = str;
    }

    public final void unregisterOnDialogButtonClickedCallback(String str) {
        this.dialogButtonClickedCallbacks.remove(str);
    }
}
