package com.android.systemui.education.ui.view;

import android.R;
import android.app.Dialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.accessibility.AccessibilityManager;
import androidx.core.app.NotificationCompat$Builder;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.education.ui.viewmodel.ContextualEduContentViewModel;
import com.android.systemui.education.ui.viewmodel.ContextualEduNotificationViewModel;
import com.android.systemui.education.ui.viewmodel.ContextualEduToastViewModel;
import com.android.systemui.education.ui.viewmodel.ContextualEduViewModel;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContextualEduUiCoordinator implements CoreStartable {
    private static final String CHANNEL_ID = "ContextualEduNotificationChannel";
    public static final Companion Companion = new Companion();
    private static final String SYSTEMUI_PACKAGE_NAME = "com.android.systemui";
    private static final String TAG = "ContextualEduUiCoordinator";
    private static final String TUTORIAL_ACTION = "com.android.systemui.action.TOUCHPAD_TUTORIAL";
    private final CoroutineScope applicationScope;
    private final Context context;
    private final Function1 createDialog;
    private Dialog dialog;
    private final NotificationManager notificationManager;
    private final ContextualEduViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.ui.view.ContextualEduUiCoordinator$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.education.ui.view.ContextualEduUiCoordinator$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01901 implements FlowCollector {
            public /* synthetic */ ContextualEduUiCoordinator this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ContextualEduContentViewModel contextualEduContentViewModel = (ContextualEduContentViewModel) obj;
                ContextualEduUiCoordinator contextualEduUiCoordinator = this.this$0;
                if (contextualEduContentViewModel == null) {
                    Dialog dialog = contextualEduUiCoordinator.getDialog();
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    contextualEduUiCoordinator.setDialog(null);
                } else if (contextualEduContentViewModel instanceof ContextualEduToastViewModel) {
                    ContextualEduUiCoordinator.access$showDialog(contextualEduUiCoordinator, (ContextualEduToastViewModel) contextualEduContentViewModel);
                } else {
                    if (!(contextualEduContentViewModel instanceof ContextualEduNotificationViewModel)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    ContextualEduUiCoordinator.access$showNotification(contextualEduUiCoordinator, (ContextualEduNotificationViewModel) contextualEduContentViewModel);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ContextualEduUiCoordinator.this.new AnonymousClass1(continuation);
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
                Flow eduContent = ContextualEduUiCoordinator.this.viewModel.getEduContent();
                ContextualEduUiCoordinator contextualEduUiCoordinator = ContextualEduUiCoordinator.this;
                C01901 c01901 = new C01901();
                c01901.this$0 = contextualEduUiCoordinator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (eduContent.collect(c01901, this) == coroutine_suspended) {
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

    public ContextualEduUiCoordinator(CoroutineScope coroutineScope, Context context, ContextualEduViewModel contextualEduViewModel, NotificationManager notificationManager, AccessibilityManager accessibilityManager) {
        ContextualEduUiCoordinator$$ExternalSyntheticLambda0 contextualEduUiCoordinator$$ExternalSyntheticLambda0 = new ContextualEduUiCoordinator$$ExternalSyntheticLambda0();
        contextualEduUiCoordinator$$ExternalSyntheticLambda0.f$0 = context;
        contextualEduUiCoordinator$$ExternalSyntheticLambda0.f$1 = accessibilityManager;
        VarHandle.storeStoreFence();
        this(coroutineScope, contextualEduViewModel, context, notificationManager, contextualEduUiCoordinator$$ExternalSyntheticLambda0);
    }

    public static final void access$showDialog(ContextualEduUiCoordinator contextualEduUiCoordinator, ContextualEduToastViewModel contextualEduToastViewModel) {
        Dialog dialog = contextualEduUiCoordinator.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        Dialog dialog2 = (Dialog) contextualEduUiCoordinator.createDialog.invoke(contextualEduToastViewModel);
        contextualEduUiCoordinator.dialog = dialog2;
        if (dialog2 != null) {
            dialog2.show();
        }
    }

    public static final void access$showNotification(ContextualEduUiCoordinator contextualEduUiCoordinator, ContextualEduNotificationViewModel contextualEduNotificationViewModel) {
        Intent intentCreateKeyboardTouchpadTutorialIntent;
        contextualEduUiCoordinator.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", contextualEduUiCoordinator.context.getString(R.string.app_suspended_more_details));
        NotificationCompat$Builder contentText = new NotificationCompat$Builder(contextualEduUiCoordinator.context, CHANNEL_ID).setSmallIcon(com.android.systemui.R.drawable.ic_settings).setContentTitle(contextualEduNotificationViewModel.getTitle()).setContentText(contextualEduNotificationViewModel.getMessage());
        int iOrdinal = contextualEduNotificationViewModel.getGestureType().ordinal();
        if (iOrdinal == 0) {
            intentCreateKeyboardTouchpadTutorialIntent = contextualEduUiCoordinator.createKeyboardTouchpadTutorialIntent(KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_TOUCHPAD_BACK);
        } else if (iOrdinal == 1) {
            intentCreateKeyboardTouchpadTutorialIntent = contextualEduUiCoordinator.createKeyboardTouchpadTutorialIntent(KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_TOUCHPAD_HOME);
        } else if (iOrdinal == 2) {
            intentCreateKeyboardTouchpadTutorialIntent = new Intent(TUTORIAL_ACTION);
            intentCreateKeyboardTouchpadTutorialIntent.setFlags(268435456);
            intentCreateKeyboardTouchpadTutorialIntent.setPackage("com.android.systemui");
        } else {
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            intentCreateKeyboardTouchpadTutorialIntent = contextualEduUiCoordinator.createKeyboardTouchpadTutorialIntent(KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_KEYBOARD);
        }
        NotificationCompat$Builder autoCancel = contentText.setContentIntent(PendingIntent.getActivity(contextualEduUiCoordinator.context, 0, intentCreateKeyboardTouchpadTutorialIntent, 201326592)).setPriority(0).setAutoCancel(true);
        Bundle bundle2 = autoCancel.mExtras;
        if (bundle2 == null) {
            autoCancel.mExtras = new Bundle(bundle);
        } else {
            bundle2.putAll(bundle);
        }
        contextualEduUiCoordinator.notificationManager.notifyAsUser(TAG, 1000, autoCancel.build(), UserHandle.of(contextualEduNotificationViewModel.getUserId()));
    }

    public final Intent createKeyboardTouchpadTutorialIntent(String str) {
        Intent intent = new Intent(this.context, (Class<?>) KeyboardTouchpadTutorialActivity.class);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setFlags(268435456);
        intent.putExtra(KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_KEY, str);
        intent.putExtra(KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_ENTRY_POINT_KEY, KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_ENTRY_POINT_CONTEXTUAL_EDU);
        return intent;
    }

    public final Dialog getDialog() {
        return this.dialog;
    }

    public final void setDialog(Dialog dialog) {
        this.dialog = dialog;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL_ID, this.context.getString(R.string.app_suspended_more_details), 2));
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public ContextualEduUiCoordinator(CoroutineScope coroutineScope, ContextualEduViewModel contextualEduViewModel, Context context, NotificationManager notificationManager, Function1 function1) {
        this.applicationScope = coroutineScope;
        this.viewModel = contextualEduViewModel;
        this.context = context;
        this.notificationManager = notificationManager;
        this.createDialog = function1;
    }
}
