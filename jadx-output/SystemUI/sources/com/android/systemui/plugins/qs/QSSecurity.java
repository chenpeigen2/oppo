package com.android.systemui.plugins.qs;

import android.view.View;
import android.widget.TextView;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public interface QSSecurity {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    void destroy();

    NullableObservableField<CharSequence> getContentText();

    NullableObservableField<Integer> getFooterIconId();

    NullableObservableField<Boolean> getShowSecurity();

    MutableStateFlow getShowSecurityFlow();

    boolean isVpnMode();

    void registerCallBack();

    void setSecurityDialogEvents(View view, TextView textView, TextView textView2);

    void showDeviceMonitoringDialog();

    void unRegisterCallBack();
}
