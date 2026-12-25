package com.oplus.systemui.statusbar.phone;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.usb.OplusUsbBackend;
import com.oplus.systemui.volume.manager.VolumeSupplyExportApi;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusOnePartProvider extends ContentProvider {
    public static final String AUTHORITY_USB_DIALOG_INFO = "com.oplus.systemui.OplusUsbDialogInfoProvider";
    public static final String AUTHORITY_VOLUME = "com.oplus.systemui.OplusVolumeProvider";
    public static final Companion Companion = new Companion();
    public static final String EXTRA_BLOCKED = "blocked";
    public static final String EXTRA_TYPE = "type";
    private static final String KEY_MSG = "msg";
    private static final String KEY_RESULT = "result";
    public static final String METHOD_CONFIRM_USB_DIALOG_BLOCKED = "confirmUsbDialogBlocked";
    public static final String METHOD_SHOW_VOLUME_PANEL = "showVolumePanel";
    public static final int RESULT_FAILED = 0;
    public static final int RESULT_SUCCESS = 1;
    private static final String TAG = "OplusOnePartProvider";
    public static final int TYPE_APP = 1;
    public static final int TYPE_SYS = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.OplusOnePartProvider$failedBundle$1, reason: invalid class name */
    public final class AnonymousClass1 implements LogUtil.IDebug {
        public /* synthetic */ String $message;

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            return this.$message;
        }
    }

    private final Bundle failedBundle(String str) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$message = str;
        VarHandle.storeStoreFence();
        LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, null, anonymousClass1, 4);
        Bundle bundle = new Bundle();
        bundle.putInt("result", 0);
        bundle.putString(KEY_MSG, str);
        return bundle;
    }

    private final Bundle handleConfirmUsbDialogBlocked(Bundle bundle) {
        if (bundle == null) {
            return failedBundle("extras is null");
        }
        Context context = getContext();
        if (context == null) {
            return failedBundle("context is null");
        }
        int i = bundle.getInt(EXTRA_BLOCKED, -1);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "confirmUsbDialogBlocked blocked=", "OplusOnePartProvider-->", "SystemUi--Statusbar");
        }
        OplusUsbBackend.getInstance(context).setBlockedValue(i);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("result", 1);
        return bundle2;
    }

    private final Bundle handleShowVolumePanel(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("type")) {
            return failedBundle("missing type");
        }
        int i = bundle.getInt("type", -1);
        if (i != 0 && i != 1) {
            return failedBundle("invalid type");
        }
        VolumeSupplyExportApi.VolumePanelResult volumePanelResultShowVolumePanel = VolumeSupplyExportApi.showVolumePanel(i);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("result", volumePanelResultShowVolumePanel.getSuccess() ? 1 : 0);
        String message = volumePanelResultShowVolumePanel.getMessage();
        if (message != null) {
            bundle2.putString(KEY_MSG, message);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(volumePanelResultShowVolumePanel.getMessage(), "OplusOnePartProvider-->", "SystemUi--Volume", KeyguardLogger$$ExternalSyntheticOutline0.m("showVolumePanel type=", i, " success=", " msg=", volumePanelResultShowVolumePanel.getSuccess()));
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return Intrinsics.areEqual(str, METHOD_CONFIRM_USB_DIALOG_BLOCKED) ? handleConfirmUsbDialogBlocked(bundle) : Intrinsics.areEqual(str, METHOD_SHOW_VOLUME_PANEL) ? handleShowVolumePanel(bundle) : failedBundle("unsupported method");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
