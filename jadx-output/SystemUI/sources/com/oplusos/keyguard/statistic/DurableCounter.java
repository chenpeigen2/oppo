package com.oplusos.keyguard.statistic;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DurableCounter {
    public final Editor mEditor;
    public final HashMap mRecords;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Editor {
        public Context mContext;
        public String mFileName;
    }

    public DurableCounter(Context context) {
        HashMap map = new HashMap();
        this.mRecords = map;
        Editor editor = new Editor();
        editor.mFileName = "durable_counter";
        if (context == null) {
            Path$$ExternalSyntheticBUOutline0.m$1();
            throw null;
        }
        editor.mContext = context;
        String strConcat = "durable_counter_".concat("KeyguardStatistic");
        editor.mFileName = strConcat;
        this.mEditor = editor;
        Map<String, ?> all = context.getSharedPreferences(strConcat, 0).getAll();
        if (all != null) {
            map.clear();
            for (String str : all.keySet()) {
                if (all.get(str) instanceof Integer) {
                    map.put(str, (Integer) all.get(str));
                }
            }
        }
    }

    private List<String> getRecordsListLocked() {
        ArrayList arrayList = new ArrayList();
        if (!this.mRecords.isEmpty()) {
            for (Map.Entry entry : this.mRecords.entrySet()) {
                arrayList.add((String) entry.getKey());
                arrayList.add(((Integer) entry.getValue()).toString());
            }
        }
        return arrayList;
    }

    public final void countLocked(String str) {
        Object obj = this.mRecords.get(str);
        HashMap map = this.mRecords;
        if (obj == null) {
            map.put(str, 1);
            return;
        }
        int iIntValue = ((Integer) map.get(str)).intValue() + 1;
        if (iIntValue <= 2147483647L) {
            this.mRecords.put(str, Integer.valueOf(iIntValue));
        } else {
            Log.w("DurableCounter", "countLocked, the value is out of range of Integer!");
            this.mRecords.put(str, Integer.MAX_VALUE);
        }
    }

    public List<String> getRecordsList() {
        List<String> recordsListLocked;
        synchronized (this.mRecords) {
            recordsListLocked = getRecordsListLocked();
        }
        return recordsListLocked;
    }

    public final void saveLocked() {
        HashMap map = this.mRecords;
        Editor editor = this.mEditor;
        SharedPreferences.Editor editorEdit = editor.mContext.getSharedPreferences(editor.mFileName, 0).edit();
        if (map != null) {
            if (map.isEmpty()) {
                editorEdit.clear();
                editorEdit.commit();
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                editorEdit.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                editorEdit.commit();
            }
        }
    }
}
