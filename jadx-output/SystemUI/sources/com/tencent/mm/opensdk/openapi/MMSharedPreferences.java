package com.tencent.mm.opensdk.openapi;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.oplus.synergynotificationsdk.contants.Constants;
import com.tencent.mm.opensdk.utils.c$a;
import com.tencent.mm.opensdk.utils.c$b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public class MMSharedPreferences implements SharedPreferences {
    public final ContentResolver cr;
    public final String[] columns = {"_id", Constants.KEY, "type", "value"};
    public final HashMap values = new HashMap();
    public REditor editor = null;

    public final class REditor implements SharedPreferences.Editor {
        public boolean clear;
        public ContentResolver cr;
        public Set remove;
        public Map values;

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            this.clear = true;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x009d A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0042 A[SYNTHETIC] */
        @Override // android.content.SharedPreferences.Editor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean commit() {
            /*
                r9 = this;
                android.content.ContentValues r0 = new android.content.ContentValues
                r0.<init>()
                boolean r1 = r9.clear
                r2 = 0
                if (r1 == 0) goto L14
                android.content.ContentResolver r1 = r9.cr
                android.net.Uri r3 = com.tencent.mm.opensdk.utils.c$b.CONTENT_URI
                r4 = 0
                r1.delete(r3, r4, r4)
                r9.clear = r2
            L14:
                java.util.Set r1 = r9.remove
                java.util.HashSet r1 = (java.util.HashSet) r1
                java.util.Iterator r1 = r1.iterator()
            L1c:
                boolean r3 = r1.hasNext()
                java.lang.String r4 = "key = ?"
                if (r3 == 0) goto L36
                java.lang.Object r3 = r1.next()
                java.lang.String r3 = (java.lang.String) r3
                android.content.ContentResolver r5 = r9.cr
                android.net.Uri r6 = com.tencent.mm.opensdk.utils.c$b.CONTENT_URI
                java.lang.String[] r3 = new java.lang.String[]{r3}
                r5.delete(r6, r4, r3)
                goto L1c
            L36:
                java.util.Map r1 = r9.values
                java.util.HashMap r1 = (java.util.HashMap) r1
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L42:
                boolean r3 = r1.hasNext()
                r5 = 1
                if (r3 == 0) goto Lc3
                java.lang.Object r3 = r1.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r6 = r3.getValue()
                java.lang.String r7 = "MicroMsg.SDK.PluginProvider.Resolver"
                if (r6 != 0) goto L5f
                java.lang.String r5 = "unresolve failed, null value"
            L5a:
                android.util.Log.e(r7, r5)
                r5 = r2
                goto L9a
            L5f:
                boolean r8 = r6 instanceof java.lang.Integer
                if (r8 == 0) goto L64
                goto L9a
            L64:
                boolean r5 = r6 instanceof java.lang.Long
                if (r5 == 0) goto L6a
                r5 = 2
                goto L9a
            L6a:
                boolean r5 = r6 instanceof java.lang.String
                if (r5 == 0) goto L70
                r5 = 3
                goto L9a
            L70:
                boolean r5 = r6 instanceof java.lang.Boolean
                if (r5 == 0) goto L76
                r5 = 4
                goto L9a
            L76:
                boolean r5 = r6 instanceof java.lang.Float
                if (r5 == 0) goto L7c
                r5 = 5
                goto L9a
            L7c:
                boolean r5 = r6 instanceof java.lang.Double
                if (r5 == 0) goto L82
                r5 = 6
                goto L9a
            L82:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r8 = "unresolve failed, unknown type="
                r5.<init>(r8)
                java.lang.Class r8 = r6.getClass()
                java.lang.String r8 = r8.toString()
                r5.append(r8)
                java.lang.String r5 = r5.toString()
                goto L5a
            L9a:
                if (r5 != 0) goto L9d
                goto L42
            L9d:
                java.lang.String r7 = "type"
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r0.put(r7, r5)
                java.lang.String r5 = "value"
                java.lang.String r6 = r6.toString()
                r0.put(r5, r6)
                android.content.ContentResolver r5 = r9.cr
                android.net.Uri r6 = com.tencent.mm.opensdk.utils.c$b.CONTENT_URI
                java.lang.Object r3 = r3.getKey()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.String[] r3 = new java.lang.String[]{r3}
                r5.update(r6, r0, r4, r3)
                goto L42
            Lc3:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.opensdk.openapi.MMSharedPreferences.REditor.commit():boolean");
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z) {
            this.values.put(str, Boolean.valueOf(z));
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f) {
            this.values.put(str, Float.valueOf(f));
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i) {
            this.values.put(str, Integer.valueOf(i));
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j) {
            this.values.put(str, Long.valueOf(j));
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, String str2) {
            this.values.put(str, str2);
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String str, Set set) {
            return null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            this.remove.add(str);
            return this;
        }
    }

    public MMSharedPreferences(Context context) {
        this.cr = context.getContentResolver();
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return getValue(str) != null;
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        if (this.editor == null) {
            ContentResolver contentResolver = this.cr;
            REditor rEditor = new REditor();
            rEditor.values = new HashMap();
            rEditor.remove = new HashSet();
            rEditor.clear = false;
            rEditor.cr = contentResolver;
            this.editor = rEditor;
        }
        return this.editor;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        try {
            Cursor cursorQuery = this.cr.query(c$b.CONTENT_URI, this.columns, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex(Constants.KEY);
            int columnIndex2 = cursorQuery.getColumnIndex("type");
            int columnIndex3 = cursorQuery.getColumnIndex("value");
            while (cursorQuery.moveToNext()) {
                this.values.put(cursorQuery.getString(columnIndex), c$a.a(cursorQuery.getInt(columnIndex2), cursorQuery.getString(columnIndex3)));
            }
            cursorQuery.close();
            return this.values;
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getAll exception:"), "MicroMsg.SDK.SharedPreferences");
            return this.values;
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        Object value = getValue(str);
        return (value == null || !(value instanceof Boolean)) ? z : ((Boolean) value).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f) {
        Object value = getValue(str);
        return (value == null || !(value instanceof Float)) ? f : ((Float) value).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        Object value = getValue(str);
        return (value == null || !(value instanceof Integer)) ? i : ((Integer) value).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        Object value = getValue(str);
        return (value == null || !(value instanceof Long)) ? j : ((Long) value).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object value = getValue(str);
        return (value == null || !(value instanceof String)) ? str2 : (String) value;
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        return null;
    }

    public final Object getValue(String str) {
        try {
            Cursor cursorQuery = this.cr.query(c$b.CONTENT_URI, this.columns, "key = ?", new String[]{str}, null);
            if (cursorQuery == null) {
                return null;
            }
            Object objA = cursorQuery.moveToFirst() ? c$a.a(cursorQuery.getInt(cursorQuery.getColumnIndex("type")), cursorQuery.getString(cursorQuery.getColumnIndex("value"))) : null;
            cursorQuery.close();
            return objA;
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getValue exception:"), "MicroMsg.SDK.SharedPreferences");
            return null;
        }
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }
}
