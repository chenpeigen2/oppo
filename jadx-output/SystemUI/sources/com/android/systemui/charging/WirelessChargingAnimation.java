package com.android.systemui.charging;

import android.os.Message;
import android.util.Log;
import android.util.Slog;
import android.view.WindowManager;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WirelessChargingAnimation {
    public static final boolean DEBUG = Log.isLoggable("WirelessChargingView", 3);
    public static WirelessChargingView mPreviousWirelessChargingView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WirelessChargingView {
        public CentralSurfacesImpl.AnonymousClass6 mCallback;
        public AnonymousClass1 mHandler;
        public WirelessChargingLayout mNextView;
        public WindowManager.LayoutParams mParams;
        public UiEventLogger mUiEventLogger;
        public WirelessChargingLayout mView;
        public WindowManager mWM;
        public WindowManagerProvider mWindowManagerProvider;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class WirelessChargingRippleEvent implements UiEventLogger.UiEventEnum {
            public static final /* synthetic */ WirelessChargingRippleEvent[] $VALUES;
            public static final WirelessChargingRippleEvent WIRELESS_RIPPLE_PLAYED;
            private final int mInt = 830;

            static {
                WirelessChargingRippleEvent wirelessChargingRippleEvent = new WirelessChargingRippleEvent();
                WIRELESS_RIPPLE_PLAYED = wirelessChargingRippleEvent;
                $VALUES = new WirelessChargingRippleEvent[]{wirelessChargingRippleEvent};
            }

            public static WirelessChargingRippleEvent valueOf(String str) {
                return (WirelessChargingRippleEvent) Enum.valueOf(WirelessChargingRippleEvent.class, str);
            }

            public static WirelessChargingRippleEvent[] values() {
                return (WirelessChargingRippleEvent[]) $VALUES.clone();
            }

            public int getId() {
                return this.mInt;
            }
        }

        public final void handleHide() {
            boolean z = WirelessChargingAnimation.DEBUG;
            if (z) {
                Slog.d("WirelessChargingView", "HANDLE HIDE: " + this + " mView=" + this.mView);
            }
            WirelessChargingLayout wirelessChargingLayout = this.mView;
            if (wirelessChargingLayout != null) {
                if (wirelessChargingLayout.getParent() != null) {
                    if (z) {
                        Slog.d("WirelessChargingView", "REMOVE! " + this.mView + " in " + this);
                    }
                    CentralSurfacesImpl.AnonymousClass6 anonymousClass6 = this.mCallback;
                    if (anonymousClass6 != null) {
                        anonymousClass6.this$0.mTopUiController.setRequestTopUi(false, "CentralSurfaces");
                    }
                    this.mWM.removeViewImmediate(this.mView);
                }
                this.mView = null;
            }
        }

        public final void hide(long j) {
            AnonymousClass1 anonymousClass1 = this.mHandler;
            anonymousClass1.removeMessages(1);
            if (WirelessChargingAnimation.DEBUG) {
                Slog.d("WirelessChargingView", "HIDE: " + this);
            }
            anonymousClass1.sendMessageDelayed(Message.obtain(anonymousClass1, 1), j);
        }
    }
}
