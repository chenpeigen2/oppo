package com.android.systemui.keyboard.shortcut;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.UserHandle;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.CommandQueue;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShortcutHelperCoreStartable implements CoreStartable {
    private final ActivityStarter activityStarter;
    private final CoroutineScope backgroundScope;
    private final BroadcastDispatcher broadcastDispatcher;
    private final CommandQueue commandQueue;
    private final CustomInputGesturesRepository customInputGesturesRepository;
    private final ShortcutHelperStateRepository stateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ShortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ Function1 $action;
        public /* synthetic */ ShortcutHelperCoreStartable this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyboard.shortcut.ShortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1$1, reason: invalid class name and collision with other inner class name */
        final class C02021 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1 $action;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02021(Function1 function1, Continuation continuation) {
                super(2, continuation);
                this.$action = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02021(this.$action, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02021) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1 function1 = this.$action;
                    this.label = 1;
                    if (function1.invoke(this) == coroutine_suspended) {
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

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            BuildersKt.launch$default(this.this$0.backgroundScope, null, null, new C02021(this.$action, null), 3);
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ShortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Runnable {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ShortcutHelperCoreStartable$start$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass5 implements CommandQueue.Callbacks {
        public /* synthetic */ ShortcutHelperCoreStartable this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void dismissKeyboardShortcutsMenu() {
            this.this$0.stateRepository.hide();
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
            super.setBiometricContextListener(iBiometricContextListener);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
            super.setQsTiles(strArr);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
            super.setSplitscreenFocus(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
            super.setTopAppHidesStatusBar(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
            super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void toggleKeyboardShortcutsMenu(int i) {
            ShortcutHelperCoreStartable shortcutHelperCoreStartable = this.this$0;
            shortcutHelperCoreStartable.dismissKeyguardThenPerformShortcutHelperAction(new ShortcutHelperCoreStartable$toggleShortcutHelper$1(shortcutHelperCoreStartable, Integer.valueOf(i), null));
        }
    }

    /* renamed from: $r8$lambda$-DGgMw2dry6u_jP0Hpgd8y09wjI, reason: not valid java name */
    public static Unit m5896$r8$lambda$DGgMw2dry6u_jP0Hpgd8y09wjI(ShortcutHelperCoreStartable shortcutHelperCoreStartable) {
        shortcutHelperCoreStartable.stateRepository.hide();
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$l-Elio82hrSSRZY-WBYU0ZjAkmk, reason: not valid java name */
    public static Unit m5897$r8$lambda$lElio82hrSSRZYWBYU0ZjAkmk(ShortcutHelperCoreStartable shortcutHelperCoreStartable) {
        shortcutHelperCoreStartable.customInputGesturesRepository.refreshCustomInputGestures();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$z3Mxiq8yKTAE1s_JyR6pvkVKZdc(ShortcutHelperCoreStartable shortcutHelperCoreStartable) {
        shortcutHelperCoreStartable.stateRepository.hide();
        return Unit.INSTANCE;
    }

    public ShortcutHelperCoreStartable(CommandQueue commandQueue, BroadcastDispatcher broadcastDispatcher, ShortcutHelperStateRepository shortcutHelperStateRepository, ActivityStarter activityStarter, CoroutineScope coroutineScope, CustomInputGesturesRepository customInputGesturesRepository) {
        this.commandQueue = commandQueue;
        this.broadcastDispatcher = broadcastDispatcher;
        this.stateRepository = shortcutHelperStateRepository;
        this.activityStarter = activityStarter;
        this.backgroundScope = coroutineScope;
        this.customInputGesturesRepository = customInputGesturesRepository;
    }

    public final void dismissKeyguardThenPerformShortcutHelperAction(Function1 function1) {
        ActivityStarter activityStarter = this.activityStarter;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$action = function1;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(anonymousClass1, AnonymousClass2.INSTANCE, true);
    }

    public final void registerBroadcastReceiver(String str, final Function0 function0) {
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, new BroadcastReceiver() { // from class: com.android.systemui.keyboard.shortcut.ShortcutHelperCoreStartable.registerBroadcastReceiver.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                function0.invoke();
            }
        }, new IntentFilter(str), null, UserHandle.ALL, 3, 36);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 shortcutHelperCoreStartable$$ExternalSyntheticLambda0 = new ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(0);
        shortcutHelperCoreStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        registerBroadcastReceiver("com.android.intent.action.SHOW_KEYBOARD_SHORTCUTS", shortcutHelperCoreStartable$$ExternalSyntheticLambda0);
        ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 shortcutHelperCoreStartable$$ExternalSyntheticLambda02 = new ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(1);
        shortcutHelperCoreStartable$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        registerBroadcastReceiver("com.android.intent.action.DISMISS_KEYBOARD_SHORTCUTS", shortcutHelperCoreStartable$$ExternalSyntheticLambda02);
        ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 shortcutHelperCoreStartable$$ExternalSyntheticLambda03 = new ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(2);
        shortcutHelperCoreStartable$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        registerBroadcastReceiver("android.intent.action.CLOSE_SYSTEM_DIALOGS", shortcutHelperCoreStartable$$ExternalSyntheticLambda03);
        ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 shortcutHelperCoreStartable$$ExternalSyntheticLambda04 = new ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(3);
        shortcutHelperCoreStartable$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        registerBroadcastReceiver("android.intent.action.USER_SWITCHED", shortcutHelperCoreStartable$$ExternalSyntheticLambda04);
        CommandQueue commandQueue = this.commandQueue;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass5);
    }
}
