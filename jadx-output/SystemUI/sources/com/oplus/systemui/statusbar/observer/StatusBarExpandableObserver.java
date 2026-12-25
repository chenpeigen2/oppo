package com.oplus.systemui.statusbar.observer;

import android.content.Context;
import android.net.Uri;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarExpandableObserver extends AbstractObserver {
    public static volatile StatusBarExpandableObserver sInstance;
    public boolean mIsStatusBarExpandDisableMode;

    public static StatusBarExpandableObserver getInstance() {
        if (sInstance == null) {
            synchronized (StatusBarExpandableObserver.class) {
                try {
                    if (sInstance == null) {
                        StatusBarExpandableObserver statusBarExpandableObserver = new StatusBarExpandableObserver();
                        statusBarExpandableObserver.mIsStatusBarExpandDisableMode = false;
                        sInstance = statusBarExpandableObserver;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return CommonSettingsValueProxy.KEY_STATUSBAR_EXPAND_STATE;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.toSecureUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.mIsStatusBarExpandDisableMode = CommonSettingsValueProxy.getStatusBarExpandDisable(context) == 1;
        if (LogUtil.getNormalDebug()) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_STATUSBAR, "StatusBarExpandableObserver", new StringBuilder("onChange mIsStatusBarExpandDisableMode "), this.mIsStatusBarExpandDisableMode);
        }
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onRegister(Context context) {
        super.onRegister(context);
        this.mIsStatusBarExpandDisableMode = CommonSettingsValueProxy.getStatusBarExpandDisable(context) == 1;
    }
}
