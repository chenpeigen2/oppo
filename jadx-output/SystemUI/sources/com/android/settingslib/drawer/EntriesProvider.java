package com.android.settingslib.drawer;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class EntriesProvider extends ContentProvider {
    public static final String EXTRA_ALERT_VALUE = "alert_value";
    public static final String EXTRA_ENTRY_DATA = "entry_data";
    public static final String EXTRA_SWITCH_CHECKED_STATE = "checked_state";

    @Deprecated
    public static final String EXTRA_SWITCH_DATA = "switch_data";
    public static final String EXTRA_SWITCH_SET_CHECKED_ERROR = "set_checked_error";
    public static final String EXTRA_SWITCH_SET_CHECKED_ERROR_MESSAGE = "set_checked_error_message";
    public static final String METHOD_GET_ALERT = "getAlert";
    public static final String METHOD_GET_DYNAMIC_SUMMARY = "getDynamicSummary";
    public static final String METHOD_GET_DYNAMIC_TITLE = "getDynamicTitle";
    public static final String METHOD_GET_ENTRY_DATA = "getEntryData";
    public static final String METHOD_GET_PROVIDER_ICON = "getProviderIcon";

    @Deprecated
    public static final String METHOD_GET_SWITCH_DATA = "getSwitchData";
    public static final String METHOD_IS_CHECKED = "isChecked";
    public static final String METHOD_ON_CHECKED_CHANGED = "onCheckedChanged";
    private static final String TAG = "EntriesProvider";
    private String mAuthority;
    private final Map<String, EntryController> mControllerMap = new LinkedHashMap();
    private final List<Bundle> mEntryDataList = new ArrayList();

    private Bundle onSwitchCheckedChanged(boolean z, ProviderSwitch providerSwitch) {
        ((SwitchController) providerSwitch).onCheckedChanged(z);
        Bundle bundle = new Bundle();
        bundle.putBoolean(EXTRA_SWITCH_SET_CHECKED_ERROR, false);
        return bundle;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        String str = providerInfo.authority;
        this.mAuthority = str;
        Log.i(TAG, str);
        super.attachInfo(context, providerInfo);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        String string = bundle != null ? bundle.getString("com.android.settings.keyhint") : null;
        if (!TextUtils.isEmpty(string)) {
            EntryController entryController = this.mControllerMap.get(string);
            if (entryController != 0) {
                str.getClass();
                switch (str) {
                    case "onCheckedChanged":
                        if (entryController instanceof ProviderSwitch) {
                            return onSwitchCheckedChanged(bundle.getBoolean(EXTRA_SWITCH_CHECKED_STATE), (ProviderSwitch) entryController);
                        }
                        break;
                    case "getSwitchData":
                    case "getEntryData":
                        return entryController.getBundle();
                    case "isChecked":
                        if (entryController instanceof ProviderSwitch) {
                            bundle2.putBoolean(EXTRA_SWITCH_CHECKED_STATE, ((SwitchController) ((ProviderSwitch) entryController)).isChecked());
                            return bundle2;
                        }
                        break;
                }
            }
        } else {
            str.getClass();
            if (str.equals(METHOD_GET_SWITCH_DATA)) {
                bundle2.putParcelableList(EXTRA_SWITCH_DATA, this.mEntryDataList);
                return bundle2;
            }
            if (str.equals(METHOD_GET_ENTRY_DATA)) {
                bundle2.putParcelableList(EXTRA_ENTRY_DATA, this.mEntryDataList);
                return bundle2;
            }
        }
        return null;
    }

    public abstract List<? extends EntryController> createEntryControllers();

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    public EntryController getController(String str) {
        return this.mControllerMap.get(str);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        List<? extends EntryController> listCreateEntryControllers = createEntryControllers();
        if (listCreateEntryControllers == null || listCreateEntryControllers.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1();
            return false;
        }
        for (EntryController entryController : listCreateEntryControllers) {
            String key = entryController.getKey();
            if (TextUtils.isEmpty(key)) {
                ViewKt$$ExternalSyntheticBUOutline0.m("Entry key cannot be null: ".concat(entryController.getClass().getSimpleName()));
                return false;
            }
            if (this.mControllerMap.containsKey(key)) {
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Entry key ", key, " is duplicated by: ");
                sbM.append(entryController.getClass().getSimpleName());
                throw new IllegalArgumentException(sbM.toString());
            }
            entryController.setAuthority(this.mAuthority);
            this.mControllerMap.put(key, entryController);
            this.mEntryDataList.add(entryController.getBundle());
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }
}
