package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.pm.LauncherApps;
import android.os.UserHandle;
import com.android.systemui.common.coroutine.ChannelExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class UserVisibleAppsRepository$userVisibleApps$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UserVisibleAppsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserVisibleAppsRepository$userVisibleApps$1(UserVisibleAppsRepository userVisibleAppsRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userVisibleAppsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserVisibleAppsRepository$userVisibleApps$1 userVisibleAppsRepository$userVisibleApps$1 = new UserVisibleAppsRepository$userVisibleApps$1(this.this$0, continuation);
        userVisibleAppsRepository$userVisibleApps$1.L$0 = obj;
        return userVisibleAppsRepository$userVisibleApps$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserVisibleAppsRepository$userVisibleApps$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.content.pm.LauncherApps$Callback, com.android.systemui.keyboard.shortcut.data.repository.UserVisibleAppsRepository$userVisibleApps$1$packageChangeCallback$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final UserVisibleAppsRepository userVisibleAppsRepository = this.this$0;
            ?? r9 = new LauncherApps.Callback() { // from class: com.android.systemui.keyboard.shortcut.data.repository.UserVisibleAppsRepository$userVisibleApps$1$packageChangeCallback$1
                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackageAdded(String str, UserHandle userHandle) {
                    ChannelExt channelExt = ChannelExt.INSTANCE;
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    channelExt.trySendWithFailureLogging(producerScope2, userVisibleAppsRepository2.launcherApps.getActivityList(null, userVisibleAppsRepository2.userTracker.getUserHandle()), UserVisibleAppsRepository.TAG, "onPackageAdded");
                }

                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackageChanged(String str, UserHandle userHandle) {
                    ChannelExt channelExt = ChannelExt.INSTANCE;
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    channelExt.trySendWithFailureLogging(producerScope2, userVisibleAppsRepository2.launcherApps.getActivityList(null, userVisibleAppsRepository2.userTracker.getUserHandle()), UserVisibleAppsRepository.TAG, UserVisibleAppsRepository.ON_PACKAGE_CHANGED);
                }

                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackageRemoved(String str, UserHandle userHandle) {
                    ChannelExt channelExt = ChannelExt.INSTANCE;
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    channelExt.trySendWithFailureLogging(producerScope2, userVisibleAppsRepository2.launcherApps.getActivityList(null, userVisibleAppsRepository2.userTracker.getUserHandle()), UserVisibleAppsRepository.TAG, "onPackageRemoved");
                }

                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z) {
                    ChannelExt channelExt = ChannelExt.INSTANCE;
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    channelExt.trySendWithFailureLogging(producerScope2, userVisibleAppsRepository2.launcherApps.getActivityList(null, userVisibleAppsRepository2.userTracker.getUserHandle()), UserVisibleAppsRepository.TAG, UserVisibleAppsRepository.ON_PACKAGES_AVAILABLE);
                }

                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z) {
                    ChannelExt channelExt = ChannelExt.INSTANCE;
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    channelExt.trySendWithFailureLogging(producerScope2, userVisibleAppsRepository2.launcherApps.getActivityList(null, userVisibleAppsRepository2.userTracker.getUserHandle()), UserVisibleAppsRepository.TAG, UserVisibleAppsRepository.ON_PACKAGES_UNAVAILABLE);
                }
            };
            UserVisibleAppsRepository userVisibleAppsRepository2 = this.this$0;
            UserVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1 userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1 = new UserVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1();
            userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1.$$this$conflatedCallbackFlow = producerScope;
            userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1.this$0 = userVisibleAppsRepository2;
            VarHandle.storeStoreFence();
            userVisibleAppsRepository2.userTracker.addCallback(userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1, this.this$0.bgExecutor);
            this.this$0.launcherApps.registerCallback(r9, this.this$0.bgHandler);
            ChannelExt channelExt = ChannelExt.INSTANCE;
            UserVisibleAppsRepository userVisibleAppsRepository3 = this.this$0;
            channelExt.trySendWithFailureLogging(producerScope, userVisibleAppsRepository3.launcherApps.getActivityList(null, userVisibleAppsRepository3.userTracker.getUserHandle()), UserVisibleAppsRepository.TAG, UserVisibleAppsRepository.INITIAL_VALUE);
            UserVisibleAppsRepository userVisibleAppsRepository4 = this.this$0;
            UserVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0 userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0 = new UserVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0();
            userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0.f$0 = userVisibleAppsRepository4;
            userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0.f$1 = userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1;
            userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0.f$2 = r9;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(r9);
            this.L$2 = SpillingKt.nullOutSpilledVariable(userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
