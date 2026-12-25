package com.android.systemui.inputdevice.tutorial.ui;

import android.R;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat$Builder;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TutorialNotificationCoordinator {
    private static final String CHANNEL_ID = "TutorialSchedulerNotificationChannel";
    public static final Companion Companion = new Companion();
    private final CoroutineScope backgroundScope;
    private final Context context;
    private final NotificationManager notificationManager;
    private final TutorialSchedulerInteractor tutorialSchedulerInteractor;
    private Job updaterJob;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class NotificationInfo {
        private final String text;
        private final String title;
        private final String type;

        public NotificationInfo(String str, String str2, String str3) {
            this.title = str;
            this.text = str2;
            this.type = str3;
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.text;
        }

        public final String component3() {
            return this.type;
        }

        public final NotificationInfo copy(String str, String str2, String str3) {
            return new NotificationInfo(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NotificationInfo)) {
                return false;
            }
            NotificationInfo notificationInfo = (NotificationInfo) obj;
            return Intrinsics.areEqual(this.title, notificationInfo.title) && Intrinsics.areEqual(this.text, notificationInfo.text) && Intrinsics.areEqual(this.type, notificationInfo.type);
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getType() {
            return this.type;
        }

        public final int hashCode() {
            return this.type.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.text);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.text;
            return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("NotificationInfo(title=", str, ", text=", str2, ", type="), this.type, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$start$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TutorialNotificationCoordinator this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$start$1$2$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            final class C01951 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ TutorialNotificationCoordinator this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01951(TutorialNotificationCoordinator tutorialNotificationCoordinator, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = tutorialNotificationCoordinator;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01951(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01951) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        TutorialNotificationCoordinator tutorialNotificationCoordinator = this.this$0;
                        this.label = 1;
                        if (TutorialNotificationCoordinator.access$updateWhenDeviceDisconnects(tutorialNotificationCoordinator, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(TutorialNotificationCoordinator tutorialNotificationCoordinator, Continuation continuation) {
                super(2, continuation);
                this.this$0 = tutorialNotificationCoordinator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((TutorialSchedulerInteractor.TutorialType) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                TutorialSchedulerInteractor.TutorialType tutorialType = (TutorialSchedulerInteractor.TutorialType) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                TutorialNotificationCoordinator.access$showNotification(this.this$0, tutorialType);
                Job job = this.this$0.updaterJob;
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                TutorialNotificationCoordinator tutorialNotificationCoordinator = this.this$0;
                tutorialNotificationCoordinator.updaterJob = CoroutineTracingKt.launchTraced$default(tutorialNotificationCoordinator.backgroundScope, null, null, null, new C01951(this.this$0, null), 7);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TutorialNotificationCoordinator.this.new AnonymousClass1(continuation);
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
                Flow flowMerge = FlowKt.merge(TutorialNotificationCoordinator.this.tutorialSchedulerInteractor.getTutorials(), TutorialNotificationCoordinator.this.tutorialSchedulerInteractor.getCommandTutorials());
                TutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1 tutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1 = new TutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1();
                tutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = flowMerge;
                VarHandle.storeStoreFence();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(TutorialNotificationCoordinator.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(tutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1, anonymousClass2, this) == coroutine_suspended) {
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

    public TutorialNotificationCoordinator(CoroutineScope coroutineScope, Context context, TutorialSchedulerInteractor tutorialSchedulerInteractor, NotificationManager notificationManager, UserTracker userTracker) {
        this.backgroundScope = coroutineScope;
        this.context = context;
        this.tutorialSchedulerInteractor = tutorialSchedulerInteractor;
        this.notificationManager = notificationManager;
        this.userTracker = userTracker;
    }

    public static final boolean access$hasNotification(TutorialNotificationCoordinator tutorialNotificationCoordinator) {
        for (StatusBarNotification statusBarNotification : tutorialNotificationCoordinator.notificationManager.getActiveNotifications()) {
            if (statusBarNotification.getId() == 5566) {
                return true;
            }
        }
        return false;
    }

    public static final void access$showNotification(TutorialNotificationCoordinator tutorialNotificationCoordinator, TutorialSchedulerInteractor.TutorialType tutorialType) {
        NotificationInfo notificationInfo;
        tutorialNotificationCoordinator.getClass();
        if (tutorialType == TutorialSchedulerInteractor.TutorialType.NONE) {
            return;
        }
        if (tutorialNotificationCoordinator.notificationManager.getNotificationChannel(CHANNEL_ID) == null) {
            tutorialNotificationCoordinator.notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL_ID, tutorialNotificationCoordinator.context.getString(R.string.app_suspended_more_details), 3));
        }
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", tutorialNotificationCoordinator.context.getString(R.string.app_suspended_more_details));
        int iOrdinal = tutorialType.ordinal();
        if (iOrdinal == 0) {
            notificationInfo = new NotificationInfo(tutorialNotificationCoordinator.context.getString(com.android.systemui.R.string.launch_keyboard_tutorial_notification_title), tutorialNotificationCoordinator.context.getString(com.android.systemui.R.string.launch_keyboard_tutorial_notification_content), KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_KEYBOARD);
        } else if (iOrdinal == 1) {
            notificationInfo = new NotificationInfo(tutorialNotificationCoordinator.context.getString(com.android.systemui.R.string.launch_touchpad_tutorial_notification_title), tutorialNotificationCoordinator.context.getString(com.android.systemui.R.string.launch_touchpad_tutorial_notification_content), KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_TOUCHPAD);
        } else if (iOrdinal == 2) {
            notificationInfo = new NotificationInfo(tutorialNotificationCoordinator.context.getString(com.android.systemui.R.string.launch_keyboard_touchpad_tutorial_notification_title), tutorialNotificationCoordinator.context.getString(com.android.systemui.R.string.launch_keyboard_touchpad_tutorial_notification_content), KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_ALL);
        } else {
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            notificationInfo = null;
        }
        notificationInfo.getClass();
        NotificationCompat$Builder contentText = new NotificationCompat$Builder(tutorialNotificationCoordinator.context, CHANNEL_ID).setSmallIcon(com.android.systemui.R.drawable.ic_settings).setContentTitle(notificationInfo.getTitle()).setContentText(notificationInfo.getText());
        String type = notificationInfo.getType();
        Intent intent = new Intent(tutorialNotificationCoordinator.context, (Class<?>) KeyboardTouchpadTutorialActivity.class);
        intent.putExtra(KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_KEY, type);
        intent.putExtra(KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_ENTRY_POINT_KEY, KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_ENTRY_POINT_SCHEDULER);
        intent.setFlags(268435456);
        NotificationCompat$Builder autoCancel = contentText.setContentIntent(PendingIntent.getActivity(tutorialNotificationCoordinator.context, 0, intent, 67108864)).setPriority(0).setAutoCancel(true);
        Bundle bundle2 = autoCancel.mExtras;
        if (bundle2 == null) {
            autoCancel.mExtras = new Bundle(bundle);
        } else {
            bundle2.putAll(bundle);
        }
        tutorialNotificationCoordinator.notificationManager.notifyAsUser(TutorialSchedulerInteractor.TAG, 5566, autoCancel.build(), tutorialNotificationCoordinator.userTracker.getUserHandle());
    }

    public static final Object access$updateWhenDeviceDisconnects(TutorialNotificationCoordinator tutorialNotificationCoordinator, Continuation continuation) {
        Flow tutorialTypeUpdates = tutorialNotificationCoordinator.tutorialSchedulerInteractor.getTutorialTypeUpdates();
        TutorialNotificationCoordinator$updateWhenDeviceDisconnects$3 tutorialNotificationCoordinator$updateWhenDeviceDisconnects$3 = new TutorialNotificationCoordinator$updateWhenDeviceDisconnects$3();
        tutorialNotificationCoordinator$updateWhenDeviceDisconnects$3.this$0 = tutorialNotificationCoordinator;
        VarHandle.storeStoreFence();
        TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2 tutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2 = new TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2();
        tutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2.$this_unsafeFlow = tutorialNotificationCoordinator$updateWhenDeviceDisconnects$3;
        tutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2.this$0 = tutorialNotificationCoordinator;
        VarHandle.storeStoreFence();
        Object objCollect = tutorialTypeUpdates.collect(tutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2, continuation);
        if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCollect = Unit.INSTANCE;
        }
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
