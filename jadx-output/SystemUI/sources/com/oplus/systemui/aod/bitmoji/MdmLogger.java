package com.oplus.systemui.aod.bitmoji;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplus.systemui.aod.bitmoji.triggers.base.Trigger;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MdmLogger {
    public static final Companion Companion = new Companion();
    public static final boolean DEBUG = SystemProperties.getBoolean("sys.aod.bitmoji.mdm", false);
    public static final String KEY_USE_PREV = "day_use";
    public static final String KEY_USE_START = "start_use";
    public static final String MDM_ALWAYS_ON_DIALOG = "always_dialog";
    public static final String MDM_BITMOJI_PREFS = "bitmoji_mdm_prefs";
    public static final String MDM_CANCEL_DOWNLOAD = "notification_cancel";
    public static final String MDM_DOWNLOAD_BUTTON = "download_button";
    public static final String MDM_DOWNLOAD_PROMPT = "download_prompt";
    public static final String MDM_EVENT_NAME = "Bitmoji";
    public static final String MDM_FIRST_TIME = "first_time";
    public static final String MDM_NETWORK_AFTER = "network_after";
    public static final String MDM_NETWORK_FIRST = "network_first";
    public static final String MDM_NETWORK_OPTION = "network_option";
    public static final String MDM_NOTIFICATION_READY = "notification_ready";
    public static final String MDM_NOTIFICATION_READY_CLICK = "notification_ready_click";
    public static final String MDM_SETUP_BUTTON = "setup_button";
    public static final String MDM_SETUP_PROMPT = "setup_prompt";
    public static final String MDM_SHOW_INTRO = "intro_first";
    public static final String MDM_STICKER_LABEL_PREFIX = "sticker_";
    public static final String MDM_UPDATE = "notification_update";
    public static final String MDM_UPDATE_HOW = "update_how";
    public static final String MDM_USE = "use";
    public static final String MDM_USE_TIME = "use_time";
    public static final String TAG = "BitmojiAod.MdmLogger";
    private static MdmLogger sInstance;
    private final Context context;
    private final Object mLock = new Object();
    private final HashMap<String, Integer> mMap = new HashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getDEBUG() {
            return MdmLogger.DEBUG;
        }

        public final MdmLogger getInstance(Context context) {
            synchronized (MdmLogger.class) {
                Companion companion = MdmLogger.Companion;
                if (companion.getSInstance() == null) {
                    companion.setSInstance(new MdmLogger(context));
                }
            }
            MdmLogger sInstance = getSInstance();
            sInstance.getClass();
            return sInstance;
        }

        public final MdmLogger getSInstance() {
            return MdmLogger.sInstance;
        }

        public final void setSInstance(MdmLogger mdmLogger) {
            MdmLogger.sInstance = mdmLogger;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0029 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MdmLogger(android.content.Context r4) {
        /*
            r3 = this;
            r3.<init>()
            r3.context = r4
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.mLock = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.mMap = r0
            java.lang.String r0 = "bitmoji_mdm_prefs"
            r1 = 0
            android.content.SharedPreferences r4 = r4.getSharedPreferences(r0, r1)
            java.util.Map r4 = r4.getAll()
            r4.getClass()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L29:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L29
            r1.getClass()
            int r2 = r1.hashCode()
            switch(r2) {
                case -2128955350: goto L6b;
                case -160798980: goto L62;
                case 308484893: goto L59;
                case 1447774820: goto L50;
                default: goto L4f;
            }
        L4f:
            goto L74
        L50:
            java.lang.String r2 = "day_use"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L74
            goto L29
        L59:
            java.lang.String r2 = "intro_first"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L29
            goto L74
        L62:
            java.lang.String r2 = "first_time"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L29
            goto L74
        L6b:
            java.lang.String r2 = "start_use"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L29
        L74:
            boolean r2 = r0 instanceof java.lang.Integer
            if (r2 == 0) goto L29
            java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r3.mMap
            r2.put(r1, r0)
            goto L29
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.bitmoji.MdmLogger.<init>(android.content.Context):void");
    }

    public static final MdmLogger getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final void doCounterAndSave(String str, String str2) {
        synchronized (this.mLock) {
            try {
                SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(MDM_BITMOJI_PREFS, 0).edit();
                Integer num = this.mMap.get(str);
                int iIntValue = (num != null ? num.intValue() : 0) + 1;
                this.mMap.put(str, new Integer(iIntValue));
                editorEdit.putInt(str, iIntValue);
                if (str2 != null && this.mMap.containsKey(str2)) {
                    Integer num2 = this.mMap.get(str2);
                    int iIntValue2 = num2 != null ? num2.intValue() : 0;
                    int i = iIntValue2 - 1;
                    HashMap<String, Integer> map = this.mMap;
                    if (i > 0) {
                        int i2 = iIntValue2 - 1;
                        map.put(str2, new Integer(i2));
                        editorEdit.putInt(str2, i2);
                    } else {
                        map.remove(str2);
                        editorEdit.remove(str2);
                    }
                }
                editorEdit.apply();
                if (DEBUG) {
                    Log.d(TAG, "event: label= " + str + ", count=" + iIntValue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final void logStickerEvent(Trigger trigger) {
        String mdmLabel = trigger.getMdmLabel();
        if (TextUtils.isEmpty(mdmLabel)) {
            return;
        }
        doCounterAndSave(MDM_STICKER_LABEL_PREFIX + mdmLabel, null);
    }

    public final void onOwnerClockChanged() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(MDM_BITMOJI_PREFS, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        long j = sharedPreferences.getLong(KEY_USE_START, -1L);
        boolean zIsClockBitmoji = OplusBitmojiHelper.isClockBitmoji(this.context);
        boolean z = DEBUG;
        if (zIsClockBitmoji) {
            if (j != -1) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "BitmojiAod.MdmLogger-->onOwnerClockChanged: switch bitmoji invalid");
                    return;
                }
                return;
            }
            editorEdit.putLong(KEY_USE_START, System.currentTimeMillis());
            editorEdit.commit();
            if (z) {
                Log.d(TAG, "trackClockChanged: choose bitmoji");
                return;
            }
            return;
        }
        if (j == -1) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "BitmojiAod.MdmLogger-->onOwnerClockChanged: switch other invalid");
                return;
            }
            return;
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - j) / 86400000);
        if (iCurrentTimeMillis <= 0) {
            iCurrentTimeMillis = 1;
        }
        if (iCurrentTimeMillis > sharedPreferences.getInt(KEY_USE_PREV, -1)) {
            editorEdit.putInt(KEY_USE_PREV, iCurrentTimeMillis);
        }
        if (sharedPreferences.getInt(MDM_FIRST_TIME, -1) == -1) {
            editorEdit.putInt(MDM_FIRST_TIME, iCurrentTimeMillis);
        }
        editorEdit.remove(KEY_USE_START);
        editorEdit.commit();
        if (z) {
            ExifInterface$$ExternalSyntheticOutline1.m(iCurrentTimeMillis, "trackClockChanged: consistDay= ", TAG);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void trackFromSettings(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            switch(r0) {
                case -2128427674: goto L81;
                case 61223625: goto L45;
                case 308484893: goto L26;
                case 459105531: goto L1d;
                case 1768657716: goto L13;
                case 1967376760: goto L9;
                default: goto L7;
            }
        L7:
            goto L8a
        L9:
            java.lang.String r0 = "always_dialog"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4e
            goto L8a
        L13:
            java.lang.String r0 = "setup_button"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4e
            goto L8a
        L1d:
            java.lang.String r4 = "download_prompt"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L8b
            goto L8a
        L26:
            java.lang.String r4 = "intro_first"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L2f
            goto L8a
        L2f:
            android.content.Context r2 = r2.context
            java.lang.String r4 = "bitmoji_mdm_prefs"
            r0 = 0
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r4, r0)
            android.content.SharedPreferences$Editor r2 = r2.edit()
            r4 = 1
            android.content.SharedPreferences$Editor r2 = r2.putInt(r3, r4)
            r2.commit()
            return
        L45:
            java.lang.String r0 = "download_button"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4e
            goto L8a
        L4e:
            boolean r0 = com.oplus.systemui.aod.bitmoji.MdmLogger.DEBUG
            if (r0 == 0) goto L6d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "log: label="
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r1 = ", value="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "BitmojiAod.MdmLogger"
            android.util.Log.d(r1, r0)
        L6d:
            kotlin.Pair r4 = kotlin.TuplesKt.to(r3, r4)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r4}
            java.util.HashMap r4 = kotlin.collections.MapsKt__MapsKt.hashMapOf(r4)
            android.content.Context r2 = r2.context
            java.lang.String r0 = "Bitmoji"
            com.oplusos.systemui.common.util.OplusTrackProxyUtil.onCommon(r2, r0, r3, r4)
            return
        L81:
            java.lang.String r4 = "setup_prompt"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L8b
        L8a:
            return
        L8b:
            r4 = 0
            r2.doCounterAndSave(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.bitmoji.MdmLogger.trackFromSettings(java.lang.String, java.lang.String):void");
    }
}
