package com.android.systemui.keyboard.stickykeys.ui;

import android.app.Dialog;
import android.view.Display;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyboard.stickykeys.StickyKeysLogger;
import com.android.systemui.keyboard.stickykeys.shared.model.Locked;
import com.android.systemui.keyboard.stickykeys.shared.model.ModifierKey;
import com.android.systemui.keyboard.stickykeys.ui.viewmodel.StickyKeysIndicatorViewModel;
import com.android.systemui.settings.DisplayTracker;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StickyKeysIndicatorCoordinator {
    private final CoroutineScope applicationScope;
    private Map<Integer, Dialog> dialogs = new LinkedHashMap();
    private final DisplayTracker displayTracker;
    private final StickyKeyDialogFactory stickyKeyDialogFactory;
    private final StickyKeysLogger stickyKeysLogger;
    private final StickyKeysIndicatorViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.stickykeys.ui.StickyKeysIndicatorCoordinator$startListening$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyboard.stickykeys.ui.StickyKeysIndicatorCoordinator$startListening$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02061 implements FlowCollector {
            public /* synthetic */ StickyKeysIndicatorCoordinator this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Map<ModifierKey, Locked> map = (Map) obj;
                StickyKeysIndicatorCoordinator stickyKeysIndicatorCoordinator = this.this$0;
                stickyKeysIndicatorCoordinator.stickyKeysLogger.logNewUiState(map);
                int i = 0;
                if (map.isEmpty()) {
                    Display[] allDisplays = stickyKeysIndicatorCoordinator.displayTracker.getAllDisplays();
                    int length = allDisplays.length;
                    while (i < length) {
                        Display display = allDisplays[i];
                        Dialog dialog = (Dialog) stickyKeysIndicatorCoordinator.dialogs.get(Boxing.boxInt(display.getDisplayId()));
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        stickyKeysIndicatorCoordinator.dialogs.put(Boxing.boxInt(display.getDisplayId()), null);
                        i++;
                    }
                } else {
                    Display[] allDisplays2 = stickyKeysIndicatorCoordinator.displayTracker.getAllDisplays();
                    ArrayList arrayList = new ArrayList();
                    for (Display display2 : allDisplays2) {
                        if (stickyKeysIndicatorCoordinator.dialogs.get(Boxing.boxInt(display2.getDisplayId())) == null) {
                            arrayList.add(display2);
                        }
                    }
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        Display display3 = (Display) obj2;
                        Dialog dialogCreate = stickyKeysIndicatorCoordinator.stickyKeyDialogFactory.create(display3, stickyKeysIndicatorCoordinator.viewModel);
                        stickyKeysIndicatorCoordinator.dialogs.put(Boxing.boxInt(display3.getDisplayId()), dialogCreate);
                        dialogCreate.show();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StickyKeysIndicatorCoordinator.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow indicatorContent = StickyKeysIndicatorCoordinator.this.viewModel.getIndicatorContent();
                StickyKeysIndicatorCoordinator stickyKeysIndicatorCoordinator = StickyKeysIndicatorCoordinator.this;
                C02061 c02061 = new C02061();
                c02061.this$0 = stickyKeysIndicatorCoordinator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (indicatorContent.collect(c02061, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public StickyKeysIndicatorCoordinator(CoroutineScope coroutineScope, StickyKeyDialogFactory stickyKeyDialogFactory, StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel, StickyKeysLogger stickyKeysLogger, DisplayTracker displayTracker) {
        this.applicationScope = coroutineScope;
        this.stickyKeyDialogFactory = stickyKeyDialogFactory;
        this.viewModel = stickyKeysIndicatorViewModel;
        this.stickyKeysLogger = stickyKeysLogger;
        this.displayTracker = displayTracker;
    }

    public final void startListening() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
