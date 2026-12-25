package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationScrollViewBinder extends FlowDumperImpl {
    private final CoroutineContext androidUiDispatcher;
    private final NotificationScrollView view;
    private final MutableStateFlow viewLeftOffset;
    private final NotificationScrollViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationScrollViewBinder$bindWhileAttached$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements DisposableHandle {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
        }
    }

    public NotificationScrollViewBinder(DumpManager dumpManager, CoroutineContext coroutineContext, NotificationScrollView notificationScrollView, NotificationScrollViewModel.Factory factory) {
        super(dumpManager, null);
        this.androidUiDispatcher = coroutineContext;
        this.view = notificationScrollView;
        this.viewModelFactory = factory;
        this.viewLeftOffset = (MutableStateFlow) dumpValue(StateFlowKt.MutableStateFlow(0), "viewLeftOffset");
    }

    public final DisposableHandle bindWhileAttached() {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
        return AnonymousClass1.INSTANCE;
    }
}
