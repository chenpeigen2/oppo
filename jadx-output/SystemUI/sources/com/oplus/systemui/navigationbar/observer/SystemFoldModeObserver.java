package com.oplus.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemFoldModeObserver extends AbstractObserver {
    private static String SYSTEM_FOLDING_MODE_KEYS = "oplus_system_folding_mode";
    private static String TAG = "SystemFoldModeObserver";
    private AtomicInteger mFolddingMode;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new SystemFoldModeObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SystemFoldModeObserver getInstance() {
            return (SystemFoldModeObserver) SystemFoldModeObserver.instance$delegate.getValue();
        }
    }

    /* renamed from: $r8$lambda$BVEIW0gaOFkei8BivS4i-HTL2-0, reason: not valid java name */
    public static SystemFoldModeObserver m10283$r8$lambda$BVEIW0gaOFkei8BivS4iHTL20() {
        SystemFoldModeObserver systemFoldModeObserver = new SystemFoldModeObserver();
        systemFoldModeObserver.mFolddingMode = new AtomicInteger(-1);
        return systemFoldModeObserver;
    }

    public final int getFoldMode() {
        return this.mFolddingMode.get();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return SYSTEM_FOLDING_MODE_KEYS;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return MultiUserContentHelper.Companion.getGlobalUri(getKey());
    }

    public final boolean isFoldOpen() {
        return this.mFolddingMode.get() == 1;
    }

    public final boolean isFolding() {
        return this.mFolddingMode.get() == 0;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Trace.traceBegin(8L, "SystemFoldModeObserver.onChange");
        Context context = getContext();
        if (context != null) {
            int globalIntValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(context, SYSTEM_FOLDING_MODE_KEYS, -1);
            ExifInterface$$ExternalSyntheticOutline1.m(globalIntValue, "SystemFoldModeObserver onChanged, folddingMode=", TAG);
            if (globalIntValue != this.mFolddingMode.get()) {
                this.mFolddingMode.set(globalIntValue);
                super.onChange(z);
            }
        }
        Trace.traceEnd(8L);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        this.mFolddingMode.set(AbsSettingsValueProxy.Companion.getGlobalIntValue(context, SYSTEM_FOLDING_MODE_KEYS, -1));
    }
}
