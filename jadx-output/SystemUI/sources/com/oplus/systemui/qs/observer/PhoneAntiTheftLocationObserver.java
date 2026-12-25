package com.oplus.systemui.qs.observer;

import android.content.Context;
import android.net.Uri;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PhoneAntiTheftLocationObserver extends AbstractObserver {
    private static final String TAG = "PhoneAntiTheftLocationObserver";
    public volatile boolean mIsPhoneAntiTheftLocation;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new PhoneAntiTheftLocationObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final PhoneAntiTheftLocationObserver getInstance() {
            return (PhoneAntiTheftLocationObserver) PhoneAntiTheftLocationObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return QsSettingsValueProxy.KEY_PHONE_ANTI_THEFT_LOCATION;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.mIsPhoneAntiTheftLocation = QsSettingsValueProxy.Companion.isPhoneAntiTheftLocationOn(context);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("PhoneAntiTheftLocationObserver mIsPhoneAntiTheftLocation =", this.mIsPhoneAntiTheftLocation), null, 8);
        super.onChange(z);
    }
}
