package com.oplus.systemui.navigationbar.appsettings;

import android.content.Context;
import android.os.Handler;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import com.oplus.systemui.common.appsettings.OplusAppSettingsParser;
import com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusDisableGesturesAppSettingsHandler extends OplusGameModeAppSettingsHandler {
    public static final Companion Companion = new Companion();
    public static final String KEY_DISABLE_GESTURES = "disable_gestures";
    private static final String TAG = "OplusDisableGesturesAppSettingsHandler";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.appsettings.OplusDisableGesturesAppSettingsHandler$onFlagApplied$1, reason: invalid class name */
    public final class AnonymousClass1 implements LogUtil.IDebug {
        public /* synthetic */ OplusAppSettingsParser.LinearParseResult $parsed;

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            return MultiSelectionLayout$$ExternalSyntheticOutline0.m(this.$parsed.getFlag(), "onFlagApplied flags=");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.appsettings.OplusDisableGesturesAppSettingsHandler$onFlagReset$1, reason: invalid class name and case insensitive filesystem */
    public final class C20991 implements LogUtil.IDebug {
        public static final C20991 INSTANCE = new C20991();

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            return "onFlagReset";
        }
    }

    public OplusDisableGesturesAppSettingsHandler(Context context, Handler handler, Executor executor) {
        super(context, KEY_DISABLE_GESTURES, LogUtil.TAG_NAVBAR, TAG, handler, executor, 0);
    }

    @Override // com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler
    public void onFlagApplied(OplusAppSettingsParser.LinearParseResult linearParseResult) {
        NavBarSettingsValueProxy.Companion.setDisableState(getContext(), (int) linearParseResult.getFlag());
        String tag = getTag();
        String subTag = getSubTag();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$parsed = linearParseResult;
        VarHandle.storeStoreFence();
        LogUtil.i$default(tag, subTag, null, anonymousClass1, 4);
    }

    @Override // com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler
    public final void onFlagReset() {
        NavBarSettingsValueProxy.Companion.setDisableState(getContext(), 0);
        LogUtil.i$default(getTag(), getSubTag(), null, C20991.INSTANCE, 4);
    }
}
