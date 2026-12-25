package com.android.systemui.plugins.qs;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public interface QSQuickEntrance {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CallBack {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class DefaultImpls {
            @Deprecated
            public static void onShowUserSwitcherRefreshRequested(CallBack callBack) {
                CallBack.super.onShowUserSwitcherRefreshRequested();
            }
        }

        default void onShowUserSwitcherRefreshRequested() {
        }

        void onUserInfoChanged(String str, Drawable drawable);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    void addCallBack(CallBack callBack);

    TextView getCarrierView();

    boolean getClickEnable();

    TextView getClockView();

    TextView getDateView();

    void handleClockOnClick();

    void handleDateOnClick();

    void handleEditClick(Function0 function0);

    void handleFgsStopOnClick();

    void handleMoreOnClick();

    void handleQSSettingsOnClick(View view);

    void handleSettingsOnClick(View view);

    void handleUserSwitchClick(View view);

    boolean isShowUserSwitcher();

    void removeCallBack(CallBack callBack);
}
