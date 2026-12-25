package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyboardShortcutsHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyboardShortcutsHelper";
    private final Context context;
    private final Lazy sharedPreferences$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusKeyboardShortcutsHelper(Context context) {
        this.context = context;
        OplusKeyboardShortcutsHelper$$ExternalSyntheticLambda0 oplusKeyboardShortcutsHelper$$ExternalSyntheticLambda0 = new OplusKeyboardShortcutsHelper$$ExternalSyntheticLambda0();
        oplusKeyboardShortcutsHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.sharedPreferences$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyboardShortcutsHelper$$ExternalSyntheticLambda0);
    }

    private final SharedPreferences getSharedPreferences() {
        return (SharedPreferences) this.sharedPreferences$delegate.getValue();
    }

    public final void addKeyboardUsagePoint(int i) {
        String str = i != -1 ? i != 0 ? i != 1 ? i != 2 ? "" : "mac" : "win" : "android" : "old";
        int i2 = getSharedPreferences().getInt(str, 0);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", "OplusKeyboardShortcutsHelper-->".concat("addKeyboardPoint modelStr:" + str + ", keyboardOpenNum:" + i2));
        }
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putInt(str, i2 + 1);
        editorEdit.apply();
    }

    public final OplusDeviceLayoutConfig getDeviceLayoutConfig() {
        boolean z = this.context.getResources().getConfiguration().orientation == 1;
        boolean zIsFoldOpenNavigationLayout = OplusNavBarUtils.isFoldOpenNavigationLayout(this.context);
        return new OplusDeviceLayoutConfig((zIsFoldOpenNavigationLayout || !z) ? 2 : 1, z, zIsFoldOpenNavigationLayout);
    }
}
