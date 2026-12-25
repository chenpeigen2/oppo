package com.oplus.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyboardShortModelObserver extends AbstractObserver {
    private static final String TAG = "OplusKeyboardShortModelObserver";
    public static final OplusKeyboardShortModelObserver INSTANCE = new OplusKeyboardShortModelObserver();
    public static int mKeyboardShortModel = -1;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return NavBarSettingsValueProxy.KEY_KEYBOARD_SHORT_MODEL;
    }

    public final int getKeyboardShortModel() {
        return mKeyboardShortModel;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return MultiUserContentHelper.Companion.getGlobalUri(getKey());
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        mKeyboardShortModel = NavBarSettingsValueProxy.Companion.getKeyboardShortModel(context);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            KeyguardService$$ExternalSyntheticOutline0.m(mKeyboardShortModel, "onChange mKeyboardShortModel:", "OplusKeyboardShortModelObserver-->", "SystemUi--KeyBoard");
        }
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        mKeyboardShortModel = NavBarSettingsValueProxy.Companion.getKeyboardShortModel(context);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            KeyguardService$$ExternalSyntheticOutline0.m(mKeyboardShortModel, "onRegister mKeyboardShortModel:", "OplusKeyboardShortModelObserver-->", "SystemUi--KeyBoard");
        }
    }
}
