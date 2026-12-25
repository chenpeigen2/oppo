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
public final class OplusGestureRegionReduceAppSettingsHandler extends OplusGameModeAppSettingsHandler {
    public static final Companion Companion = new Companion();
    public static final String KEY_GESTURE_REGION_REDUCE_ENABLE = "oplus_gesture_region_reduce_enable";
    private static final String TAG = "OplusGestureRegionReduceAppSettingsHandler";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.appsettings.OplusGestureRegionReduceAppSettingsHandler$onFlagApplied$1, reason: invalid class name */
    public final class AnonymousClass1 implements LogUtil.IDebug {
        public /* synthetic */ OplusAppSettingsParser.LinearParseResult $parsed;

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            return MultiSelectionLayout$$ExternalSyntheticOutline0.m(this.$parsed.getFlag(), "onFlagApplied flag=");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.appsettings.OplusGestureRegionReduceAppSettingsHandler$onFlagReset$1, reason: invalid class name and case insensitive filesystem */
    public final class C21001 implements LogUtil.IDebug {
        public static final C21001 INSTANCE = new C21001();

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            return "onFlagReset";
        }
    }

    public OplusGestureRegionReduceAppSettingsHandler(Context context, Handler handler, Executor executor) {
        super(context, KEY_GESTURE_REGION_REDUCE_ENABLE, LogUtil.TAG_NAVBAR, TAG, handler, executor, 0);
    }

    @Override // com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler
    public void onFlagApplied(OplusAppSettingsParser.LinearParseResult linearParseResult) {
        NavBarSettingsValueProxy.Companion.setGestureRegionReduceEnableState(getContext(), (int) linearParseResult.getFlag());
        String tag = getTag();
        String subTag = getSubTag();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$parsed = linearParseResult;
        VarHandle.storeStoreFence();
        LogUtil.i$default(tag, subTag, null, anonymousClass1, 4);
    }

    @Override // com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler
    public final void onFlagReset() {
        NavBarSettingsValueProxy.Companion.setGestureRegionReduceEnableState(getContext(), 0);
        LogUtil.i$default(getTag(), getSubTag(), null, C21001.INSTANCE, 4);
    }
}
