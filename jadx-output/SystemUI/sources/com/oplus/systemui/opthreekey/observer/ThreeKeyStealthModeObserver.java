package com.oplus.systemui.opthreekey.observer;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ThreeKeyStealthModeObserver extends ContentObserver {
    public static final String INTENT_ACTION_STEALTH_MODE_DETAIL = "oplus.safecenter.intent.action.STEALTH_INTRODUCE_ACTIVITY";
    public static final String INTENT_PACKAGE_STEALTH_MODE_DETAIL = "com.oplus.safecenter";
    public static final String STEALTH_MODE = "stealth_security_mode";
    private static final String TAG = "StealthModeObserver";
    private final AtomicReference<Context> mApplicationContext;
    private final AtomicBoolean mIsRegistered;
    private final AtomicBoolean mIsStealthModeOn;
    private final LinkedHashSet<Consumer<Boolean>> mObservers;
    private final Uri mStealthModeUri;
    public static final Companion Companion = new Companion();
    public static final String INTENT_ACTIVITY_STEALTH_MODE_DETAIL = "com.oplus.safecenter.stealth.StealthIntroduceActivity";
    private static final ComponentName INTENT_COMPONENT_STEALTH_MODE_DETAIL = new ComponentName("com.oplus.safecenter", INTENT_ACTIVITY_STEALTH_MODE_DETAIL);
    private static final Lazy Instance$delegate = LazyKt__LazyJVMKt.lazy(new ThreeKeyStealthModeObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final ComponentName getINTENT_COMPONENT_STEALTH_MODE_DETAIL() {
            return ThreeKeyStealthModeObserver.INTENT_COMPONENT_STEALTH_MODE_DETAIL;
        }

        public final ThreeKeyStealthModeObserver getInstance() {
            return (ThreeKeyStealthModeObserver) ThreeKeyStealthModeObserver.Instance$delegate.getValue();
        }

        public final Intent getStealthModeDetailIntent() {
            return new Intent(ThreeKeyStealthModeObserver.INTENT_ACTION_STEALTH_MODE_DETAIL).setPackage("com.oplus.safecenter").setComponent(getINTENT_COMPONENT_STEALTH_MODE_DETAIL());
        }

        public final boolean isStealthModeOn(Context context) {
            VolumeFeatureOption.INSTANCE.getClass();
            return VolumeFeatureOption.isSupportsStealthMode() && Settings.Global.getInt(context.getContentResolver(), "stealth_security_mode", -1) == 1;
        }
    }

    public ThreeKeyStealthModeObserver(Handler handler) {
        super(handler);
        this.mStealthModeUri = Settings.Global.getUriFor("stealth_security_mode");
        this.mIsStealthModeOn = new AtomicBoolean(false);
        this.mIsRegistered = new AtomicBoolean(false);
        this.mObservers = new LinkedHashSet<>();
        this.mApplicationContext = new AtomicReference<>();
    }

    public static final ThreeKeyStealthModeObserver getInstance() {
        return Companion.getInstance();
    }

    public static final Intent getStealthModeDetailIntent() {
        return Companion.getStealthModeDetailIntent();
    }

    public final boolean addObserver(Context context, Consumer<Boolean> consumer) {
        boolean zAdd;
        synchronized (this.mObservers) {
            try {
                this.mApplicationContext.compareAndSet(null, context != null ? context.getApplicationContext() : null);
                if (this.mObservers.isEmpty()) {
                    internalRegisterObserve(this.mApplicationContext.get());
                }
                zAdd = this.mObservers.add(consumer);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAdd;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void internalRegisterObserve(android.content.Context r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L6d
            android.net.Uri r0 = r3.mStealthModeUri
            if (r0 == 0) goto L1b
            com.oplusos.systemui.common.feature.VolumeFeatureOption r0 = com.oplusos.systemui.common.feature.VolumeFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.VolumeFeatureOption.isSupportsStealthMode()
            if (r0 == 0) goto L1b
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.mIsRegistered
            boolean r0 = r0.get()
            if (r0 != 0) goto L1b
            r0 = r4
            goto L1c
        L1b:
            r0 = 0
        L1c:
            if (r0 != 0) goto L1f
            goto L6d
        L1f:
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L34
            java.lang.String r0 = "Volume"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L34
            java.lang.String r0 = "SystemUi--Volume"
            java.lang.String r1 = "StealthModeObserver-->internalRegisterObserve:"
            android.util.Log.d(r0, r1)
        L34:
            android.content.ContentResolver r0 = r4.getContentResolver()
            if (r0 == 0) goto L62
            android.net.Uri r1 = r3.mStealthModeUri     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L45
            r2 = 0
            r0.registerContentObserver(r1, r2, r3)     // Catch: java.lang.Throwable -> L43
            goto L45
        L43:
            r0 = move-exception
            goto L4c
        L45:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L43
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L43
            goto L54
        L4c:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L54:
            boolean r1 = r0 instanceof kotlin.Result.Failure
            if (r1 != 0) goto L60
            kotlin.Unit r0 = (kotlin.Unit) r0
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.mIsRegistered
            r1 = 1
            r0.set(r1)
        L60:
            kotlin.Result r0 = new kotlin.Result
        L62:
            java.util.concurrent.atomic.AtomicBoolean r3 = r3.mIsStealthModeOn
            com.oplus.systemui.opthreekey.observer.ThreeKeyStealthModeObserver$Companion r0 = com.oplus.systemui.opthreekey.observer.ThreeKeyStealthModeObserver.Companion
            boolean r4 = r0.isStealthModeOn(r4)
            r3.set(r4)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.opthreekey.observer.ThreeKeyStealthModeObserver.internalRegisterObserve(android.content.Context):void");
    }

    public final void internalUnregisterObserve(Context context) {
        ContentResolver contentResolver;
        if (this.mIsRegistered.compareAndSet(true, false)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", "StealthModeObserver-->internalUnregisterObserve:");
            }
            if (context == null || (contentResolver = context.getContentResolver()) == null) {
                return;
            }
            try {
                contentResolver.unregisterContentObserver(this);
                Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final boolean isStealthModeOn() {
        VolumeFeatureOption.INSTANCE.getClass();
        return VolumeFeatureOption.isSupportsStealthMode() && this.mIsStealthModeOn.get();
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        super.onChange(z, uri);
        Context context = this.mApplicationContext.get();
        if (context != null) {
            Uri uri2 = this.mStealthModeUri;
            if (uri2 == null || !uri2.equals(uri)) {
                context = null;
            }
            if (context == null) {
                return;
            }
            Companion.getClass();
            int i = Settings.Global.getInt(context.getContentResolver(), "stealth_security_mode", -1);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                KeyguardService$$ExternalSyntheticOutline0.m(i, "current stealth mode state: ", "StealthModeObserver-->", "SystemUi--Volume");
            }
            if (i == -1) {
                return;
            }
            boolean z2 = i == 1;
            if (this.mIsStealthModeOn.compareAndSet(!z2, z2)) {
                synchronized (this.mObservers) {
                    Iterator<T> it = this.mObservers.iterator();
                    while (it.hasNext()) {
                        ((Consumer) it.next()).accept(Boolean.valueOf(z2));
                    }
                }
            }
        }
    }

    public final boolean removeObserver(Context context, Consumer<Boolean> consumer) {
        boolean zRemove;
        synchronized (this.mObservers) {
            try {
                this.mApplicationContext.compareAndSet(null, context != null ? context.getApplicationContext() : null);
                zRemove = this.mObservers.remove(consumer);
                if (this.mObservers.isEmpty()) {
                    internalUnregisterObserve(this.mApplicationContext.get());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zRemove;
    }

    public static final boolean isStealthModeOn(Context context) {
        return Companion.isStealthModeOn(context);
    }
}
