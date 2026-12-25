package com.android.systemui.qs;

import android.app.Dialog;
import android.app.admin.DeviceAdminInfo;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import com.android.systemui.R;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.DialogDelegate;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QSSecurityFooterUtils implements DialogInterface.OnClickListener {
    public final ActivityStarter mActivityStarter;
    public final Handler mBgHandler;
    public final Context mContext;
    public SystemUIDialog mDialog;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final DevicePolicyManager mDpm;
    public final Handler mMainHandler;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mManagementDialogCaCertStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mManagementDialogNetworkStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mManagementDialogStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mManagementMessageSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mManagementMonitoringStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mManagementMultipleVpnStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mManagementTitleSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mMonitoringSubtitleCaCertStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mMonitoringSubtitleNetworkStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mMonitoringSubtitleVpnStringSupplier;
    public final SecurityController mSecurityController;
    public final ShadeDialogContextInteractor mShadeDialogContextInteractor;
    public final AtomicBoolean mShouldUseSettingsButton = new AtomicBoolean(false);
    public final SystemUIDialog.Factory mSystemUIDialogFactory;
    public final UserTracker mUserTracker;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mViewPoliciesButtonStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mWorkProfileDialogCaCertStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mWorkProfileDialogNetworkStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mWorkProfileMonitoringStringSupplier;
    public final QSSecurityFooterUtils$$ExternalSyntheticLambda5 mWorkProfileNetworkStringSupplier;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.QSSecurityFooterUtils$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements DialogDelegate {
        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
            super.beforeCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
            super.beforeDismiss(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.dispatchTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
            return super.getBackAnimationSpec(function0);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
            return super.getHeight(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
            return super.getWidth(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
            super.onConfigurationChanged(dialog, configuration);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
            super.onCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
            super.onStart(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
            super.onStop(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.onTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
            super.onWindowFocusChanged(dialog, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class VpnSpan extends ClickableSpan {
        public VpnSpan() {
        }

        public final boolean equals(Object obj) {
            return obj instanceof VpnSpan;
        }

        public final int hashCode() {
            return 314159257;
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View view) {
            Intent intent = new Intent("android.settings.VPN_SETTINGS");
            QSSecurityFooterUtils.this.mDialog.dismiss();
            QSSecurityFooterUtils.this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
        }
    }

    /* renamed from: $r8$lambda$hu-mn66jQkFugalH6cvmNYXx0sk, reason: not valid java name */
    public static void m6401$r8$lambda$humn66jQkFugalH6cvmNYXx0sk(QSSecurityFooterUtils qSSecurityFooterUtils, String str, View view, Expandable expandable) {
        SystemUIDialog systemUIDialogCreate = qSSecurityFooterUtils.mSystemUIDialogFactory.create(new AnonymousClass1(), qSSecurityFooterUtils.mShadeDialogContextInteractor.getContext(), 0, true, true);
        qSSecurityFooterUtils.mDialog = systemUIDialogCreate;
        systemUIDialogCreate.requestWindowFeature(1);
        qSSecurityFooterUtils.mDialog.setButton(-1, qSSecurityFooterUtils.getPositiveButton(), qSSecurityFooterUtils);
        SystemUIDialog systemUIDialog = qSSecurityFooterUtils.mDialog;
        if (!qSSecurityFooterUtils.mShouldUseSettingsButton.get()) {
            str = qSSecurityFooterUtils.getNegativeButton();
        }
        systemUIDialog.setButton(-2, str, qSSecurityFooterUtils);
        qSSecurityFooterUtils.mDialog.setView(view);
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(new DialogCuj(58, "managed_device_info")) : null;
        if (controllerDialogTransitionController == null) {
            qSSecurityFooterUtils.mDialog.show();
        } else {
            TransitionAnimator.Companion.getClass();
            qSSecurityFooterUtils.mDialogTransitionAnimator.show(qSSecurityFooterUtils.mDialog, controllerDialogTransitionController);
        }
    }

    public QSSecurityFooterUtils(Context context, DevicePolicyManager devicePolicyManager, UserTracker userTracker, Handler handler, ActivityStarter activityStarter, SecurityController securityController, Looper looper, DialogTransitionAnimator dialogTransitionAnimator, ShadeDialogContextInteractor shadeDialogContextInteractor, SystemUIDialog.Factory factory) {
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda5 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(0);
        qSSecurityFooterUtils$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mManagementTitleSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda5;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda52 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(2);
        qSSecurityFooterUtils$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        this.mManagementMessageSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda52;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda53 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(3);
        qSSecurityFooterUtils$$ExternalSyntheticLambda53.f$0 = this;
        VarHandle.storeStoreFence();
        this.mManagementMonitoringStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda53;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda54 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(4);
        qSSecurityFooterUtils$$ExternalSyntheticLambda54.f$0 = this;
        VarHandle.storeStoreFence();
        this.mManagementMultipleVpnStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda54;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda55 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(5);
        qSSecurityFooterUtils$$ExternalSyntheticLambda55.f$0 = this;
        VarHandle.storeStoreFence();
        this.mWorkProfileMonitoringStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda55;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda56 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(6);
        qSSecurityFooterUtils$$ExternalSyntheticLambda56.f$0 = this;
        VarHandle.storeStoreFence();
        this.mWorkProfileNetworkStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda56;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda57 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(7);
        qSSecurityFooterUtils$$ExternalSyntheticLambda57.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMonitoringSubtitleCaCertStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda57;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda58 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(8);
        qSSecurityFooterUtils$$ExternalSyntheticLambda58.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMonitoringSubtitleNetworkStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda58;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda59 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(9);
        qSSecurityFooterUtils$$ExternalSyntheticLambda59.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMonitoringSubtitleVpnStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda59;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda510 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(10);
        qSSecurityFooterUtils$$ExternalSyntheticLambda510.f$0 = this;
        VarHandle.storeStoreFence();
        this.mViewPoliciesButtonStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda510;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda511 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(11);
        qSSecurityFooterUtils$$ExternalSyntheticLambda511.f$0 = this;
        VarHandle.storeStoreFence();
        this.mManagementDialogStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda511;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda512 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(12);
        qSSecurityFooterUtils$$ExternalSyntheticLambda512.f$0 = this;
        VarHandle.storeStoreFence();
        this.mManagementDialogCaCertStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda512;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda513 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(13);
        qSSecurityFooterUtils$$ExternalSyntheticLambda513.f$0 = this;
        VarHandle.storeStoreFence();
        this.mWorkProfileDialogCaCertStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda513;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda514 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(14);
        qSSecurityFooterUtils$$ExternalSyntheticLambda514.f$0 = this;
        VarHandle.storeStoreFence();
        this.mManagementDialogNetworkStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda514;
        QSSecurityFooterUtils$$ExternalSyntheticLambda5 qSSecurityFooterUtils$$ExternalSyntheticLambda515 = new QSSecurityFooterUtils$$ExternalSyntheticLambda5(1);
        qSSecurityFooterUtils$$ExternalSyntheticLambda515.f$0 = this;
        VarHandle.storeStoreFence();
        this.mWorkProfileDialogNetworkStringSupplier = qSSecurityFooterUtils$$ExternalSyntheticLambda515;
        this.mContext = context;
        this.mDpm = devicePolicyManager;
        this.mUserTracker = userTracker;
        this.mMainHandler = handler;
        this.mActivityStarter = activityStarter;
        this.mSecurityController = securityController;
        this.mBgHandler = new Handler(looper);
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mShadeDialogContextInteractor = shadeDialogContextInteractor;
        this.mSystemUIDialogFactory = factory;
    }

    private String getManagedProfileNetworkActivityText() {
        return this.mDpm.getResources().getString("SystemUi.QS_MSG_WORK_PROFILE_NETWORK", this.mWorkProfileNetworkStringSupplier);
    }

    private String getNegativeButton() {
        if (((SecurityControllerImpl) this.mSecurityController).isParentalControlsEnabled()) {
            return this.mContext.getString(R.string.monitoring_button_view_controls);
        }
        return null;
    }

    private String getPositiveButton() {
        return this.mContext.getString(R.string.ok);
    }

    public View createDialogView(Context context) {
        String string;
        String string2;
        SpannableStringBuilder spannableStringBuilder;
        Drawable drawableLoadIcon;
        TextView textView;
        CharSequence charSequenceLoadLabel = null;
        if (((SecurityControllerImpl) this.mSecurityController).isParentalControlsEnabled()) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.quick_settings_footer_dialog_parental_controls, (ViewGroup) null, false);
            DeviceAdminInfo deviceAdminInfo = this.mSecurityController.getDeviceAdminInfo();
            SecurityControllerImpl securityControllerImpl = (SecurityControllerImpl) this.mSecurityController;
            if (deviceAdminInfo == null) {
                securityControllerImpl.getClass();
                drawableLoadIcon = null;
            } else {
                drawableLoadIcon = deviceAdminInfo.loadIcon(securityControllerImpl.mPackageManager);
            }
            SecurityControllerImpl securityControllerImpl2 = (SecurityControllerImpl) this.mSecurityController;
            if (deviceAdminInfo == null) {
                securityControllerImpl2.getClass();
            } else {
                charSequenceLoadLabel = deviceAdminInfo.loadLabel(securityControllerImpl2.mPackageManager);
            }
            if (drawableLoadIcon != null) {
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.parental_controls_icon);
                drawableLoadIcon.setTintList(ActivityCompat.getColorStateList(android.R.color.profile_badge_2, context));
                imageView.setImageDrawable(drawableLoadIcon);
            }
            ((TextView) viewInflate.findViewById(R.id.parental_controls_title)).setText(charSequenceLoadLabel);
            if (this.mSecurityController.getSupervisionModel() != null && (textView = (TextView) viewInflate.findViewById(R.id.parental_controls_warning)) != null && this.mSecurityController.getSupervisionModel().getDisclaimerText() != null) {
                textView.setText(this.mSecurityController.getSupervisionModel().getDisclaimerText());
            }
            return viewInflate;
        }
        boolean zIsDeviceManaged = ((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isDeviceManaged();
        SecurityControllerImpl securityControllerImpl3 = (SecurityControllerImpl) this.mSecurityController;
        boolean z = securityControllerImpl3.getWorkProfileUserId(securityControllerImpl3.mCurrentUserId) != -10000;
        CharSequence deviceOwnerOrganizationName = this.mSecurityController.getDeviceOwnerOrganizationName();
        SecurityControllerImpl securityControllerImpl4 = (SecurityControllerImpl) this.mSecurityController;
        Boolean bool = (Boolean) securityControllerImpl4.mHasCACerts.get(Integer.valueOf(securityControllerImpl4.mCurrentUserId));
        boolean z2 = bool != null && bool.booleanValue();
        boolean zHasCACertInWorkProfile = ((SecurityControllerImpl) this.mSecurityController).hasCACertInWorkProfile();
        boolean zIsNetworkLoggingEnabled = ((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isNetworkLoggingEnabled(null);
        String primaryVpnName = this.mSecurityController.getPrimaryVpnName();
        String workProfileVpnName = this.mSecurityController.getWorkProfileVpnName();
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.quick_settings_footer_dialog, (ViewGroup) null, false);
        ((TextView) viewInflate2.findViewById(R.id.device_management_subtitle)).setText(getManagementTitle(deviceOwnerOrganizationName));
        if (!zIsDeviceManaged) {
            string = null;
        } else if (deviceOwnerOrganizationName == null) {
            string = this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MANAGEMENT", this.mManagementDialogStringSupplier);
        } else if (((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isFinancedDevice()) {
            string = this.mContext.getString(R.string.monitoring_financed_description_named_management, deviceOwnerOrganizationName, deviceOwnerOrganizationName);
        } else {
            DevicePolicyResourcesManager resources = this.mDpm.getResources();
            QSSecurityFooterUtils$$ExternalSyntheticLambda0 qSSecurityFooterUtils$$ExternalSyntheticLambda0 = new QSSecurityFooterUtils$$ExternalSyntheticLambda0(2);
            qSSecurityFooterUtils$$ExternalSyntheticLambda0.f$0 = this;
            qSSecurityFooterUtils$$ExternalSyntheticLambda0.f$1 = deviceOwnerOrganizationName;
            VarHandle.storeStoreFence();
            string = resources.getString("SystemUi.QS_DIALOG_NAMED_MANAGEMENT", qSSecurityFooterUtils$$ExternalSyntheticLambda0, deviceOwnerOrganizationName);
        }
        if (string == null) {
            viewInflate2.findViewById(R.id.device_management_disclosures).setVisibility(8);
        } else {
            viewInflate2.findViewById(R.id.device_management_disclosures).setVisibility(0);
            ((TextView) viewInflate2.findViewById(R.id.device_management_warning)).setText(string);
            this.mShouldUseSettingsButton.set(true);
        }
        String string3 = (z2 || zHasCACertInWorkProfile) ? zIsDeviceManaged ? this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MANAGEMENT_CA_CERT", this.mManagementDialogCaCertStringSupplier) : zHasCACertInWorkProfile ? this.mDpm.getResources().getString("SystemUi.QS_DIALOG_WORK_PROFILE_CA_CERT", this.mWorkProfileDialogCaCertStringSupplier) : this.mContext.getString(R.string.monitoring_description_ca_certificate) : null;
        if (string3 == null) {
            viewInflate2.findViewById(R.id.ca_certs_disclosures).setVisibility(8);
        } else {
            viewInflate2.findViewById(R.id.ca_certs_disclosures).setVisibility(0);
            TextView textView2 = (TextView) viewInflate2.findViewById(R.id.ca_certs_warning);
            textView2.setText(string3);
            textView2.setMovementMethod(new LinkMovementMethod());
            ((TextView) viewInflate2.findViewById(R.id.ca_certs_subtitle)).setText(this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MONITORING_CA_CERT_SUBTITLE", this.mMonitoringSubtitleCaCertStringSupplier));
        }
        if (zIsNetworkLoggingEnabled) {
            DevicePolicyManager devicePolicyManager = this.mDpm;
            string2 = zIsDeviceManaged ? devicePolicyManager.getResources().getString("SystemUi.QS_DIALOG_MANAGEMENT_NETWORK", this.mManagementDialogNetworkStringSupplier) : devicePolicyManager.getResources().getString("SystemUi.QS_DIALOG_WORK_PROFILE_NETWORK", this.mWorkProfileDialogNetworkStringSupplier);
        } else {
            string2 = null;
        }
        if (string2 == null) {
            viewInflate2.findViewById(R.id.network_logging_disclosures).setVisibility(8);
        } else {
            viewInflate2.findViewById(R.id.network_logging_disclosures).setVisibility(0);
            ((TextView) viewInflate2.findViewById(R.id.network_logging_warning)).setText(string2);
            ((TextView) viewInflate2.findViewById(R.id.network_logging_subtitle)).setText(this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MONITORING_NETWORK_SUBTITLE", this.mMonitoringSubtitleNetworkStringSupplier));
        }
        if (primaryVpnName == null && workProfileVpnName == null) {
            spannableStringBuilder = null;
        } else {
            spannableStringBuilder = new SpannableStringBuilder();
            if (zIsDeviceManaged) {
                if (primaryVpnName == null || workProfileVpnName == null) {
                    if (primaryVpnName == null) {
                        primaryVpnName = workProfileVpnName;
                    }
                    DevicePolicyResourcesManager resources2 = this.mDpm.getResources();
                    QSSecurityFooterUtils$$ExternalSyntheticLambda1 qSSecurityFooterUtils$$ExternalSyntheticLambda1 = new QSSecurityFooterUtils$$ExternalSyntheticLambda1(1);
                    qSSecurityFooterUtils$$ExternalSyntheticLambda1.f$0 = this;
                    qSSecurityFooterUtils$$ExternalSyntheticLambda1.f$1 = primaryVpnName;
                    VarHandle.storeStoreFence();
                    spannableStringBuilder.append((CharSequence) resources2.getString("SystemUi.QS_DIALOG_MANAGEMENT_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda1, primaryVpnName));
                } else {
                    DevicePolicyResourcesManager resources3 = this.mDpm.getResources();
                    QSSecurityFooterUtils$$ExternalSyntheticLambda2 qSSecurityFooterUtils$$ExternalSyntheticLambda2 = new QSSecurityFooterUtils$$ExternalSyntheticLambda2(1);
                    qSSecurityFooterUtils$$ExternalSyntheticLambda2.f$0 = this;
                    qSSecurityFooterUtils$$ExternalSyntheticLambda2.f$2 = primaryVpnName;
                    qSSecurityFooterUtils$$ExternalSyntheticLambda2.f$1 = workProfileVpnName;
                    VarHandle.storeStoreFence();
                    spannableStringBuilder.append((CharSequence) resources3.getString("SystemUi.QS_DIALOG_MANAGEMENT_TWO_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda2, primaryVpnName, workProfileVpnName));
                }
            } else if (primaryVpnName != null && workProfileVpnName != null) {
                DevicePolicyResourcesManager resources4 = this.mDpm.getResources();
                QSSecurityFooterUtils$$ExternalSyntheticLambda2 qSSecurityFooterUtils$$ExternalSyntheticLambda22 = new QSSecurityFooterUtils$$ExternalSyntheticLambda2(2);
                qSSecurityFooterUtils$$ExternalSyntheticLambda22.f$0 = this;
                qSSecurityFooterUtils$$ExternalSyntheticLambda22.f$2 = primaryVpnName;
                qSSecurityFooterUtils$$ExternalSyntheticLambda22.f$1 = workProfileVpnName;
                VarHandle.storeStoreFence();
                spannableStringBuilder.append((CharSequence) resources4.getString("SystemUi.QS_DIALOG_MANAGEMENT_TWO_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda22, primaryVpnName, workProfileVpnName));
            } else if (workProfileVpnName != null) {
                DevicePolicyResourcesManager resources5 = this.mDpm.getResources();
                QSSecurityFooterUtils$$ExternalSyntheticLambda1 qSSecurityFooterUtils$$ExternalSyntheticLambda12 = new QSSecurityFooterUtils$$ExternalSyntheticLambda1(2);
                qSSecurityFooterUtils$$ExternalSyntheticLambda12.f$0 = this;
                qSSecurityFooterUtils$$ExternalSyntheticLambda12.f$1 = workProfileVpnName;
                VarHandle.storeStoreFence();
                spannableStringBuilder.append((CharSequence) resources5.getString("SystemUi.QS_DIALOG_WORK_PROFILE_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda12, workProfileVpnName));
            } else if (z) {
                DevicePolicyResourcesManager resources6 = this.mDpm.getResources();
                QSSecurityFooterUtils$$ExternalSyntheticLambda1 qSSecurityFooterUtils$$ExternalSyntheticLambda13 = new QSSecurityFooterUtils$$ExternalSyntheticLambda1(3);
                qSSecurityFooterUtils$$ExternalSyntheticLambda13.f$0 = this;
                qSSecurityFooterUtils$$ExternalSyntheticLambda13.f$1 = primaryVpnName;
                VarHandle.storeStoreFence();
                spannableStringBuilder.append((CharSequence) resources6.getString("SystemUi.QS_DIALOG_PERSONAL_PROFILE_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda13, primaryVpnName));
            } else {
                spannableStringBuilder.append((CharSequence) this.mContext.getString(R.string.monitoring_description_named_vpn, primaryVpnName));
            }
            spannableStringBuilder.append((CharSequence) this.mContext.getString(R.string.monitoring_description_vpn_settings_separator));
            spannableStringBuilder.append(this.mContext.getString(R.string.monitoring_description_vpn_settings), new VpnSpan(), 0);
        }
        if (spannableStringBuilder == null) {
            viewInflate2.findViewById(R.id.vpn_disclosures).setVisibility(8);
        } else {
            viewInflate2.findViewById(R.id.vpn_disclosures).setVisibility(0);
            TextView textView3 = (TextView) viewInflate2.findViewById(R.id.vpn_warning);
            textView3.setText(spannableStringBuilder);
            textView3.setMovementMethod(new LinkMovementMethod());
            ((TextView) viewInflate2.findViewById(R.id.vpn_subtitle)).setText(this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MONITORING_VPN_SUBTITLE", this.mMonitoringSubtitleVpnStringSupplier));
        }
        boolean z3 = string != null;
        int i = string3 != null ? 1 : 0;
        boolean z4 = string2 != null;
        boolean z5 = spannableStringBuilder != null;
        if (!z3) {
            int i2 = z4 ? i + 1 : i;
            if (z5) {
                i2++;
            }
            if (i2 == 1) {
                if (i != 0) {
                    viewInflate2.findViewById(R.id.ca_certs_subtitle).setVisibility(8);
                }
                if (z4) {
                    viewInflate2.findViewById(R.id.network_logging_subtitle).setVisibility(8);
                }
                if (z5) {
                    viewInflate2.findViewById(R.id.vpn_subtitle).setVisibility(8);
                }
            }
        }
        return viewInflate2;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.systemui.qs.footer.domain.model.SecurityButtonConfig getButtonConfig(com.android.systemui.security.data.model.SecurityModel r19, com.android.systemui.supervision.data.model.SupervisionModel r20) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.QSSecurityFooterUtils.getButtonConfig(com.android.systemui.security.data.model.SecurityModel, com.android.systemui.supervision.data.model.SupervisionModel):com.android.systemui.qs.footer.domain.model.SecurityButtonConfig");
    }

    public Dialog getDialog() {
        return this.mDialog;
    }

    public final CharSequence getManagementTitle(CharSequence charSequence) {
        return (charSequence == null || !((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isFinancedDevice()) ? this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MANAGEMENT_TITLE", this.mManagementTitleSupplier) : this.mContext.getString(R.string.monitoring_title_financed_device, charSequence);
    }

    public final String getMangedDeviceGeneralText(CharSequence charSequence) {
        if (charSequence == null) {
            return this.mDpm.getResources().getString("SystemUi.QS_MSG_MANAGEMENT", this.mManagementMessageSupplier);
        }
        if (((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isFinancedDevice()) {
            return this.mContext.getString(R.string.quick_settings_financed_disclosure_named_management, charSequence);
        }
        DevicePolicyResourcesManager resources = this.mDpm.getResources();
        QSSecurityFooterUtils$$ExternalSyntheticLambda0 qSSecurityFooterUtils$$ExternalSyntheticLambda0 = new QSSecurityFooterUtils$$ExternalSyntheticLambda0(3);
        qSSecurityFooterUtils$$ExternalSyntheticLambda0.f$0 = this;
        qSSecurityFooterUtils$$ExternalSyntheticLambda0.f$1 = charSequence;
        VarHandle.storeStoreFence();
        return resources.getString("SystemUi.QS_MSG_NAMED_MANAGEMENT", qSSecurityFooterUtils$$ExternalSyntheticLambda0, charSequence);
    }

    public String getSettingsButton() {
        return this.mDpm.getResources().getString("SystemUi.QS_DIALOG_VIEW_POLICIES", this.mViewPoliciesButtonStringSupplier);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -2) {
            Intent intent = new Intent("android.settings.ENTERPRISE_PRIVACY_SETTINGS");
            dialogInterface.dismiss();
            this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
        }
    }
}
