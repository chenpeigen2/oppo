package com.oplus.systemui.statusbar.notification.power;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Handler;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.media.NotificationPlayer;
import com.oplus.systemui.statusbar.notification.util.SoundUtil;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPowerUISoundUtil {
    private static final String CRITICAL_LOW_BATTERY_SOUND_FILE = "critical_lowbattery.ogg";
    private static final String FULL_BATTERY_SOUND_FILE = "full_battery.ogg";
    private static final String LOL_USB_SOUND_FILE = "lol_charging.ogg";
    private static final String NORMAL_LOW_BATTERY_SOUND_FILE = "normal_lowbattery.ogg";
    private static final String ORIGIN_CRITICAL_LOW_BATTERY_SOUND_PATH = "/my_stock/media/audio/ui/critical_lowbattery.ogg";
    private static final String ORIGIN_FULL_BATTERY_SOUND_PATH = "/my_stock/media/audio/ui/full_battery.ogg";
    private static final String ORIGIN_NORMAL_LOW_BATTERY_SOUND_PATH = "/my_stock/media/audio/ui/normal_lowbattery.ogg";
    private static final String ORIGIN_USB_SOUND_PATH = "/my_stock/media/audio/ui/Usb.ogg";
    private static final String STRING_SETTINGS_CRITICAL_LOW_BATTERY_SOUND_PATH = "systemui_critical_low_battery_sound_path";
    private static final String STRING_SETTINGS_FULL_BATTERY_SOUND_PATH = "systemui_full_battery_sound_path";
    private static final String STRING_SETTINGS_NORMAL_LOW_BATTERY_SOUND_PATH = "systemui_normal_low_battery_sound_path";
    private static final String STRING_SETTINGS_USB_SOUND_PATH = "systemui_usb_sound_path";
    private static final String USB_SOUND_FILE = "Usb.ogg";
    private final Handler bgHandler;
    private final Context context;
    private final Function0 isPlugged;
    private SoundUtil soundUtil;
    public int usbSoundId;
    public static final Companion Companion = new Companion();
    private static final int[] PRELOAD_SOUND_FLAGS = {3};
    private final Map<String, Integer> soundIdMap = new LinkedHashMap();
    private final Map<Integer, Boolean> soundPreparedMap = new LinkedHashMap();
    private final Set<Integer> preloadedSoundIds = new LinkedHashSet();
    private final NotificationPlayer notificationPlayer = new NotificationPlayer("PowerUI");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x004f A[PHI: r9
  0x004f: PHI (r9v7 android.database.Cursor) = (r9v6 android.database.Cursor), (r9v8 android.database.Cursor) binds: [B:24:0x004d, B:26:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:61:? A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final java.lang.String access$getPowerUISoundPath(com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil.Companion r9, int r10, android.content.Context r11) throws java.lang.Throwable {
            /*
                r9.getClass()
                java.lang.String r9 = getOggNameForFlag(r10)
                boolean r0 = android.text.TextUtils.isEmpty(r9)
                r1 = 0
                r2 = 0
                if (r0 == 0) goto L11
            Lf:
                r0 = r2
                goto L56
            L11:
                if (r11 == 0) goto L32
                android.content.ContentResolver r3 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
                if (r3 == 0) goto L32
                android.net.Uri r4 = android.provider.MediaStore.Audio.Media.INTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
                java.lang.String r0 = "_data"
                java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
                java.lang.String r6 = "_display_name like ?"
                java.lang.String[] r7 = new java.lang.String[]{r9}     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
                r8 = 0
                android.database.Cursor r9 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
                goto L33
            L2d:
                r0 = move-exception
                r9 = r0
                goto L47
            L30:
                r9 = r2
                goto L4d
            L32:
                r9 = r2
            L33:
                if (r9 == 0) goto L53
                boolean r0 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4d
                if (r0 == 0) goto L53
                java.lang.String r0 = r9.getString(r1)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4d
                r9.close()
                goto L56
            L43:
                r0 = move-exception
                r10 = r0
                r2 = r9
                r9 = r10
            L47:
                if (r2 == 0) goto L4c
                r2.close()
            L4c:
                throw r9
            L4d:
                if (r9 == 0) goto Lf
            L4f:
                r9.close()
                goto Lf
            L53:
                if (r9 == 0) goto Lf
                goto L4f
            L56:
                boolean r9 = android.text.TextUtils.isEmpty(r0)
                if (r9 == 0) goto La6
                java.lang.String r9 = ""
                r0 = 3
                r3 = 2
                r4 = 1
                if (r11 == 0) goto L89
                android.content.ContentResolver r11 = r11.getContentResolver()
                com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil$Companion r2 = com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil.Companion
                r2.getClass()
                if (r10 == 0) goto L82
                if (r10 == r4) goto L7e
                if (r10 == r3) goto L7a
                if (r10 == r0) goto L76
                r2 = r9
                goto L85
            L76:
                java.lang.String r2 = "systemui_usb_sound_path"
                goto L85
            L7a:
                java.lang.String r2 = "systemui_critical_low_battery_sound_path"
                goto L85
            L7e:
                java.lang.String r2 = "systemui_full_battery_sound_path"
                goto L85
            L82:
                java.lang.String r2 = "systemui_normal_low_battery_sound_path"
            L85:
                java.lang.String r2 = android.provider.Settings.System.getStringForUser(r11, r2, r1)
            L89:
                boolean r11 = android.text.TextUtils.isEmpty(r2)
                if (r11 == 0) goto La5
                if (r10 == 0) goto La2
                if (r10 == r4) goto L9f
                if (r10 == r3) goto L9c
                if (r10 == r0) goto L99
            L97:
                r0 = r9
                goto La6
            L99:
                java.lang.String r9 = "/my_stock/media/audio/ui/Usb.ogg"
                goto L97
            L9c:
                java.lang.String r9 = "/my_stock/media/audio/ui/critical_lowbattery.ogg"
                goto L97
            L9f:
                java.lang.String r9 = "/my_stock/media/audio/ui/full_battery.ogg"
                goto L97
            La2:
                java.lang.String r9 = "/my_stock/media/audio/ui/normal_lowbattery.ogg"
                goto L97
            La5:
                r0 = r2
            La6:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil.Companion.access$getPowerUISoundPath(com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil$Companion, int, android.content.Context):java.lang.String");
        }

        public static String getOggNameForFlag(int i) {
            return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : CustomizeFeatureOption.sLOLFeature ? OplusPowerUISoundUtil.LOL_USB_SOUND_FILE : OplusPowerUISoundUtil.USB_SOUND_FILE : OplusPowerUISoundUtil.CRITICAL_LOW_BATTERY_SOUND_FILE : OplusPowerUISoundUtil.FULL_BATTERY_SOUND_FILE : OplusPowerUISoundUtil.NORMAL_LOW_BATTERY_SOUND_FILE;
        }

        public static void initSoundPath(int i, Context context) {
            String string;
            String str = OplusPowerUISoundUtil.STRING_SETTINGS_NORMAL_LOW_BATTERY_SOUND_PATH;
            Cursor cursorQuery = null;
            if (context != null) {
                ContentResolver contentResolver = context.getContentResolver();
                OplusPowerUISoundUtil.Companion.getClass();
                string = Settings.System.getStringForUser(contentResolver, i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : OplusPowerUISoundUtil.STRING_SETTINGS_USB_SOUND_PATH : OplusPowerUISoundUtil.STRING_SETTINGS_CRITICAL_LOW_BATTERY_SOUND_PATH : OplusPowerUISoundUtil.STRING_SETTINGS_FULL_BATTERY_SOUND_PATH : OplusPowerUISoundUtil.STRING_SETTINGS_NORMAL_LOW_BATTERY_SOUND_PATH, 0);
            } else {
                string = null;
            }
            if (TextUtils.isEmpty(string)) {
                String oggNameForFlag = getOggNameForFlag(i);
                if (context != null) {
                    try {
                        ContentResolver contentResolver2 = context.getContentResolver();
                        if (contentResolver2 != null) {
                            cursorQuery = contentResolver2.query(MediaStore.Audio.Media.INTERNAL_CONTENT_URI, new String[]{"_data"}, "_display_name like ?", new String[]{oggNameForFlag}, null);
                        }
                    } catch (Exception unused) {
                        if (cursorQuery != null) {
                        }
                    } catch (Throwable th) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    string = cursorQuery.getString(0);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (TextUtils.isEmpty(string) || context == null) {
                    return;
                }
                ContentResolver contentResolver3 = context.getContentResolver();
                OplusPowerUISoundUtil.Companion.getClass();
                if (i != 0) {
                    str = i != 1 ? i != 2 ? i != 3 ? "" : OplusPowerUISoundUtil.STRING_SETTINGS_USB_SOUND_PATH : OplusPowerUISoundUtil.STRING_SETTINGS_CRITICAL_LOW_BATTERY_SOUND_PATH : OplusPowerUISoundUtil.STRING_SETTINGS_FULL_BATTERY_SOUND_PATH;
                }
                Settings.System.putStringForUser(contentResolver3, str, string, 0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil$init$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusPowerUISoundUtil this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Companion companion = OplusPowerUISoundUtil.Companion;
            Context context = this.this$0.context;
            companion.getClass();
            Companion.initSoundPath(0, context);
            Companion.initSoundPath(2, context);
            Companion.initSoundPath(1, context);
            Companion.initSoundPath(3, context);
            int[] iArr = OplusPowerUISoundUtil.PRELOAD_SOUND_FLAGS;
            OplusPowerUISoundUtil oplusPowerUISoundUtil = this.this$0;
            for (int i : iArr) {
                int iLoadSound = oplusPowerUISoundUtil.loadSound(Companion.access$getPowerUISoundPath(OplusPowerUISoundUtil.Companion, i, oplusPowerUISoundUtil.context));
                if (iLoadSound != 0) {
                    oplusPowerUISoundUtil.preloadedSoundIds.add(Integer.valueOf(iLoadSound));
                    if (i == 3) {
                        oplusPowerUISoundUtil.usbSoundId = iLoadSound;
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil$playPowerUISound$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC22631 implements Runnable {
        public /* synthetic */ int $soundFlag;
        public /* synthetic */ OplusPowerUISoundUtil this$0;

        /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x009c A[PHI: r7
  0x009c: PHI (r7v7 android.database.Cursor) = (r7v6 android.database.Cursor), (r7v8 android.database.Cursor) binds: [B:34:0x009a, B:36:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.power.OplusPowerUISoundUtil.RunnableC22631.run():void");
        }
    }

    public OplusPowerUISoundUtil(Context context, Handler handler, Function0 function0) {
        this.context = context;
        this.bgHandler = handler;
        this.isPlugged = function0;
    }

    public static final void access$playSound(OplusPowerUISoundUtil oplusPowerUISoundUtil, Uri uri, boolean z) {
        if (z && !((Boolean) oplusPowerUISoundUtil.isPlugged.invoke()).booleanValue()) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "Oplus_PowerUI", "skip usb charging sound by uri, not plugged anymore", null, 8);
            return;
        }
        Context context = oplusPowerUISoundUtil.context;
        if (context != null) {
            try {
                oplusPowerUISoundUtil.notificationPlayer.play(context, uri, false, new AudioAttributes.Builder().setUsage(0).setContentType(0).setLegacyStreamType(1).build(), 1.0f);
            } catch (Exception e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "Oplus_PowerUI-->".concat("MediaPlayer Exception: " + e));
                }
            }
        }
    }

    public final void init() {
        Handler handler = this.bgHandler;
        if (handler != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
    }

    public final int loadSound(String str) {
        int iIntValue = 0;
        if (str != null && str.length() != 0) {
            SoundUtil soundUtil = this.soundUtil;
            if (soundUtil == null) {
                soundUtil = new SoundUtil();
                OplusPowerUISoundUtil$ensureSoundPool$2 oplusPowerUISoundUtil$ensureSoundPool$2 = new OplusPowerUISoundUtil$ensureSoundPool$2();
                oplusPowerUISoundUtil$ensureSoundPool$2.this$0 = this;
                VarHandle.storeStoreFence();
                soundUtil.setCompleteListener(oplusPowerUISoundUtil$ensureSoundPool$2);
                this.soundUtil = soundUtil;
            }
            iIntValue = this.soundIdMap.getOrDefault(str, 0).intValue();
            if (iIntValue == 0 && (iIntValue = soundUtil.mSoundPool.load(str, 1)) != 0) {
                this.soundIdMap.put(str, Integer.valueOf(iIntValue));
            }
        }
        return iIntValue;
    }

    public final void playPowerUISound(int i) {
        Handler handler = this.bgHandler;
        if (handler != null) {
            RunnableC22631 runnableC22631 = new RunnableC22631();
            runnableC22631.$soundFlag = i;
            runnableC22631.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(runnableC22631);
        }
    }

    public final void playSoundId(int i, boolean z) {
        SoundPool soundPool;
        if (i == this.usbSoundId && !((Boolean) this.isPlugged.invoke()).booleanValue()) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "Oplus_PowerUI", "skip usb charging sound, not plugged anymore", null, 8);
            return;
        }
        if (i == 0 || !z) {
            return;
        }
        SoundUtil soundUtil = this.soundUtil;
        Integer numValueOf = soundUtil != null ? Integer.valueOf(soundUtil.mSoundPool.play(i, 1.0f, 1.0f, 1, 0, 1.0f)) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.soundIdMap.clear();
            this.soundPreparedMap.clear();
            this.preloadedSoundIds.clear();
            this.usbSoundId = 0;
            SoundUtil soundUtil2 = this.soundUtil;
            if (soundUtil2 != null && (soundPool = soundUtil2.mSoundPool) != null) {
                soundPool.release();
                soundUtil2.mSoundMap.clear();
            }
            this.soundUtil = null;
        }
    }

    public static final boolean access$playSound(OplusPowerUISoundUtil oplusPowerUISoundUtil, String str) {
        int iLoadSound = oplusPowerUISoundUtil.loadSound(str);
        if (iLoadSound == 0) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(oplusPowerUISoundUtil.soundPreparedMap.get(Integer.valueOf(iLoadSound)), Boolean.TRUE);
        if (oplusPowerUISoundUtil.preloadedSoundIds.contains(Integer.valueOf(iLoadSound)) && !zAreEqual) {
            return false;
        }
        oplusPowerUISoundUtil.playSoundId(iLoadSound, zAreEqual);
        return true;
    }
}
