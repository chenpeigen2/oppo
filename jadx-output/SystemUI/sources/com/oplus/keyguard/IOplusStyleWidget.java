package com.oplus.keyguard;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleWidgetUIControllerImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusStyleWidget extends IOplusStyleBase {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String LOAD_REASON_FOR_INSTANT_PLATFORM_UPDATE = "instant_platform_update";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback extends IOplusStyleBaseCallback {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes2.dex */
        public abstract class DefaultImpls {
            public static Bundle onCall(Callback callback, String str, Bundle bundle) {
                if (Intrinsics.areEqual(str, "onWidgetPluginUnavailable")) {
                    KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIControllerImpl = (KeyguardStyleWidgetUIControllerImpl) callback;
                    keyguardStyleWidgetUIControllerImpl.getClass();
                    onWidgetPluginUnavailable(keyguardStyleWidgetUIControllerImpl);
                    return null;
                }
                if (!Intrinsics.areEqual(str, "onWidgetPluginLoadedSuccess")) {
                    return null;
                }
                KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIControllerImpl2 = (KeyguardStyleWidgetUIControllerImpl) callback;
                keyguardStyleWidgetUIControllerImpl2.getClass();
                onWidgetPluginLoadedSuccess(keyguardStyleWidgetUIControllerImpl2);
                return null;
            }

            public static void onWidgetPluginLoadedSuccess(Callback callback) {
            }

            public static void onWidgetPluginUnavailable(Callback callback) {
            }
        }

        @Override // com.oplus.keyguard.IOplusStyleBaseCallback
        Bundle onCall(String str, Bundle bundle);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String LOAD_REASON_FOR_INSTANT_PLATFORM_UPDATE = "instant_platform_update";
    }

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ View getView(int i);

    int getWidgetRow();

    Rect getWidgetsVisibleRect();

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ Bundle onCall(String str, Bundle bundle);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void registerCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);

    void setAodStyleType(int i);

    void setDualClockEnable(boolean z);

    void setFestivalWallpaperEnable(boolean z);

    void setPictorialAutoPlayEnable(boolean z);

    void setSpecialModeNotSupportWidgets(boolean z);

    void tryLoadWidgetPlugin(String str);

    @Override // com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void unregisterCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);
}
