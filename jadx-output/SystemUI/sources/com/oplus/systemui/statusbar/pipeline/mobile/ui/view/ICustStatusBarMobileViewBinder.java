package com.oplus.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import android.view.ViewGroup;
import com.android.systemui.statusbar.pipeline.OplusMobileSignalEx;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import com.oplus.systemui.statusbar.phone.signal.widget.OplusModernStatusBarMobileView;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ICustStatusBarMobileViewBinder {
    OplusMobileSignalEx.OplusMobileViewBinding bindCustEx(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Flow flow, StateFlow stateFlow, MobileViewLogger mobileViewLogger);

    OplusModernStatusBarMobileView fromContext(Context context);
}
