package com.oplus.systemui.keyguard.observer;

import android.content.Context;
import android.net.Uri;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LauncherOverlaySceneObserver extends AbstractObserver {
    public static final LauncherOverlaySceneObserver INSTANCE = new LauncherOverlaySceneObserver();
    private static final String OBSERVER_KEY = "overlay_launcher_scene";
    private static final String TAG = "LauncherOverlaySceneObserver";
    public static int isOverlaySceneState;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return OBSERVER_KEY;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSecureUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Context context = getContext();
        isOverlaySceneState = context != null ? MultiUserContentHelper.Companion.getSecureIntValue(context, OBSERVER_KEY, 0) : 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(isOverlaySceneState, "LauncherOverlaySceneObserver change isOverlaySceneState=", "LauncherOverlaySceneObserver-->", "SystemUi--Keyguard");
        }
    }
}
