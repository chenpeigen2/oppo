package com.oplus.systemui.notification.lockscreen;

import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LockScreenExpandOriginController {
    public static final Companion Companion = new Companion();
    private static final String EXPAND_TO_STACK_KEY = "expand_to_stack_key";
    private static final String TAG = "LockScreenExpandOriginController";
    private final Lazy lockScreenNotificationExtStateManager;
    private final CoroutineScope mainScope;
    private String markedGroupKey;
    private final Lazy notificationKeyguardHelper;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.LockScreenExpandOriginController$1, reason: invalid class name */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ LockScreenExpandOriginController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            super.onStateChanged(i);
            if (i != 1) {
                this.this$0.clear("exitKeyguard");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.LockScreenExpandOriginController$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.lockscreen.LockScreenExpandOriginController$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ LockScreenExpandOriginController this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Bundle extra = ((ILockScreenExtStateController.ExtStateEvent) obj).getExtra();
                if (extra != null) {
                    LockScreenExpandOriginController.Companion.getClass();
                    String string = extra.getString(LockScreenExpandOriginController.EXPAND_TO_STACK_KEY);
                    if (string != null) {
                        LockScreenExpandOriginController.access$mark(this.this$0, string);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LockScreenExpandOriginController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow extStateEvent = ((LockScreenNotificationExtStateManager) LockScreenExpandOriginController.this.lockScreenNotificationExtStateManager.get()).getExtStateEvent();
                LockScreenExpandOriginController lockScreenExpandOriginController = LockScreenExpandOriginController.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = lockScreenExpandOriginController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (extStateEvent.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String resolveNotificationKey(ExpandableNotificationRow expandableNotificationRow) {
            StatusBarNotification sbn;
            if (expandableNotificationRow == null || expandableNotificationRow.isChildInGroup()) {
                return null;
            }
            if (!expandableNotificationRow.mIsSummaryWithChildren) {
                EntryAdapter entryAdapter = expandableNotificationRow.getEntryAdapter();
                if (entryAdapter != null) {
                    return entryAdapter.getKey();
                }
                return null;
            }
            EntryAdapter entryAdapter2 = expandableNotificationRow.getEntryAdapter();
            if (entryAdapter2 == null || (sbn = entryAdapter2.getSbn()) == null) {
                return null;
            }
            return sbn.getGroupKey();
        }

        public final Bundle withExpandToStackKey(Bundle bundle, String str) {
            if (str != null) {
                bundle.putString(LockScreenExpandOriginController.EXPAND_TO_STACK_KEY, str);
            }
            return bundle;
        }
    }

    public LockScreenExpandOriginController(CoroutineScope coroutineScope, StatusBarStateController statusBarStateController, Lazy lazy, Lazy lazy2) {
        this.mainScope = coroutineScope;
        this.statusBarStateController = statusBarStateController;
        this.notificationKeyguardHelper = lazy;
        this.lockScreenNotificationExtStateManager = lazy2;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        statusBarStateController.addCallback(anonymousClass1);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(null), 3);
    }

    public static final void access$mark(LockScreenExpandOriginController lockScreenExpandOriginController, String str) {
        lockScreenExpandOriginController.getClass();
        if (str.length() == 0) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, CarZone$$ExternalSyntheticOutline0.m("mark ", str, " (prev=", lockScreenExpandOriginController.markedGroupKey, ")"), null, 8);
        lockScreenExpandOriginController.markedGroupKey = str;
    }

    public final void clear(String str) {
        String str2 = this.markedGroupKey;
        if (str2 == null) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, CursorUtil$$ExternalSyntheticOutline0.m("clear reason=", str, " key=", str2), null, 8);
        this.markedGroupKey = null;
    }

    public final void onLockScreenExpandClicked(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        String strResolveNotificationKey;
        if (!z && this.statusBarStateController.getState() == 1 && ((ILockScreenExtStateController.ExtStateEvent) ((LockScreenNotificationExtStateManager) this.lockScreenNotificationExtStateManager.get()).getExtStateEvent().getValue()).getNewState() == 0 && (strResolveNotificationKey = Companion.resolveNotificationKey(expandableNotificationRow)) != null && Intrinsics.areEqual(this.markedGroupKey, strResolveNotificationKey)) {
            this.markedGroupKey = null;
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, Bundler$$ExternalSyntheticOutline0.m("consume ", strResolveNotificationKey, " -> returnToSinking"), null, 8);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "return to sinking after group collapse, key=".concat(strResolveNotificationKey), null, 8);
            ((ILockScreenExtStateController) this.lockScreenNotificationExtStateManager.get()).goToExtState(true, 3, "GroupCollapse:return_to_origin", 126, null);
        }
        if (z && ((ILockScreenExtStateController.ExtStateEvent) ((LockScreenNotificationExtStateManager) this.lockScreenNotificationExtStateManager.get()).getExtStateEvent().getValue()).getNewState() == 0) {
            clear("expandFromStack");
        }
    }
}
