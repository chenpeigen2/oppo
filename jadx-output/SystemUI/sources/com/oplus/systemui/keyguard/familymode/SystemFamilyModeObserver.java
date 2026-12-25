package com.oplus.systemui.keyguard.familymode;

import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SystemFamilyModeObserver extends AbstractObserver {
    private static String SYSTEM_FAMILY_MODE_KEYS = "oplus_system_family_defend";
    private static String TAG = "SystemFamilyModeObserver";
    public int mFamilyMode;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new SystemFamilyModeObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SystemFamilyModeObserver getInstance() {
            return (SystemFamilyModeObserver) SystemFamilyModeObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return SYSTEM_FAMILY_MODE_KEYS;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return MultiUserContentHelper.Companion.getSystemUri(getKey());
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Trace.traceBegin(8L, "SystemFamilyModeObserver.onChange");
        Context context = getContext();
        if (context != null) {
            int systemIntValue = (AbsSettingsValueProxy.Companion.getSystemIntValue(context, SYSTEM_FAMILY_MODE_KEYS, -1, 0) & 3840) >> 8;
            ExifInterface$$ExternalSyntheticOutline1.m("SystemFamilyModeObserver onChanged, familyMode=", systemIntValue, this.mFamilyMode, " ，mFamilyMode=", TAG);
            if (systemIntValue != this.mFamilyMode) {
                this.mFamilyMode = systemIntValue;
                super.onChange(z);
            }
        }
        Trace.traceEnd(8L);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        this.mFamilyMode = (AbsSettingsValueProxy.Companion.getSystemIntValue(context, SYSTEM_FAMILY_MODE_KEYS, -1, 0) & 3840) >> 8;
    }
}
