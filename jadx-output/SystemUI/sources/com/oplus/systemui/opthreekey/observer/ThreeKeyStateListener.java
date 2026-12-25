package com.oplus.systemui.opthreekey.observer;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.databinding.Observable;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.NonNullObservableField;
import com.oplus.systemui.volume.repository.RingModeRepository;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ThreeKeyStateListener {
    public AtomicReference mApplicationContext;
    public AtomicInteger mCustomThreeKeyMode;
    public AnonymousClass1 mCustomThreeKeyModeUpdater;
    public InternalHandler mHandler;
    public NonNullObservableField mIsStealthModeOn;
    public Set mObservers;
    public SettingObserver mSettingObserver;
    public ThreeKeyStateListener$$ExternalSyntheticLambda0 mStealModeCallback;
    public NonNullObservableField mThreeKeyMode;
    public AnonymousClass1 mThreeKeyModeUpdater;
    public NonNullObservableField mThreeKeyPosition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 extends Observable.OnPropertyChangedCallback {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ThreeKeyStateListener this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPropertyChanged(androidx.databinding.Observable r5, int r6) {
            /*
                r4 = this;
                int r5 = r4.$r8$classId
                switch(r5) {
                    case 0: goto L25;
                    default: goto L5;
                }
            L5:
                com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener r4 = r4.this$0
                com.android.systemui.plugins.qs.NonNullObservableField r5 = r4.mThreeKeyMode
                java.lang.Object r5 = r5.get()
                java.lang.Integer r5 = (java.lang.Integer) r5
                r5.getClass()
                com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener$InternalHandler r4 = r4.mHandler
                int r6 = com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener.InternalHandler.$r8$clinit
                r6 = 101(0x65, float:1.42E-43)
                r4.removeMessages(r6)
                r6 = 100
                android.os.Message r5 = r4.obtainMessage(r6, r5)
                r4.sendMessage(r5)
                return
            L25:
                com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener r4 = r4.this$0
                com.android.systemui.plugins.qs.NonNullObservableField r5 = r4.mThreeKeyPosition
                java.lang.Object r5 = r5.get()
                java.lang.Integer r5 = (java.lang.Integer) r5
                int r5 = r5.intValue()
                com.oplusos.systemui.common.feature.VolumeFeatureOption r6 = com.oplusos.systemui.common.feature.VolumeFeatureOption.INSTANCE
                r6.getClass()
                boolean r6 = com.oplusos.systemui.common.feature.VolumeFeatureOption.isSupportsStealthMode()
                r0 = 1
                r1 = 2
                r2 = 3
                r3 = -1
                if (r6 == 0) goto L58
                com.android.systemui.plugins.qs.NonNullObservableField r6 = r4.mIsStealthModeOn
                java.lang.Object r6 = r6.get()
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L52
                r0 = 5
                goto L64
            L52:
                if (r5 != r1) goto L55
                goto L64
            L55:
                if (r5 != r2) goto L63
                goto L61
            L58:
                if (r5 != r0) goto L5b
                goto L64
            L5b:
                if (r5 != r1) goto L5f
                r0 = r1
                goto L64
            L5f:
                if (r5 != r2) goto L63
            L61:
                r0 = r2
                goto L64
            L63:
                r0 = r3
            L64:
                if (r0 == r3) goto L6f
                com.android.systemui.plugins.qs.NonNullObservableField r4 = r4.mThreeKeyMode
                java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                r4.set(r5)
            L6f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener.AnonymousClass1.onPropertyChanged(androidx.databinding.Observable, int):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class InternalHandler extends Handler {
        public static final /* synthetic */ int $r8$clinit = 0;

        public InternalHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 100 || i == 101) {
                int iIntValue = ((Integer) message.obj).intValue();
                ThreeKeyStateListener threeKeyStateListener = ThreeKeyStateListener.this;
                int andSet = threeKeyStateListener.mCustomThreeKeyMode.getAndSet(iIntValue);
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "ThreeKeyStateListener", TextFieldBuffer$$ExternalSyntheticOutline0.m(iIntValue, andSet, "notifyObservers: currentState = ", ", prevState = "));
                }
                Iterator it = threeKeyStateListener.mObservers.stream().iterator();
                while (it.hasNext()) {
                    ((ThreeKeyStateObserver) it.next()).stateChange(iIntValue);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SettingObserver extends ContentObserver {
        public final Uri mAlertSliderUri;
        public final AtomicBoolean mIsRegistered;

        public SettingObserver() {
            super(ThreeKeyStateListener.this.mHandler);
            this.mAlertSliderUri = Settings.Global.getUriFor(RingModeRepository.ALERT_SLIDER_MODE);
            this.mIsRegistered = new AtomicBoolean(false);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            Uri uri2;
            super.onChange(z, uri);
            Context context = (Context) ThreeKeyStateListener.this.mApplicationContext.get();
            if (context == null || (uri2 = this.mAlertSliderUri) == null || !uri2.equals(uri)) {
                return;
            }
            int i = Settings.Global.getInt(context.getContentResolver(), RingModeRepository.ALERT_SLIDER_MODE, -1);
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "current threeKeyStatus : ", LogUtil.TAG_VOLUME, "ThreeKeyStateListener");
            }
            if (i == -1) {
                return;
            }
            ThreeKeyStateListener.this.mThreeKeyPosition.set(Integer.valueOf(i));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract class Singleton {
        public static final ThreeKeyStateListener INSTANCE;

        static {
            ThreeKeyStateListener threeKeyStateListener = new ThreeKeyStateListener();
            threeKeyStateListener.mApplicationContext = new AtomicReference();
            threeKeyStateListener.mCustomThreeKeyMode = new AtomicInteger(-1);
            threeKeyStateListener.mObservers = new HashSet();
            InternalHandler internalHandler = threeKeyStateListener.new InternalHandler(Looper.getMainLooper());
            threeKeyStateListener.mHandler = internalHandler;
            threeKeyStateListener.mSettingObserver = threeKeyStateListener.new SettingObserver();
            NonNullObservableField nonNullObservableField = new NonNullObservableField(Boolean.FALSE);
            threeKeyStateListener.mIsStealthModeOn = nonNullObservableField;
            NonNullObservableField nonNullObservableField2 = new NonNullObservableField(-1);
            threeKeyStateListener.mThreeKeyPosition = nonNullObservableField2;
            threeKeyStateListener.mThreeKeyMode = new NonNullObservableField(-1);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = threeKeyStateListener;
            VarHandle.storeStoreFence();
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.this$0 = threeKeyStateListener;
            VarHandle.storeStoreFence();
            threeKeyStateListener.mCustomThreeKeyModeUpdater = anonymousClass12;
            ThreeKeyStateListener$$ExternalSyntheticLambda0 threeKeyStateListener$$ExternalSyntheticLambda0 = new ThreeKeyStateListener$$ExternalSyntheticLambda0();
            threeKeyStateListener$$ExternalSyntheticLambda0.f$0 = internalHandler;
            VarHandle.storeStoreFence();
            threeKeyStateListener.mStealModeCallback = threeKeyStateListener$$ExternalSyntheticLambda0;
            nonNullObservableField.addOnPropertyChangedCallback(anonymousClass1);
            nonNullObservableField2.addOnPropertyChangedCallback(anonymousClass1);
            VarHandle.storeStoreFence();
            INSTANCE = threeKeyStateListener;
        }
    }

    public static ThreeKeyStateListener getInstance() {
        return Singleton.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getThreeKeyMode(android.content.Context r5) {
        /*
            android.content.ContentResolver r5 = r5.getContentResolver()
            java.lang.String r0 = "alert_slider_mode"
            r1 = -1
            int r5 = android.provider.Settings.Global.getInt(r5, r0, r1)
            com.oplusos.systemui.common.feature.VolumeFeatureOption r0 = com.oplusos.systemui.common.feature.VolumeFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.VolumeFeatureOption.isSupportsStealthMode()
            r2 = 2
            r3 = 3
            r4 = 1
            if (r0 == 0) goto L23
            if (r5 != r4) goto L1d
            r5 = 5
            return r5
        L1d:
            if (r5 != r2) goto L20
            goto L25
        L20:
            if (r5 != r3) goto L2c
            goto L2b
        L23:
            if (r5 != r4) goto L26
        L25:
            return r4
        L26:
            if (r5 != r2) goto L29
            return r2
        L29:
            if (r5 != r3) goto L2c
        L2b:
            return r3
        L2c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener.getThreeKeyMode(android.content.Context):int");
    }

    public final void addObserver(Context context, ThreeKeyStateObserver threeKeyStateObserver) {
        Context context2;
        if (context != null) {
            this.mApplicationContext.compareAndSet(null, context.getApplicationContext());
        }
        if (this.mObservers.isEmpty() && (context2 = (Context) this.mApplicationContext.get()) != null) {
            ThreeKeyStealthModeObserver.getInstance().addObserver(context2, this.mStealModeCallback);
            SettingObserver settingObserver = this.mSettingObserver;
            settingObserver.getClass();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "ThreeKeyStateListener", "register : ");
            }
            if (settingObserver.mAlertSliderUri != null && settingObserver.mIsRegistered.compareAndSet(false, true)) {
                context2.getContentResolver().registerContentObserver(settingObserver.mAlertSliderUri, false, settingObserver, -2);
                ThreeKeyStateListener.this.mIsStealthModeOn.set(Boolean.valueOf(ThreeKeyStealthModeObserver.getInstance().isStealthModeOn()));
                ThreeKeyStateListener.this.mThreeKeyPosition.set(Integer.valueOf(Settings.Global.getInt(context2.getContentResolver(), RingModeRepository.ALERT_SLIDER_MODE, -1)));
                ThreeKeyStateListener threeKeyStateListener = ThreeKeyStateListener.this;
                threeKeyStateListener.mCustomThreeKeyMode.set(((Integer) threeKeyStateListener.mThreeKeyMode.get()).intValue());
                ThreeKeyStateListener threeKeyStateListener2 = ThreeKeyStateListener.this;
                threeKeyStateListener2.mThreeKeyMode.addOnPropertyChangedCallback(threeKeyStateListener2.mCustomThreeKeyModeUpdater);
            }
        }
        this.mObservers.add(threeKeyStateObserver);
    }

    public final void removeObserver(Context context, ThreeKeyStateObserver threeKeyStateObserver) {
        Context context2;
        if (context != null) {
            this.mApplicationContext.compareAndSet(null, context.getApplicationContext());
        }
        this.mObservers.remove(threeKeyStateObserver);
        if (!this.mObservers.isEmpty() || (context2 = (Context) this.mApplicationContext.get()) == null) {
            return;
        }
        SettingObserver settingObserver = this.mSettingObserver;
        if (settingObserver.mIsRegistered.compareAndSet(true, false)) {
            context2.getContentResolver().unregisterContentObserver(ThreeKeyStateListener.this.mSettingObserver);
            ThreeKeyStateListener threeKeyStateListener = ThreeKeyStateListener.this;
            threeKeyStateListener.mThreeKeyMode.removeOnPropertyChangedCallback(threeKeyStateListener.mCustomThreeKeyModeUpdater);
        }
        ThreeKeyStealthModeObserver.getInstance().removeObserver(context2, this.mStealModeCallback);
    }

    public int getThreeKeyMode() {
        return this.mCustomThreeKeyMode.get();
    }
}
