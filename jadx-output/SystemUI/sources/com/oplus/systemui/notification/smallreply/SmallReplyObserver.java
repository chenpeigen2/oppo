package com.oplus.systemui.notification.smallreply;

import android.content.Context;
import android.net.Uri;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SmallReplyObserver extends AbstractObserver {
    private static final String SMALL_REPLY_SETTINGS = "small_reply_settings";
    private static final String TAG = "SmallReplyObserver";
    public boolean smallReplyEnable;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new SmallReplyObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SmallReplyObserver getInstance() {
            return (SmallReplyObserver) SmallReplyObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return SMALL_REPLY_SETTINGS;
    }

    public final boolean getSmallReplyEnable() {
        return this.smallReplyEnable;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Context context = getContext();
        if (context != null) {
            updateSmallReplyState(context);
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        updateSmallReplyState(context);
    }

    public final void updateSmallReplyState(Context context) {
        boolean z = AbsSettingsValueProxy.Companion.getSystemIntValue(context, SMALL_REPLY_SETTINGS, DefaultFloatReplyStateObserver.Companion.getInstance().getDefaultFloatReplyReplyState(), -2) == 1;
        this.smallReplyEnable = z;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("updateSmallReplyState smallReplyEnable=", z), null, 8);
    }
}
