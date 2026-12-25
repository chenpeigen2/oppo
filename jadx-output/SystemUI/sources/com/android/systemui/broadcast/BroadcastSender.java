package com.android.systemui.broadcast;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BroadcastSender {
    public static final Companion Companion = new Companion();
    private static final String WAKE_LOCK_TAG = "SysUI:BroadcastSender";
    private final Executor bgExecutor;
    private final Context context;
    private final WakeLock.Builder wakeLockBuilder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.broadcast.BroadcastSender$sendInBackground$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ WakeLock $broadcastWakelock;
        public /* synthetic */ Function0 $callable;
        public /* synthetic */ String $reason;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.$callable.invoke();
            } finally {
                this.$broadcastWakelock.release(this.$reason);
            }
        }
    }

    public static Unit $r8$lambda$6mvxk6Ca3PFjTRXqROXgwRMgCU8(BroadcastSender broadcastSender, Intent intent, String str) {
        broadcastSender.context.sendBroadcast(intent, str);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$GEfkAAjyDO1nKvDA1fcTDERPmNU(BroadcastSender broadcastSender, Intent intent, UserHandle userHandle, String str) {
        broadcastSender.context.sendBroadcastAsUser(intent, userHandle, str);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$QarA2MmAUa4oznVVOBDEikbj9og(BroadcastSender broadcastSender) {
        broadcastSender.context.closeSystemDialogs();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$fRzCkuJ_OrM_OCBDpDrQ2rL99OU(BroadcastSender broadcastSender, Intent intent) {
        broadcastSender.context.sendBroadcast(intent);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$lC33pMbpXkB3BPiHol1_3aMXy5Y(BroadcastSender broadcastSender, Intent intent, UserHandle userHandle, String str, Bundle bundle) {
        broadcastSender.context.sendBroadcastAsUser(intent, userHandle, str, bundle);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$wmC0KhqPWx5Z1epTrENtPzKN5Y0(BroadcastSender broadcastSender, Intent intent, UserHandle userHandle) {
        broadcastSender.context.sendBroadcastAsUser(intent, userHandle);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$y5XQuzGTq8rmTGs7Z4EyiNicdjU(BroadcastSender broadcastSender, Intent intent, UserHandle userHandle, String str, int i) {
        broadcastSender.context.sendBroadcastAsUser(intent, userHandle, str, i);
        return Unit.INSTANCE;
    }

    public BroadcastSender(Context context, WakeLock.Builder builder, Executor executor) {
        this.context = context;
        this.wakeLockBuilder = builder;
        this.bgExecutor = executor;
    }

    public final void sendBroadcast(Intent intent, String str) {
        String strValueOf = String.valueOf(intent);
        BroadcastSender$$ExternalSyntheticLambda3 broadcastSender$$ExternalSyntheticLambda3 = new BroadcastSender$$ExternalSyntheticLambda3(0);
        broadcastSender$$ExternalSyntheticLambda3.f$0 = this;
        broadcastSender$$ExternalSyntheticLambda3.f$1 = intent;
        broadcastSender$$ExternalSyntheticLambda3.f$2 = str;
        VarHandle.storeStoreFence();
        sendInBackground(strValueOf, broadcastSender$$ExternalSyntheticLambda3);
    }

    public final void sendBroadcastAsUser(Intent intent, UserHandle userHandle, String str, Bundle bundle) {
        String strValueOf = String.valueOf(intent);
        BroadcastSender$$ExternalSyntheticLambda5 broadcastSender$$ExternalSyntheticLambda5 = new BroadcastSender$$ExternalSyntheticLambda5();
        broadcastSender$$ExternalSyntheticLambda5.f$0 = this;
        broadcastSender$$ExternalSyntheticLambda5.f$1 = intent;
        broadcastSender$$ExternalSyntheticLambda5.f$2 = userHandle;
        broadcastSender$$ExternalSyntheticLambda5.f$3 = str;
        broadcastSender$$ExternalSyntheticLambda5.f$4 = bundle;
        VarHandle.storeStoreFence();
        sendInBackground(strValueOf, broadcastSender$$ExternalSyntheticLambda5);
    }

    public final void sendInBackground(String str, Function0 function0) {
        WakeLock wakeLockBuild = this.wakeLockBuilder.setTag(WAKE_LOCK_TAG).setMaxTimeout(5000L).build();
        wakeLockBuild.acquire(str);
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$callable = function0;
        anonymousClass1.$broadcastWakelock = wakeLockBuild;
        anonymousClass1.$reason = str;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final void sendBroadcast(Intent intent) {
        String strValueOf = String.valueOf(intent);
        BroadcastSender$$ExternalSyntheticLambda6 broadcastSender$$ExternalSyntheticLambda6 = new BroadcastSender$$ExternalSyntheticLambda6();
        broadcastSender$$ExternalSyntheticLambda6.f$0 = this;
        broadcastSender$$ExternalSyntheticLambda6.f$1 = intent;
        VarHandle.storeStoreFence();
        sendInBackground(strValueOf, broadcastSender$$ExternalSyntheticLambda6);
    }

    public final void sendBroadcastAsUser(Intent intent, UserHandle userHandle, String str) {
        String strValueOf = String.valueOf(intent);
        BroadcastSender$$ExternalSyntheticLambda1 broadcastSender$$ExternalSyntheticLambda1 = new BroadcastSender$$ExternalSyntheticLambda1();
        broadcastSender$$ExternalSyntheticLambda1.f$0 = this;
        broadcastSender$$ExternalSyntheticLambda1.f$1 = intent;
        broadcastSender$$ExternalSyntheticLambda1.f$2 = userHandle;
        broadcastSender$$ExternalSyntheticLambda1.f$3 = str;
        VarHandle.storeStoreFence();
        sendInBackground(strValueOf, broadcastSender$$ExternalSyntheticLambda1);
    }

    public final void sendBroadcastAsUser(Intent intent, UserHandle userHandle) {
        String strValueOf = String.valueOf(intent);
        BroadcastSender$$ExternalSyntheticLambda3 broadcastSender$$ExternalSyntheticLambda3 = new BroadcastSender$$ExternalSyntheticLambda3(1);
        broadcastSender$$ExternalSyntheticLambda3.f$0 = this;
        broadcastSender$$ExternalSyntheticLambda3.f$1 = intent;
        broadcastSender$$ExternalSyntheticLambda3.f$2 = userHandle;
        VarHandle.storeStoreFence();
        sendInBackground(strValueOf, broadcastSender$$ExternalSyntheticLambda3);
    }

    public final void sendBroadcastAsUser(Intent intent, UserHandle userHandle, String str, int i) {
        String strValueOf = String.valueOf(intent);
        BroadcastSender$$ExternalSyntheticLambda2 broadcastSender$$ExternalSyntheticLambda2 = new BroadcastSender$$ExternalSyntheticLambda2();
        broadcastSender$$ExternalSyntheticLambda2.f$0 = this;
        broadcastSender$$ExternalSyntheticLambda2.f$1 = intent;
        broadcastSender$$ExternalSyntheticLambda2.f$2 = userHandle;
        broadcastSender$$ExternalSyntheticLambda2.f$3 = str;
        broadcastSender$$ExternalSyntheticLambda2.f$4 = i;
        VarHandle.storeStoreFence();
        sendInBackground(strValueOf, broadcastSender$$ExternalSyntheticLambda2);
    }
}
