package com.oplus.systemui.qs.scenario.domain.model;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.viewdialog.model.DialogPage;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation;
import dagger.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrivacyViewDialogNavigation implements ViewDialogNavigation {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PrivacyViewDialogNavigation";
    public final /* synthetic */ ViewDialogNavigation $$delegate_0;
    private final Lazy activityStarter;
    private final Context context;
    private final KeyguardRepository keyguardRepository;
    private final NotificationPanelViewController notificationPanelController;
    private final Lazy oplusActivityStarter;
    private final CoroutineScope scope;
    private final Lazy separateNotificationAndQSEx;
    private final OplusSeparateQSManager separateQSManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Intent getDefaultManageAppPermissionsIntent(String str, int i) {
            Intent intent = new Intent("android.intent.action.MANAGE_APP_PERMISSIONS");
            intent.putExtra("android.intent.extra.PACKAGE_NAME", str);
            intent.putExtra("android.intent.extra.USER", UserHandle.of(i));
            return intent;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        PrivacyViewDialogNavigation create(ViewDialogNavigation viewDialogNavigation);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.scenario.domain.model.PrivacyViewDialogNavigation$closeApp$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $packageName;
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, String str, Continuation continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$userId, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ActivityManager.getService().stopAppForUser(this.$packageName, this.$userId);
            return Unit.INSTANCE;
        }
    }

    public PrivacyViewDialogNavigation(ViewDialogNavigation viewDialogNavigation, CoroutineScope coroutineScope, Context context, Lazy lazy, OplusSeparateQSManager oplusSeparateQSManager, KeyguardRepository keyguardRepository, NotificationPanelViewController notificationPanelViewController, Lazy lazy2, Lazy lazy3) {
        this.$$delegate_0 = viewDialogNavigation;
        this.scope = coroutineScope;
        this.context = context;
        this.separateNotificationAndQSEx = lazy;
        this.separateQSManager = oplusSeparateQSManager;
        this.keyguardRepository = keyguardRepository;
        this.notificationPanelController = notificationPanelViewController;
        this.activityStarter = lazy2;
        this.oplusActivityStarter = lazy3;
    }

    public static final Intent getDefaultManageAppPermissionsIntent(String str, int i) {
        return Companion.getDefaultManageAppPermissionsIntent(str, i);
    }

    public final void closeApp(String str, int i, CharSequence charSequence) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "closeApp: packageName=", str, ", userId=", ", applicationName=");
            sbM4621m.append((Object) charSequence);
            Log.d("SystemUi--QuickSettings", "PrivacyViewDialogNavigation-->".concat(sbM4621m.toString()));
        }
        boolean zEnableSeparateNotificationAndQS = ((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS();
        boolean z = ((KeyguardRepositoryImpl) this.keyguardRepository).m5959isKeyguardShowing() && !((Boolean) this.keyguardRepository.isKeyguardOccluded().getValue()).booleanValue();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("collapseQSPanel: isSeparate:", ", isOnlyKeyguardShowing", "PrivacyViewDialogNavigation-->", zEnableSeparateNotificationAndQS, z));
        }
        if (zEnableSeparateNotificationAndQS) {
            OplusSeparateQSManager.collapseQSPanel$default(this.separateQSManager, false, true, false, null, 12);
        } else {
            NotificationPanelViewController notificationPanelViewController = this.notificationPanelController;
            if (z) {
                notificationPanelViewController.hideQsWithoutAnimateInKeyguard();
            } else {
                notificationPanelViewController.collapseNotifPanelWithoutAnimate();
            }
        }
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(i, str, null), 3);
        Toast.makeText(this.context, this.context.getString(R.string.oplus_qs_privacy_sub_dialog_close_app_toast, charSequence), 0).show();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation
    public StateFlow getPageStack() {
        return this.$$delegate_0.getPageStack();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation
    public void navigateTo(DialogPage dialogPage) {
        this.$$delegate_0.navigateTo(dialogPage);
    }

    public final void startActivity(String str, Intent intent, int i, View view) {
        if (intent == null) {
            intent = Companion.getDefaultManageAppPermissionsIntent(str, i);
        }
        if (view != null) {
            ((OplusQSActivityStarter) this.oplusActivityStarter.get()).onAnimationButtonClicked(view, intent, OplusQSActivityStarter.QSTransitionAnimator.QUICKENTRANCE);
        } else {
            ((ActivityStarter) this.activityStarter.get()).startActivity(intent, true);
        }
    }
}
