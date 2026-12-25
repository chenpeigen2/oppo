package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RedOneStyleObserver extends AbstractObserver {
    private static final String TAG = "RedOneStyleObserver";
    public volatile boolean isRedOneStyle;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new RedOneStyleObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final RedOneStyleObserver getInstance() {
            return (RedOneStyleObserver) RedOneStyleObserver.instance$delegate.getValue();
        }
    }

    public static final RedOneStyleObserver getInstance() {
        return Companion.getInstance();
    }

    public final void addListener(Context context, IObserverListener iObserverListener) {
        boolean zIsEmpty = getMListeners().isEmpty();
        super.addListener(iObserverListener);
        if (zIsEmpty) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "RedOneStyleObserver-->addListener: first listener, register");
            }
            register(context, false);
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return CommonSettingsValueProxy.ONRPLUS_RED_ONE_ENABLE;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.isRedOneStyle = CommonSettingsValueProxy.Companion.getRedOneStyle(context) == 1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("RedOneStyleObserver changed: isRedOneStyle = ", "RedOneStyleObserver-->", "SystemUi--QuickSettings", this.isRedOneStyle);
        }
        super.onChange(z);
    }

    public final void removeListener(Context context, IObserverListener iObserverListener) {
        super.removeListener(iObserverListener);
        if (getMListeners().isEmpty()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "RedOneStyleObserver-->removeListener: no listener left, unregister");
            }
            unregister(context);
        }
    }
}
