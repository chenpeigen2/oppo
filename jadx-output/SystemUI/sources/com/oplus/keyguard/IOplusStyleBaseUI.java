package com.oplus.keyguard;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusStyleBaseUI extends IOplusStyleBase {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback extends IOplusStyleBaseCallback {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class DefaultImpls {
            public static void onBaseUiPluginLoadedSuccess(Callback callback) {
            }

            public static void onBaseUiPluginUnavailable(Callback callback) {
            }

            public static Bundle onCall(Callback callback, String str, Bundle bundle) {
                if (Intrinsics.areEqual(str, "onBaseUiPluginUnavailable")) {
                    ((OplusKeyguardStyleBaseUIControllerImpl) callback).onBaseUiPluginUnavailable();
                    return null;
                }
                if (!Intrinsics.areEqual(str, "onBaseUiPluginLoadedSuccess")) {
                    return null;
                }
                ((OplusKeyguardStyleBaseUIControllerImpl) callback).onBaseUiPluginLoadedSuccess();
                return null;
            }
        }

        @Override // com.oplus.keyguard.IOplusStyleBaseCallback
        Bundle onCall(String str, Bundle bundle);
    }

    Rect getBottomAreaRect();

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ View getView(int i);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ Bundle onCall(String str, Bundle bundle);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void registerCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void unregisterCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);
}
