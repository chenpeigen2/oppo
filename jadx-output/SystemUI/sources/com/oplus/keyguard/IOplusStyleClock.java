package com.oplus.keyguard;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusStyleClock extends IOplusStyleBase {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback extends IOplusStyleBaseCallback {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes.dex */
        public abstract class DefaultImpls {
            public static Bundle onCall(Callback callback, String str, Bundle bundle) {
                if (Intrinsics.areEqual(str, "onClockPluginUnavailable")) {
                    KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1 keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1 = (KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1) callback;
                    keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1.getClass();
                    onClockPluginUnavailable(keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1);
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1.this$0;
                    if (!keyguardStyleClockControllerImpl.isPluginLoaded) {
                        return null;
                    }
                    keyguardStyleClockControllerImpl.isPluginLoaded = false;
                    keyguardStyleClockControllerImpl.setCachedOneShotSessionActive(false);
                    KeyguardStyleClockControllerImpl.access$notifyClockPluginUnloaded(keyguardStyleClockControllerImpl);
                    KeyguardStyleClockConfigRecord.INSTANCE.getClass();
                    KeyguardStyleClockConfigRecord.resetRecord();
                    return null;
                }
                if (!Intrinsics.areEqual(str, "onClockPluginLoadedSuccess")) {
                    return null;
                }
                KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1 keyguardStyleClockControllerImpl$keyguardStyleClockCallback$12 = (KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1) callback;
                keyguardStyleClockControllerImpl$keyguardStyleClockCallback$12.getClass();
                onClockPluginLoadedSuccess(keyguardStyleClockControllerImpl$keyguardStyleClockCallback$12);
                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl2 = keyguardStyleClockControllerImpl$keyguardStyleClockCallback$12.this$0;
                Handler handler = keyguardStyleClockControllerImpl2.mainHandler;
                KeyguardStyleClockControllerImpl.AnonymousClass5 anonymousClass5 = new KeyguardStyleClockControllerImpl.AnonymousClass5(6);
                anonymousClass5.this$0 = keyguardStyleClockControllerImpl2;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass5);
                return null;
            }

            public static void onClockPluginLoadedSuccess(Callback callback) {
            }

            public static void onClockPluginUnavailable(Callback callback) {
            }
        }

        @Override // com.oplus.keyguard.IOplusStyleBaseCallback
        Bundle onCall(String str, Bundle bundle);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    Rect getClockVisibleRect(Bundle bundle);

    String getDumpMessage(String[] strArr);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ View getView(int i);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ Bundle onCall(String str, Bundle bundle);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void registerCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);

    void registerEditCallback(IOplusStyleClockEditCallback iOplusStyleClockEditCallback);

    void setAodEnableEnergySaving(boolean z);

    void setAodStyleType(int i);

    void setDualClockEnable(boolean z);

    void setFont(String str);

    void setKgdUnlockToAodClockAnimEnabled(boolean z);

    void setOneShotProgress(float f);

    void setTextPng(ArrayList<Bitmap> arrayList);

    void setTime(long j);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void unregisterCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);

    void unregisterEditCallback(IOplusStyleClockEditCallback iOplusStyleClockEditCallback);
}
