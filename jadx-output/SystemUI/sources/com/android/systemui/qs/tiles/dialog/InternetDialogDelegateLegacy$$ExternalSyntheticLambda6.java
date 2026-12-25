package com.android.systemui.qs.tiles.dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.android.systemui.Prefs;
import com.android.systemui.R;
import com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ SystemUIDialog f$1;

    public /* synthetic */ InternetDialogDelegateLegacy$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        SystemUIDialog systemUIDialog;
        switch (this.$r8$classId) {
            case 0:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
                SystemUIDialog systemUIDialog2 = this.f$1;
                InternetDetailsContentController internetDetailsContentController = internetDialogDelegateLegacy.mInternetDetailsContentController;
                int i = internetDialogDelegateLegacy.mDataInternetContent.getValue() != null ? ((InternetDialogDelegateLegacy.InternetContent) internetDialogDelegateLegacy.mDataInternetContent.getValue()).mActiveAutoSwitchNonDdsSubId : -1;
                if (i != -1) {
                    Context context = systemUIDialog2.getContext();
                    CharSequence mobileNetworkTitle = internetDetailsContentController.getMobileNetworkTitle(internetDialogDelegateLegacy.mDefaultDataSubId);
                    if (TextUtils.isEmpty(mobileNetworkTitle)) {
                        mobileNetworkTitle = context.getString(R.string.mobile_data_disable_message_default_carrier);
                    }
                    AlertDialog.Builder negativeButton = new AlertDialog.Builder(context).setTitle(context.getString(R.string.auto_data_switch_disable_title, mobileNetworkTitle)).setMessage(R.string.auto_data_switch_disable_message).setNegativeButton(R.string.auto_data_switch_dialog_negative_button, new InternetDialogDelegateLegacy$$ExternalSyntheticLambda16());
                    InternetDialogDelegateLegacy$$ExternalSyntheticLambda18 internetDialogDelegateLegacy$$ExternalSyntheticLambda18 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda18();
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda18.f$0 = internetDialogDelegateLegacy;
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda18.f$1 = i;
                    VarHandle.storeStoreFence();
                    AlertDialog alertDialogCreate = negativeButton.setPositiveButton(R.string.auto_data_switch_dialog_positive_button, internetDialogDelegateLegacy$$ExternalSyntheticLambda18).create();
                    internetDialogDelegateLegacy.mAlertDialog = alertDialogCreate;
                    alertDialogCreate.getWindow().setType(2009);
                    SystemUIDialog.setShowForAllUsers(internetDialogDelegateLegacy.mAlertDialog, true);
                    SystemUIDialog.registerDismissListener(internetDialogDelegateLegacy.mAlertDialog, null);
                    SystemUIDialog.setWindowOnTop(internetDialogDelegateLegacy.mAlertDialog, ((KeyguardStateControllerImpl) internetDialogDelegateLegacy.mKeyguard).mShowing);
                    internetDialogDelegateLegacy.mDialogTransitionAnimator.showFromDialog(internetDialogDelegateLegacy.mAlertDialog, systemUIDialog2, null, false);
                }
                internetDetailsContentController.connectCarrierNetwork();
                break;
            default:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy2 = this.f$0;
                SystemUIDialog systemUIDialog3 = this.f$1;
                InternetDetailsContentController internetDetailsContentController2 = internetDialogDelegateLegacy2.mInternetDetailsContentController;
                boolean zIsChecked = internetDialogDelegateLegacy2.mMobileDataToggle.isChecked();
                if (!zIsChecked && (systemUIDialog = internetDialogDelegateLegacy2.mDialog) != null) {
                    boolean z = Prefs.getBoolean(systemUIDialog.getContext(), "QsHasTurnedOffMobileData", false);
                    if (internetDetailsContentController2.mIsMobileDataEnabled && !z) {
                        internetDialogDelegateLegacy2.mMobileDataToggle.setChecked(true);
                        Context context2 = systemUIDialog3.getContext();
                        CharSequence mobileNetworkTitle2 = internetDetailsContentController2.getMobileNetworkTitle(internetDialogDelegateLegacy2.mDefaultDataSubId);
                        boolean zIsVoiceStateInService = internetDetailsContentController2.isVoiceStateInService(internetDialogDelegateLegacy2.mDefaultDataSubId);
                        if (TextUtils.isEmpty(mobileNetworkTitle2) || !zIsVoiceStateInService) {
                            mobileNetworkTitle2 = context2.getString(R.string.mobile_data_disable_message_default_carrier);
                        }
                        AlertDialog.Builder negativeButton2 = new AlertDialog.Builder(context2).setTitle(R.string.mobile_data_disable_title).setMessage(context2.getString(R.string.mobile_data_disable_message, mobileNetworkTitle2)).setNegativeButton(android.R.string.cancel, new InternetDialogDelegateLegacy$$ExternalSyntheticLambda16());
                        InternetDialogDelegateLegacy$$ExternalSyntheticLambda17 internetDialogDelegateLegacy$$ExternalSyntheticLambda17 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda17();
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda17.f$0 = internetDialogDelegateLegacy2;
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda17.f$1 = context2;
                        VarHandle.storeStoreFence();
                        AlertDialog alertDialogCreate2 = negativeButton2.setPositiveButton(android.R.string.app_streaming_blocked_message_for_permission_request, internetDialogDelegateLegacy$$ExternalSyntheticLambda17).create();
                        internetDialogDelegateLegacy2.mAlertDialog = alertDialogCreate2;
                        alertDialogCreate2.getWindow().setType(2009);
                        SystemUIDialog.setShowForAllUsers(internetDialogDelegateLegacy2.mAlertDialog, true);
                        SystemUIDialog.registerDismissListener(internetDialogDelegateLegacy2.mAlertDialog, null);
                        SystemUIDialog.setWindowOnTop(internetDialogDelegateLegacy2.mAlertDialog, ((KeyguardStateControllerImpl) internetDialogDelegateLegacy2.mKeyguard).mShowing);
                        internetDialogDelegateLegacy2.mDialogTransitionAnimator.showFromDialog(internetDialogDelegateLegacy2.mAlertDialog, systemUIDialog3, null, false);
                        break;
                    }
                }
                if (internetDetailsContentController2.mIsMobileDataEnabled != zIsChecked) {
                    internetDetailsContentController2.setMobileDataEnabled(systemUIDialog3.getContext(), internetDialogDelegateLegacy2.mDefaultDataSubId, zIsChecked);
                    break;
                }
                break;
        }
    }
}
