package com.oplus.systemui.aod.utils.oneplus;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.UserHandle;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.oplus.systemui.aod.aodclock.constant.AodConstants;
import com.oplus.systemui.aod.utils.BaseAodProviderObserver;
import com.oplus.systemui.aod.utils.oneplus.AodProviderObserver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AodProviderObserver extends BaseAodProviderObserver {
    private static final String CANVAS_AOD_ENABLED = "canvasAODEnabled";
    private static final String CANVAS_AOD_IMAGE_URI = "canvasAODUri";
    private static final String CANVAS_AOD_JSON_OBJECT = "canvasAODJSONObject";
    private static final String CANVAS_PKG_NAME = "com.oneplus.canvasresources";
    private static final String TAG = "BaseAodProviderObserver";
    private final AodProviderObserver$mCanvasAodObserver$1 mCanvasAodObserver;
    public boolean mCanvasAodObserverRegistered;
    private final AodProviderObserver$mReceiver$1 mReceiver;
    private final AodProviderObserver$mUpdateMonitorCallback$1 mUpdateMonitorCallback;
    public static final Companion Companion = new Companion();
    public static final Uri CANVAS_AOD_URI = Uri.parse("content://com.oneplus.canvasresources.canvaswallpaper.CanvasContentProvider/canvasAODEnabled");
    private static final String CANVAS_AOD_PREFS = "canvas_aod_prefs";
    private static final String PREV_CLOCK_STYLE = "prev_clock_style";
    private static final String PREV_SELECT_ID = "prev_select_id";
    private static final String OLD_AOD_CLOCK_STYLE = "aod_clock_style";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.utils.oneplus.AodProviderObserver$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ AodProviderObserver this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.this$0.mUpdateMonitorCallback);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getCANVAS_AOD_ENABLED() {
            return AodProviderObserver.CANVAS_AOD_ENABLED;
        }

        public final String getCANVAS_AOD_IMAGE_URI() {
            return AodProviderObserver.CANVAS_AOD_IMAGE_URI;
        }

        public final String getCANVAS_AOD_JSON_OBJECT() {
            return AodProviderObserver.CANVAS_AOD_JSON_OBJECT;
        }

        public final String getCANVAS_AOD_PREFS() {
            return AodProviderObserver.CANVAS_AOD_PREFS;
        }

        public final Uri getCANVAS_AOD_URI() {
            return AodProviderObserver.CANVAS_AOD_URI;
        }

        public final String getCANVAS_PKG_NAME() {
            return AodProviderObserver.CANVAS_PKG_NAME;
        }

        public final String getOLD_AOD_CLOCK_STYLE() {
            return AodProviderObserver.OLD_AOD_CLOCK_STYLE;
        }

        public final String getPREV_CLOCK_STYLE() {
            return AodProviderObserver.PREV_CLOCK_STYLE;
        }

        public final String getPREV_SELECT_ID() {
            return AodProviderObserver.PREV_SELECT_ID;
        }

        public final String getTAG() {
            return AodProviderObserver.TAG;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.systemui.aod.utils.oneplus.AodProviderObserver$mReceiver$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.systemui.aod.utils.oneplus.AodProviderObserver$mCanvasAodObserver$1] */
    public AodProviderObserver(final Context context) {
        super(context);
        AodProviderObserver$mUpdateMonitorCallback$1 aodProviderObserver$mUpdateMonitorCallback$1 = new AodProviderObserver$mUpdateMonitorCallback$1();
        aodProviderObserver$mUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateMonitorCallback = aodProviderObserver$mUpdateMonitorCallback$1;
        Handler handler = new Handler(Looper.getMainLooper());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
        this.mReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.aod.utils.oneplus.AodProviderObserver$mReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                Uri data = intent.getData();
                if (data != null) {
                    AodProviderObserver aodProviderObserver = this.this$0;
                    String schemeSpecificPart = data.getSchemeSpecificPart();
                    AodProviderObserver.Companion companion = AodProviderObserver.Companion;
                    if (companion.getCANVAS_PKG_NAME().equals(schemeSpecificPart)) {
                        String action = intent.getAction();
                        LogUtil.i$default(LogUtil.TAG_AOD, companion.getTAG(), FileProvider$$ExternalSyntheticOutline0.m("onReceive: action= ", action), null, 8);
                        if (Intrinsics.areEqual(action, "android.intent.action.PACKAGE_ADDED")) {
                            aodProviderObserver.registerCanvasAodObserver();
                        } else if (Intrinsics.areEqual(action, "android.intent.action.PACKAGE_REMOVED")) {
                            aodProviderObserver.unregisterCanvasAodObserver();
                        }
                    }
                }
            }
        };
        final Handler handler2 = new Handler();
        this.mCanvasAodObserver = new ContentObserver(handler2) { // from class: com.oplus.systemui.aod.utils.oneplus.AodProviderObserver$mCanvasAodObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) throws NoSuchMethodException, SecurityException, FileNotFoundException {
                String absolutePath = context.getFilesDir().getAbsolutePath();
                AodProviderObserver.Companion companion = AodProviderObserver.Companion;
                LogUtil.i$default(LogUtil.TAG_AOD, companion.getTAG(), FileProvider$$ExternalSyntheticOutline0.m("rootPath=", absolutePath), null, 8);
                Bundle bundleCall = context.getContentResolver().call(companion.getCANVAS_AOD_URI(), companion.getCANVAS_AOD_ENABLED(), (String) null, (Bundle) null);
                if (bundleCall == null) {
                    LogUtil.w$default(LogUtil.TAG_AOD, companion.getTAG(), "bundle is null", null, 8);
                    return;
                }
                boolean z2 = bundleCall.getBoolean(companion.getCANVAS_AOD_ENABLED(), false);
                LogUtil.i$default(LogUtil.TAG_AOD, companion.getTAG(), KeyguardLogger$$ExternalSyntheticOutline0.m("CanvasAodObserver onChange: ", z2, ", userId: ", i), null, 8);
                if (!z2) {
                    AodProviderObserver aodProviderObserver = this;
                    absolutePath.getClass();
                    ReflectionUtils.methodInvoke(aodProviderObserver, AodProviderObserver.class, "deleteFileIfExist", new Class[]{String.class, String.class}, absolutePath, absolutePath + "/aod/" + i);
                    String prevClockStyle = this.getPrevClockStyle(i);
                    int prevSelectId = this.getPrevSelectId(i);
                    LogUtil.i$default(LogUtil.TAG_AOD, companion.getTAG(), KeyguardLogger$$ExternalSyntheticOutline0.m("recover prevClockStyle: ", prevClockStyle, ", prevSelectId: ", prevSelectId), null, 8);
                    Settings.Secure.putStringForUser(context.getContentResolver(), "Setting_AodClockModeFolder", prevClockStyle, i);
                    Settings.Secure.putIntForUser(context.getContentResolver(), "Setting_AodClockSelectItem", prevSelectId, i);
                    Context context2 = context;
                    Intent intent = new Intent();
                    intent.setComponent(ComponentName.unflattenFromString("com.oplus.aod/.activity.AodActionHandleActivity"));
                    intent.putExtra("action", 2);
                    intent.setFlags(268435456);
                    context2.startActivityAsUser(intent, UserHandle.of(i));
                    return;
                }
                String string = bundleCall.getString(companion.getCANVAS_AOD_IMAGE_URI(), null);
                String string2 = bundleCall.getString(companion.getCANVAS_AOD_JSON_OBJECT(), null);
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(string), "r");
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        AodProviderObserver.access$copyFile(this, parcelFileDescriptorOpenFileDescriptor, new File(absolutePath + "/aod/" + i + "/canvas_aod.png"));
                    }
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = context.getContentResolver().openFileDescriptor(Uri.parse(string2), "r");
                    if (parcelFileDescriptorOpenFileDescriptor2 != null) {
                        AodProviderObserver.access$copyFile(this, parcelFileDescriptorOpenFileDescriptor2, new File(absolutePath + "/aod/" + i + "/canvas_aod.json"));
                    }
                    Context context3 = context;
                    Intent intent2 = new Intent();
                    intent2.setComponent(ComponentName.unflattenFromString("com.oplus.aod/.activity.AodActionHandleActivity"));
                    intent2.putExtra("action", 1);
                    intent2.setFlags(268435456);
                    context3.startActivityAsUser(intent2, UserHandle.of(i));
                } catch (Exception e) {
                    LogUtil.e(LogUtil.TAG_AOD, AodProviderObserver.Companion.getTAG(), "observe error: ", e);
                }
            }

            public final void onChange(boolean z, Collection collection, int i, int i2) {
                onChange(z, (Collection<Uri>) collection, i2);
            }
        };
    }

    public static final void access$copyFile(AodProviderObserver aodProviderObserver, ParcelFileDescriptor parcelFileDescriptor, File file) {
    }

    public final String getCanvasAodPrefs(int i) {
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(i, CANVAS_AOD_PREFS, "-");
    }

    public final String getPrevClockStyle(int i) {
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(getCanvasAodPrefs(i), 0);
        String string = sharedPreferences != null ? sharedPreferences.getString(PREV_CLOCK_STYLE, null) : null;
        return string == null ? AodConstants.getDefaultAodFolder(getContext()) : string;
    }

    public final int getPrevSelectId(int i) {
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(getCanvasAodPrefs(i), 0);
        return sharedPreferences != null ? sharedPreferences.getInt(PREV_SELECT_ID, AodConstants.getDefaultAodFolderId(getContext())) : AodConstants.getDefaultAodFolderId(getContext());
    }

    public final boolean isCanvasAodPkgInstalled() throws PackageManager.NameNotFoundException {
        try {
            getContext().getPackageManager().getPackageInfo(CANVAS_PKG_NAME, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            LogUtil.e$default(LogUtil.TAG_AOD, TAG, "canvas aod pkg is not installed", null, 8);
            return false;
        }
    }

    @Override // com.oplus.systemui.aod.utils.BaseAodProviderObserver
    public final void observe() {
        super.observe();
        getContext().getContentResolver().registerContentObserver(Settings.Secure.getUriFor("Setting_AodClockModeFolder"), true, new ContentObserver(new Handler()) { // from class: com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.observe.1
            /* JADX WARN: Removed duplicated region for block: B:7:0x0056  */
            @Override // android.database.ContentObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChange(boolean r6, android.net.Uri r7, int r8) {
                /*
                    r5 = this;
                    com.oplus.systemui.aod.utils.oneplus.AodProviderObserver r6 = com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.this
                    android.content.Context r6 = r6.getContext()
                    android.content.ContentResolver r6 = r6.getContentResolver()
                    java.lang.String r7 = "Setting_AodClockModeFolder"
                    java.lang.String r6 = android.provider.Settings.Secure.getStringForUser(r6, r7, r8)
                    com.oplus.systemui.aod.utils.oneplus.AodProviderObserver r7 = com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.this
                    android.content.Context r7 = r7.getContext()
                    android.content.ContentResolver r7 = r7.getContentResolver()
                    com.oplus.systemui.aod.utils.oneplus.AodProviderObserver r0 = com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.this
                    android.content.Context r0 = r0.getContext()
                    int r0 = com.oplus.systemui.aod.aodclock.constant.AodConstants.getDefaultAodFolderId(r0)
                    java.lang.String r1 = "Setting_AodClockSelectItem"
                    int r7 = android.provider.Settings.Secure.getIntForUser(r7, r1, r0, r8)
                    com.oplus.systemui.aod.utils.oneplus.AodProviderObserver r0 = com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.this
                    android.content.Context r0 = r0.getContext()
                    java.lang.String r0 = com.oplus.systemui.aod.aodclock.constant.AodConstants.getDefaultAodFolder(r0)
                    com.oplus.systemui.aod.utils.oneplus.AodProviderObserver r1 = com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.this
                    android.content.Context r1 = r1.getContext()
                    com.oplusos.systemui.common.util.BrandUtils r2 = com.oplusos.systemui.common.util.BrandUtils.INSTANCE
                    r2.getClass()
                    boolean r2 = com.oplusos.systemui.common.util.BrandUtils.isOneplus
                    if (r2 == 0) goto L56
                    com.oplusos.systemui.common.feature.FeatureOption r2 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
                    r2.getClass()
                    boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
                    if (r2 == 0) goto L56
                    r2 = 2131952139(0x7f13020b, float:1.9540712E38)
                    java.lang.String r1 = r1.getString(r2)
                    goto L5d
                L56:
                    r2 = 2131952138(0x7f13020a, float:1.954071E38)
                    java.lang.String r1 = r1.getString(r2)
                L5d:
                    boolean r2 = android.text.TextUtils.isEmpty(r6)
                    if (r2 != 0) goto L88
                    boolean r0 = r0.equals(r6)
                    r2 = 1
                    if (r0 != 0) goto L73
                    boolean r0 = r1.equals(r6)
                    if (r0 == 0) goto L71
                    goto L73
                L71:
                    r0 = 0
                    goto L74
                L73:
                    r0 = r2
                L74:
                    com.oplus.systemui.aod.utils.oneplus.AodProviderObserver r3 = com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.this
                    android.content.Context r3 = r3.getContext()
                    android.content.ContentResolver r3 = r3.getContentResolver()
                    com.oplus.systemui.aod.utils.oneplus.AodProviderObserver$Companion r4 = com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.Companion
                    java.lang.String r4 = r4.getOLD_AOD_CLOCK_STYLE()
                    r0 = r0 ^ r2
                    android.provider.Settings.Secure.putIntForUser(r3, r4, r0, r8)
                L88:
                    boolean r0 = r1.equals(r6)
                    if (r0 != 0) goto L93
                    com.oplus.systemui.aod.utils.oneplus.AodProviderObserver r5 = com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.this
                    r5.recordNonCanvasAodClockStyle(r6, r7, r8)
                L93:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.utils.oneplus.AodProviderObserver.C20141.onChange(boolean, android.net.Uri, int):void");
            }

            public final void onChange(boolean z, Collection collection, int i, int i2) {
                onChange(z, (Collection<Uri>) collection, i2);
            }
        }, 0);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        getContext().registerReceiverAsUser(this.mReceiver, UserHandle.OWNER, intentFilter, null, null, 2);
        if (isCanvasAodPkgInstalled()) {
            registerCanvasAodObserver();
        } else {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "observe: not installed", null, 8);
        }
    }

    public final void recordNonCanvasAodClockStyle(String str, int i, int i2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorPutInt;
        if (str != null) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "recordNonCanvasAodClockStyle: ".concat(str), null, 8);
            SharedPreferences sharedPreferences = getContext().getSharedPreferences(getCanvasAodPrefs(i2), 0);
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString(PREV_CLOCK_STYLE, str)) == null || (editorPutInt = editorPutString.putInt(PREV_SELECT_ID, i)) == null) {
                return;
            }
            editorPutInt.apply();
        }
    }

    public final void registerCanvasAodObserver() {
        if (this.mCanvasAodObserverRegistered) {
            return;
        }
        try {
            getContext().getContentResolver().registerContentObserver(CANVAS_AOD_URI, false, this.mCanvasAodObserver, 0);
            this.mCanvasAodObserverRegistered = true;
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "registerCanvasAodObserver", null, 8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void unregisterCanvasAodObserver() {
        if (this.mCanvasAodObserverRegistered) {
            getContext().getContentResolver().unregisterContentObserver(this.mCanvasAodObserver);
            this.mCanvasAodObserverRegistered = false;
        }
    }
}
