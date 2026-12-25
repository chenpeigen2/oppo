package com.android.settingslib.inputmethod;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InputMethodSettingValuesWrapper {
    public final ContentResolver mContentResolver;
    public final ArrayList mMethodList;
    public static final Object sInstanceMapLock = new Object();
    public static final SparseArray sInstanceMap = new SparseArray();

    public InputMethodSettingValuesWrapper(Context context) {
        ArrayList arrayList = new ArrayList();
        this.mMethodList = arrayList;
        ContentResolver contentResolver = context.getContentResolver();
        this.mContentResolver = contentResolver;
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService(InputMethodManager.class);
        arrayList.clear();
        List inputMethodListAsUser = inputMethodManager.getInputMethodListAsUser(contentResolver.getUserId(), 1);
        for (int i = 0; i < inputMethodListAsUser.size(); i++) {
            InputMethodInfo inputMethodInfo = (InputMethodInfo) inputMethodListAsUser.get(i);
            if (!inputMethodInfo.isVirtualDeviceOnly()) {
                this.mMethodList.add(inputMethodInfo);
            }
        }
    }

    private ArrayList<InputMethodInfo> getEnabledInputMethodList() {
        ContentResolver contentResolver = this.mContentResolver;
        TextUtils.SimpleStringSplitter simpleStringSplitter = InputMethodAndSubtypeUtil.sStringInputMethodSplitter;
        String string = Settings.Secure.getString(contentResolver, "enabled_input_methods");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(string)) {
            InputMethodAndSubtypeUtil.sStringInputMethodSplitter.setString(string);
            while (true) {
                TextUtils.SimpleStringSplitter simpleStringSplitter2 = InputMethodAndSubtypeUtil.sStringInputMethodSplitter;
                if (!simpleStringSplitter2.hasNext()) {
                    break;
                }
                String next = simpleStringSplitter2.next();
                TextUtils.SimpleStringSplitter simpleStringSplitter3 = InputMethodAndSubtypeUtil.sStringInputMethodSubtypeSplitter;
                simpleStringSplitter3.setString(next);
                if (simpleStringSplitter3.hasNext()) {
                    HashSet hashSet = new HashSet();
                    String next2 = simpleStringSplitter3.next();
                    while (true) {
                        TextUtils.SimpleStringSplitter simpleStringSplitter4 = InputMethodAndSubtypeUtil.sStringInputMethodSubtypeSplitter;
                        if (!simpleStringSplitter4.hasNext()) {
                            break;
                        }
                        hashSet.add(simpleStringSplitter4.next());
                    }
                    map.put(next2, hashSet);
                }
            }
        }
        ArrayList<InputMethodInfo> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.mMethodList;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            InputMethodInfo inputMethodInfo = (InputMethodInfo) obj;
            if (map.keySet().contains(inputMethodInfo.getId())) {
                arrayList.add(inputMethodInfo);
            }
        }
        return arrayList;
    }

    private int getEnabledValidNonAuxAsciiCapableImeCount() {
        ArrayList<InputMethodInfo> enabledInputMethodList = getEnabledInputMethodList();
        int size = enabledInputMethodList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            InputMethodInfo inputMethodInfo = enabledInputMethodList.get(i2);
            i2++;
            if (InputMethodAndSubtypeUtil.isValidNonAuxAsciiCapableIme(inputMethodInfo)) {
                i++;
            }
        }
        if (i == 0) {
            Log.w("InputMethodSettingValuesWrapper", "No \"enabledValidNonAuxAsciiCapableIme\"s found.");
        }
        return i;
    }

    public List<InputMethodInfo> getInputMethodList() {
        return new ArrayList(this.mMethodList);
    }
}
