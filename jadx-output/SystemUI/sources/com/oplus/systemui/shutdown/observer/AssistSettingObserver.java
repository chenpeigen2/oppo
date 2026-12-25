package com.oplus.systemui.shutdown.observer;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AssistSettingObserver extends ContentObserver {
    public static final Companion Companion = new Companion();
    private static final String KEY_ASSIST_START = "op_assist_started";
    private static final String QUICK_TURN_ON_VOICE_ASSISTANT = "quick_turn_on_voice_assistant";
    private static final String TAG = "AssistSettingObserver";
    private final Context context;
    public final Uri mQuickTurnOnVoiceUri;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AssistSettingObserver(Context context) {
        super(new Handler());
        this.context = context;
        this.mQuickTurnOnVoiceUri = Settings.System.getUriFor(QUICK_TURN_ON_VOICE_ASSISTANT);
    }

    public final Context getContext() {
        return this.context;
    }

    public final void observe() {
        this.context.getContentResolver().registerContentObserver(this.mQuickTurnOnVoiceUri, false, this, -1);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
            Log.d("SystemUi--GlobalActions", "AssistSettingObserver-->AssistManager init SettingsObserver");
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        super.onChange(z, uri);
        Uri uri2 = this.mQuickTurnOnVoiceUri;
        if (uri2 == null || !Intrinsics.areEqual(uri2, uri)) {
            return;
        }
        boolean z2 = Settings.System.getInt(this.context.getContentResolver(), QUICK_TURN_ON_VOICE_ASSISTANT, -1) == 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isVoiceAssistant = ", "AssistSettingObserver-->", "SystemUi--GlobalActions", z2);
        }
        if (z2) {
            return;
        }
        Settings.Secure.putIntForUser(this.context.getContentResolver(), KEY_ASSIST_START, 0, -2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
            Log.d("SystemUi--GlobalActions", "AssistSettingObserver-->AssistManager op_assist_started set 0");
        }
    }
}
